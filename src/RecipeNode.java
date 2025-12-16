import java.util.ArrayList;
import java.util.List;

/**
 * A node in the recipe tree representing either a category or a specific potion recipe.
 */
public class RecipeNode {
    private String recipeName;
    private String description;
    private List<String> requiredIngredients;
    private List<RecipeNode> children;
    private boolean discovered;

    public RecipeNode(String recipeName, String description, List<String> requiredIngredients, boolean discovered) {
        this.recipeName = recipeName;
        this.description = description;
        this.requiredIngredients = requiredIngredients != null ? requiredIngredients : new ArrayList<>();
        this.children = new ArrayList<>();
        this.discovered = discovered;
    }

    public void addChild(RecipeNode child) {
        children.add(child);
    }

    public boolean isDiscovered() {
        return discovered;
    }

    public void discover() {
        this.discovered = true;
    }

    public String getRecipeName() {
        return recipeName;
    }

    public String getDescription() {
        return description;
    }

    public List<String> getRequiredIngredients() {
        return requiredIngredients;
    }

    public List<RecipeNode> getChildren() {
        return children;
    }

    @Override
    public String toString() {
        if (!discovered) {
            return "??? - Undiscovered (Requires: ???)";
        }
        return recipeName + " - " + description +
                " (Requires: " + String.join(", ", requiredIngredients) + ")";
    }
}
