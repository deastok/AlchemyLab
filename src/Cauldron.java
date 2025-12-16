import java.util.LinkedList;
import java.util.Queue;

/**
 * Represents the alchemist's cauldron where potions are brewed in order.
 * Uses a Queue to manage brewing sequence.
 */
public class Cauldron {
    public Queue<Potion> queue;

    /**
     * Creates a new empty cauldron
     */
    public Cauldron() {
        queue = new LinkedList<>();
    }

    /**
     * Adds a successful potion to the brewing queue
     */
    public void enqueuePotion(Potion potion) {
        queue.offer(potion);
        System.out.println("Enqueued for brewing: " + potion);
    }

    /**
     * Completes and removes the next potion in the queue
     */
    public Potion dequeuePotion() {
        Potion completed = queue.poll();
        if (completed != null) {
            System.out.println("Brewing complete: " + completed);
        } else {
            System.out.println("No potions brewing.");
        }
        return completed;
    }

    /**
     * Shows the next potion that will finish brewing
     */
    public Potion peekNext() {
        Potion next = queue.peek();
        if (next != null) {
            System.out.println("Next to complete: " + next);
        } else {
            System.out.println("Cauldron is empty.");
        }
        return next;
    }

    /**
     * Displays all potions in the brewing queue
     */
    public void displayQueue() {
        if (queue.isEmpty()) {
            System.out.println("No potions brewing.");
            return;
        }
        System.out.println("Cauldron Queue");
        for (Potion p : queue) {
            System.out.println(p);
        }
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

}
