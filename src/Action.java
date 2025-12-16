/**
 * Represents a single action performed that can be undone.
 * Used by the ActionHistory stack
 */
public class Action {
    private String description;
    private String type;
    private Ingredient affectedIngredient;

    /**
     * Constructs a new action with type, description, and affected ingredient
     */
    public Action(String type, String description, Ingredient ingredient) {
        this.type = type;
        this.description = description;
        this.affectedIngredient = ingredient;
    }

    public String getDescription() {
        return description;
    }

    public String getType() {
        return type;
    }

    public Ingredient getAffectedIngredient() {
        return affectedIngredient;
    }

    @Override
    public String toString() {
        return description;
    }
}
