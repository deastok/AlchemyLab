import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Manages the history of user actions using a Stack
 */
public class ActionHistory {

    private Deque<Action> stack;

    /**
     * Creates a new empty action history
     */
    public ActionHistory() {
        stack = new ArrayDeque<>();
    }

    /**
     * Records a new action and prints confirmation
     */
    public void pushAction(Action action) {
        stack.push(action);
        System.out.println("Action recorded: " + action.getDescription());
    }

    /**
     * Undoes and removes the most recent action.
     * @return the undone action, or null if no actions exist
     */
    public Action popAction() {
        if (stack.isEmpty()) {
            System.out.println("No actions to undo.");
            return null;
        }
        Action undone = stack.pop();
        System.out.println("Undone: " + undone.getDescription());
        return undone;
    }

    /**
     * Displays all recorded actions from most recent to oldest
     */
    public void displayHistory() {
        if (stack.isEmpty()) {
            System.out.println("No action history.");
            return;
        }
        System.out.println("Action History:");
        for (Action a : stack) {
            System.out.println("- " + a);
        }
    }

    public int getStackSize() {
        return stack.size();
    }

    public Action peekLast() {
        return stack.peek();
    }

    public boolean isEmpty() {
        return stack.isEmpty();
    }

}
