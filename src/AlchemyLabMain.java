import java.util.*;

/**
 * Main entry point and UI.
 */
public class AlchemyLabMain {

    private static Inventory inventory;
    private static Cauldron cauldron;
    private static ActionHistory actionHistory;
    private static RecipeTree recipeTree;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        actionHistory = new ActionHistory();
        inventory = new Inventory(actionHistory);
        cauldron = new Cauldron();
        recipeTree = new RecipeTree();

        recipeTree.loadRecipes();

        System.out.println("""
                 _______  ___      _______  __   __  _______  __   __  __   __\s
                |   _   ||   |    |       ||  | |  ||       ||  |_|  ||  | |  |
                |  |_|  ||   |    |       ||  |_|  ||    ___||       ||  |_|  |
                |       ||   |    |       ||       ||   |___ |       ||       |
                |       ||   |___ |      _||       ||    ___||       ||_     _|
                |   _   ||       ||     |_ |   _   ||   |___ | ||_|| |  |   | \s
                |__| |__||_______||_______||__| |__||_______||_|   |_|  |___| \s
                """);

        while (true) {
            printMenu();
            int choice = getInput("Choose an option", 0, 5);

            switch (choice) {
                case 1 -> viewInventory();
                case 2 -> viewCauldron();
                case 3 -> viewRecipeBook();
                case 4 -> undoLastAction();
                case 5 -> showLabStats();
                case 0 -> {
                    System.out.println("Goodbye Alchemist!");
                    return;
                }
            }
            System.out.println();
        }
    }

    /**
     * Displays the main menu
     */
    private static void printMenu() {
        System.out.println("""
                Main Menu
                1. View inventory
                2. View Cauldron
                3. View Recipe Book
                4. Undo last action
                5. Show lab stats
                0. Exit
                """);
        System.out.print("> ");
    }

    /**
     * Handles all inventory operations
     */
    private static void viewInventory() {
        while (true) {
            System.out.println("\nIngredient Inventory");
            System.out.println("""
                    1. Add ingredient
                    2. Remove ingredient
                    3. Forage for ingredients
                    4. Search by name
                    5. Search by potency
                    6. Sort by potency
                    7. Display all
                    0. Back
                    """);
            int c = getInput("> ", 0, 7);

            switch (c) {
                case 1 -> addIngredient();
                case 2 -> removeIngredient();
                case 3 -> inventory.forageIngredients();
                case 4 -> searchByName();
                case 5 -> searchByPotency();
                case 6 -> inventory.sortByPotencyMergeSort();
                case 7 -> inventory.display();
                case 0 -> { return; }
            }
        }
    }

    private static void addIngredient() {
        System.out.print("Name: ");
        String name = scanner.nextLine();
        int potency = getInput("Potency (1-20): ", 1, 20);
        int quantity = getInput("Quantity: ", 1, 1000);
        inventory.addIngredient(name, potency, quantity);
    }

    private static void removeIngredient() {
        System.out.print("Ingredient name to remove: ");
        String name = scanner.nextLine();
        inventory.removeIngredient(name);
    }

    private static void searchByName() {
        System.out.print("Search name: ");
        String name = scanner.nextLine();
        Ingredient found = inventory.findByName(name);
        if (found != null) {
            System.out.println("Found: " + found);
        } else {
            System.out.println("Not found");
        }
    }

    private static void searchByPotency() {
        int potency = getInput("Search potency level: ", 1, 20);
        Ingredient found = inventory.binarySearchByPotency(potency);
        if (found != null) {
            System.out.println("Found: " + found);
        } else {
            System.out.println("No ingredient with potency " + potency + " found.");
        }
    }

    /**
     * Handles all cauldron operations
     */
    private static void viewCauldron() {
        while (true) {
            System.out.println("\nCauldron Queue");
            System.out.println("""
                    1. Start brewing potion
                    2. Complete next potion
                    3. Peek next potion
                    4. Show queue
                    0. Back
                    """);
            int c = getInput("> ", 0, 4);

            switch (c) {
                case 1 -> {
                    List<String> selectedIngredients = new ArrayList<>();
                    System.out.println("Select 2 ingredients to throw into the cauldron (enter names, one per line; type 'done' to finish):");
                    inventory.display();
                    while (selectedIngredients.size() < 2) {
                        String input = scanner.nextLine().trim();
                        if (input.equalsIgnoreCase("done")) break;
                        if (inventory.findByName(input) != null) {
                            selectedIngredients.add(input);
                        } else {
                            System.out.println("Invalid ingredient: " + input);
                        }
                    }

                    if (selectedIngredients.size() != 2) {
                        System.out.println("Must select exactly 2 ingredients. Brewing canceled.");
                        continue;
                    }

                    System.out.println("Throwing into the cauldron: " + String.join(" + ", selectedIngredients));

                    boolean discoveredRecipe = attemptDiscovery(selectedIngredients);

                    if (!discoveredRecipe) {
                        System.out.println("The mixture bubbles strangely... but nothing happens. (Invalid recipe)");
                    }
                }
                case 2 -> cauldron.dequeuePotion();
                case 3 -> cauldron.peekNext();
                case 4 -> cauldron.displayQueue();
                case 0 -> { return; }
            }
        }
    }

    /**
     * Attempts to discover a recipe by matching selected ingredients against the recipe tree.
     * Checks all possible recipes
     */
    private static boolean attemptDiscovery(List<String> selected) {
        Set<String> selectedLowerCase = new HashSet<>();
        for (String s : selected) {
            selectedLowerCase.add(s.trim().toLowerCase());
        }
        return attemptDiscoveryRec(recipeTree.getRoot(), selectedLowerCase);
    }

    private static boolean attemptDiscoveryRec(RecipeNode node, Set<String> selected) {
        if (node.isDiscovered()) {
            for (RecipeNode child : node.getChildren()) {
                if (attemptDiscoveryRec(child, selected)) {
                    return true;
                }
            }
            return false;
        }

        Set<String> required = new HashSet<>();
        for (String req : node.getRequiredIngredients()) {
            required.add(req.trim().toLowerCase());
        }

        if (required.equals(selected)) {
            if (inventory.consumeIngredients(node.getRequiredIngredients())) {
                recipeTree.discoverRecipe(node.getRecipeName());
                System.out.println("Discovery! You brewed: " + node.getRecipeName());
                System.out.println("   " + node.getDescription());

                Potion p = new Potion(node.getRecipeName(), 10, node.getDescription());
                cauldron.enqueuePotion(p);
                return true;
            }
            return false;
        }

        for (RecipeNode child : node.getChildren()) {
            if (attemptDiscoveryRec(child, selected)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Displays the recipe book with discovered/undiscovered status
     */
    private static void viewRecipeBook() {
        recipeTree.displayTree();
    }

    /**
     * Undoes the last inventory action (add/remove ingredient)
     */
    private static void undoLastAction() {
        System.out.println("Undoing last action...");
        inventory.undoLastAction();
    }

    /**
     * Shows current lab statistics
     */
    private static void showLabStats() {
        System.out.println("\nLab Statistics");
        System.out.println("Total ingredients: " + inventory.getAsList().size());
        System.out.println("Potions currently brewing: " + cauldron.queue.size());
        System.out.println("Total known recipes: " + recipeTree.countRecipes());
        System.out.println("Actions in history: " + actionHistory.getStackSize());
    }

    /**
     * Reads and validates input to make sure it's within the specified range
     * @param prompt message to display
     * @param min minimum allowed value
     * @param max maximum allowed value
     * @return valid integer in range
     */
    private static int getInput(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt + ": ");
            String input = scanner.nextLine().trim();
            try {
                int val = Integer.parseInt(input);
                if (val >= min && val <= max) {
                    return val;
                } else {
                    System.out.println("Please enter a number between " + min + " and " + max);
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Try again.");
            }
        }
    }

}
