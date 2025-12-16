import java.util.ArrayList;
import java.util.List;

/**
 * Manages the recipe book as a tree structure.
 * Supports recursive traversal, discovery, and displays recipes organized by category.
 */
public class RecipeTree {
    private RecipeNode root;

    public RecipeTree() {
        root = new RecipeNode("Alchemy Recipes", "All known potion recipes", new ArrayList<>(), true);
    }

    public RecipeNode getRoot() {
        return root;
    }

    /**
     * Displays the entire recipe tree with indentation
     */
    public void displayTree() {
        System.out.println("Recipe Book:");
        displayTreeRec(root, 0);
    }

    private void displayTreeRec(RecipeNode node, int depth) {
        String indent = "  ".repeat(depth);
        System.out.println(indent + "- " + node);

        for (RecipeNode child : node.getChildren()) {
            displayTreeRec(child, depth + 1);
        }
    }

    /**
     * Searches for a recipe by name using DFS
     */
    public RecipeNode searchRecipe(String name) {
        return searchRecipeRec(root, name);
    }

    private RecipeNode searchRecipeRec(RecipeNode node, String name) {
        if (node.getRecipeName().equalsIgnoreCase(name) && node.isDiscovered()) {
            return node;
        }

        for (RecipeNode child : node.getChildren()) {
            RecipeNode found = searchRecipeRec(child, name);
            if (found != null) {
                return found;
            }
        }
        return null;
    }

    /**
     * Marks a recipe as discovered using recursive search
     */
    public void discoverRecipe(String name) {
        discoverRecipeRec(root, name);
    }

    private boolean discoverRecipeRec(RecipeNode node, String name) {
        if (node.getRecipeName().equalsIgnoreCase(name)) {
            node.discover();
            return true;
        }

        for (RecipeNode child : node.getChildren()) {
            if (discoverRecipeRec(child, name)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Counts all discovered recipes using recursive traversal
     */
    public int countRecipes() {
        return countRecipesRec(root);
    }

    private int countRecipesRec(RecipeNode node) {
        int count = node.isDiscovered() ? 1 : 0;
        for (RecipeNode child : node.getChildren()) {
            count += countRecipesRec(child);
        }
        return count;
    }

    /**
     * Loads all predefined recipes and categories into the tree
     */
    public void loadRecipes() {
        RecipeNode healingCategory = new RecipeNode("Healing Potions", "Potions that restore health", new ArrayList<>(), true);

        RecipeNode basicHealing = new RecipeNode("Basic Healing Potion", "Restores minor health",
                List.of("Mandrake Root", "Water"), false);
        RecipeNode greaterHealing = new RecipeNode("Greater Healing Potion", "Restores major health",
                List.of("Mandrake Root", "Phoenix Feather"), false);
        healingCategory.addChild(basicHealing);
        healingCategory.addChild(greaterHealing);

        RecipeNode offensiveCategory = new RecipeNode("Offensive Potions", "Potions for combat", new ArrayList<>(), true);

        RecipeNode firePotion = new RecipeNode("Fire Blast Potion", "Explodes to inflict fire damage",
                List.of("Phoenix Feather", "Dragon Scale"), false);
        RecipeNode frostPotion = new RecipeNode("Frost Blast Potion", "Freezes the enemy for 5 seconds",
                List.of("Ice Crystal", "Water"), false);
        offensiveCategory.addChild(firePotion);
        offensiveCategory.addChild(frostPotion);

        RecipeNode utilityCategory = new RecipeNode("Utility Potions", "Potions for utility", new ArrayList<>(), true);

        RecipeNode nightVision = new RecipeNode("Night Vision Potion", "See clearly in the dark for 1 minute",
                List.of("Mandrake Root", "Unicorn Horn"), false);
        RecipeNode invis = new RecipeNode("Invisibility Potion", "Become unseen for 1 minute",
                List.of("Ice Crystal", "Unicorn Horn"), false);
        utilityCategory.addChild(nightVision);
        utilityCategory.addChild(invis);

        root.addChild(healingCategory);
        root.addChild(offensiveCategory);
        root.addChild(utilityCategory);

    }

}
