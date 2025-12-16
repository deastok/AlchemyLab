/**
 * Represents a magical ingredient with name, potency, and quantity.
 */
public class Ingredient implements Comparable<Ingredient> {
        private String name;
        private int potency;
        private int quantity;

        public Ingredient(String name, int potency, int quantity) {
            this.name = name;
            this.potency = potency;
            this.quantity = quantity;
        }

    public String getName() {
        return name;
    }

    public int getPotency() {
        return potency;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return name + " (Potency: " + potency + ", Quantity: " + quantity + ")";
    }

    /**
     * Compares ingredients by potency for sorting
     */
    @Override
    public int compareTo(Ingredient other) {
        return Integer.compare(this.potency, other.potency);
    }
}
