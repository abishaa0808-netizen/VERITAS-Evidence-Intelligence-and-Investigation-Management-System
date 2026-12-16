
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Evidence {

    public static void addEvidence(Scanner sc, int claimId) {

        System.out.println("\n========================================");
        System.out.println("               ADD EVIDENCE");
        System.out.println("========================================\n");

        System.out.println("  Claim ID : " + claimId + "\n");

        System.out.print("  Enter Evidence Title       : ");
        String title = sc.nextLine();

        System.out.print("\n  Enter Evidence Description : ");
        String description = sc.nextLine();

        System.out.print("\n  Enter Evidence Source      : ");
        String source = sc.nextLine();

        System.out.println("\n----------------------------------------");
        System.out.println("          SELECT EVIDENCE TYPE");
        System.out.println("----------------------------------------\n");

        System.out.println("  1. SUPPORTS\n");
        System.out.println("  2. CONTRADICTS\n");
        System.out.println("  3. NEUTRAL\n");

        System.out.print("  Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        String type;

        switch (choice) {

            case 1:
                type = "SUPPORTS";
                break;

            case 2:
                type = "CONTRADICTS";
                break;

            case 3:
                type = "NEUTRAL";
                break;

            default:
                System.out.println("\n  Invalid evidence type!\n");
                return;
        }

        String sql = "INSERT INTO evidence (claim_id, evidence_title, evidence_description, source, evidence_type) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, claimId);
            ps.setString(2, title);
            ps.setString(3, description);
            ps.setString(4, source);
            ps.setString(5, type);

            int result = ps.executeUpdate();

            if (result > 0) {

                System.out.println("\n========================================");
                System.out.println("          EVIDENCE ADDED SUCCESSFULLY");
                System.out.println("========================================\n");

                System.out.println("  Claim ID      : " + claimId + "\n");
                System.out.println("  Evidence Title: " + title + "\n");
                System.out.println("  Evidence Type : " + type);

                System.out.println("\n========================================");

                InvestigationStack.addActivity(
                    "Evidence added for Claim ID: " + claimId
                );
            }

        } catch (SQLException e) {
            System.out.println("\n  Evidence insertion failed!");
            e.printStackTrace();
        }
    }
}
