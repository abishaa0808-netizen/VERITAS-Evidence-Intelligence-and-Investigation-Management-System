
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n========================================");
            System.out.println("              VERITAS SYSTEM");
            System.out.println("       Evidence Intelligence System");
            System.out.println("========================================\n");

            System.out.println("  1. User Login\n");
            System.out.println("  2. Investigator Login\n");
            System.out.println("  3. Create User Account\n");
            System.out.println("  4. Create Investigator Account\n");
            System.out.println("  5. Exit\n");

            System.out.println("========================================");
            System.out.print("  Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("\n  Please enter a number (1 to 5).");
                sc.nextLine();
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    int userId = Login.login("USER", sc);

                    if (userId != -1) {
                        Claim.submitClaim(sc, userId);
                    }
                    break;

                case 2:
                    int investigatorId = Login.login("INVESTIGATOR", sc);

                    if (investigatorId != -1) {
                        Investigator.dashboard(sc, investigatorId);
                    }
                    break;

                case 3:
                    Registration.register("USER", sc);
                    break;

                case 4:
                    Registration.register("INVESTIGATOR", sc);
                    break;

                case 5:
                    System.out.println("\n  Thank you for using VERITAS!");
                    sc.close();
                    return;

                default:
                    System.out.println("\n  Invalid choice!");
            }
        }
    }
}
