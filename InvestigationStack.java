

import java.util.Stack;

public class InvestigationStack {

    private static Stack<String> activityHistory = new Stack<>();

    // ADD ACTIVITY TO STACK

    public static void addActivity(String activity) {

        activityHistory.push(activity);

        System.out.println("\n  Activity recorded: " + activity + "\n");
    }

    // VIEW INVESTIGATION HISTORY

    public static void viewHistory() {

        System.out.println("\n========================================");
        System.out.println("        INVESTIGATION ACTIVITY HISTORY");
        System.out.println("========================================\n");

        if (activityHistory.isEmpty()) {
            System.out.println("  No investigation activities recorded.\n");
            return;
        }

        System.out.println("  Latest activities first:\n");

        Stack<String> tempStack = new Stack<>();
        tempStack.addAll(activityHistory);

        int position = 1;

        while (!tempStack.isEmpty()) {

            System.out.println("  " + position + ". " + tempStack.pop() + "\n");

            position++;
        }

        System.out.println("========================================");
    }
}
