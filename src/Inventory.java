import java.util.*;

/**
 * Manages the alchemist's collection of ingredients.
 * Uses a LinkedList for dynamic storage and supports sorting, searching, and foraging.
 * Uses ActionHistory for undo functionality
 */
public class Inventory {

    private LinkedList<Ingredient> ingredients;
    private ActionHistory actionHistory;


    public Inventory(ActionHistory history) {
        ingredients = new LinkedList<>();
        this.actionHistory = history;
    }

    /**
     * Undoes the last add/remove action using the action history stack
     */
    public void undoLastAction() {
        if (actionHistory.isEmpty()) return;

        Action last = actionHistory.peekLast();
        if (last == null) return;

        actionHistory.popAction();

        if ("ADD_INGREDIENT".equals(last.getType())) {
            Ingredient ing = last.getAffectedIngredient();
            if (ing != null) {
                ingredients.remove(ing);
                System.out.println("Undo: Removed " + ing.getName());
            }
        } else if ("REMOVE_INGREDIENT".equals(last.getType())) {
            Ingredient ing = last.getAffectedIngredient();
            if (ing != null) {
                ingredients.add(ing);
                System.out.println("Undo: Re-added " + ing.getName());
            }
        }
    }

    /**
     * Adds an ingredient. If it already exists, increases quantity instead.
     * Records action
     */
    public void addIngredient(String name, int potency, int quantity) {
        Ingredient existing = findByName(name);
        if (existing != null) {
            existing.setQuantity(existing.getQuantity() + quantity);
            actionHistory.pushAction(new Action("ADD_INGREDIENT", "Added " + quantity + " to " + name, existing));
            System.out.println("Updated: " + existing);
        } else {
            Ingredient ing = new Ingredient(name, potency, quantity);
            ingredients.add(ing);
            actionHistory.pushAction(new Action("ADD_INGREDIENT", "Added " + ing.getName(), ing));
            System.out.println("Added: " + ing);
        }
    }

    /**
     * Removes an ingredient by name and records action
     */
    public boolean removeIngredient(String name) {
        Ingredient found = findByName(name);
        if (found != null) {
            ingredients.remove(found);
            actionHistory.pushAction(new Action("REMOVE_INGREDIENT", "Removed " + name, found));
            System.out.println("Removed: " + name);
            return true;
        }
        System.out.println("Ingredient not found: " + name);
        return false;
    }

    /**
     * Finds an ingredient by exact name (ignores case)
     */
    public Ingredient findByName(String name) {
        for (Ingredient ing : ingredients) {
            if (ing.getName().equalsIgnoreCase(name)) {
                return ing;
            }
        }
        return null;
    }

    /**
     * Sorts ingredients by potency using merge sort
     */
    public void sortByPotencyMergeSort() {
        List<Ingredient> list = getAsList();
        List<Ingredient> sorted = mergeSort(list);
        ingredients = new LinkedList<>(sorted);
        System.out.println("Ingredients sorted by potency");
    }

    private List<Ingredient> mergeSort(List<Ingredient> list) {
        if (list.size() <= 1) {
            return list;
        }

        int mid = list.size() / 2;
        List<Ingredient> left = new ArrayList<>(list.subList(0, mid));
        List<Ingredient> right = new ArrayList<>(list.subList(mid, list.size()));

        left = mergeSort(left);
        right = mergeSort(right);

        return merge(left, right);
    }

    private List<Ingredient> merge(List<Ingredient> left, List<Ingredient> right) {
        List<Ingredient> res = new ArrayList<>();
        int i = 0, j = 0;

        while (i < left.size() && j < right.size()) {
            if (left.get(i).getPotency() <= right.get(j).getPotency()) {
                res.add(left.get(i++));
            } else {
                res.add(right.get(j++));
            }
        }

        while (i < left.size()) res.add(left.get(i++));
        while (j < right.size()) res.add(right.get(j++));

        return res;
    }

    /**
     * Searches for an ingredient with exact potency using binary search.
     * Sorts the list first using merge sort.
     */
    public Ingredient binarySearchByPotency(int targetPotency) {
        List<Ingredient> list = getAsList();
        list = mergeSort(list);

        int low = 0;
        int high = list.size() - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int midPotency = list.get(mid).getPotency();

            if (midPotency == targetPotency) {
                return list.get(mid);
            } else if (midPotency < targetPotency) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return null;
    }

    /**
     * Displays all ingredients in current order
     */
    public void display() {
        if (ingredients.isEmpty()) {
            System.out.println("No ingredients in inventory.");
        } else {
            System.out.println("Ingredients:");
            for (Ingredient ing : ingredients) {
                System.out.println(ing);
            }
        }
    }

    /**
     * @return a copy of the ingredient list as an ArrayList
     */
    public List<Ingredient> getAsList() {
        return new ArrayList<>(ingredients);
    }

    private static final String[] possibleIngredients = {
        "Mandrake Root", "Phoenix Feather", "Dragon Scale", "Unicorn Horn", "Ice Crystal", "Water"
    };

    /**
     * Simulates finding random ingredients in the wild
     */
    public void forageIngredients() {
        Random rand = new Random();
        int numFound = rand.nextInt(3) + 1;
        System.out.println("Foraging... You found " + numFound + " ingredients!");
        for (int i = 0; i < numFound; i++) {
            String name = possibleIngredients[rand.nextInt(possibleIngredients.length)];
            int potency = rand.nextInt(10) + 5;
            int quantity = rand.nextInt(3) + 1;
            addIngredient(name, potency, quantity);
        }
    }

    /**
     * Consumes one unit of each required ingredient if available.
     * @return true if all ingredients were consumed successfully
     */
    public boolean consumeIngredients(List<String> required) {
        for (String reqName : required) {
            Ingredient ing = findByName(reqName);
            if (ing == null || ing.getQuantity() < 1) {
                System.out.println("Missing or insufficient amount: " + reqName);
                return false;
            }
        }

        for (String reqName : required) {
            Ingredient ing = findByName(reqName);
            ing.setQuantity(ing.getQuantity() - 1);
            System.out.println("Used 1 " + reqName);
        }
        return true;
    }

}
