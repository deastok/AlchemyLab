/**
 * Represents a potion that has been successfully brewed and is waiting
 * or has finished brewing in the cauldron.
 */
public class Potion {
    private String name;
    private int brewingTime;
    private String effect;

    public Potion(String name, int brewingTime, String effect) {
        this.name = name;
        this.brewingTime = brewingTime;
        this.effect = effect;
    }

    public String getName() {
        return name;
    }

    public int getBrewingTime() {
        return brewingTime;
    }

    public String getEffect() {
        return effect;
    }

    @Override
    public String toString() {
        return name + " (Brew Time: " + brewingTime + " min, Effect: " + effect + ")";
    }
}
