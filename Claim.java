
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Claim {

    public static void submitClaim(Scanner sc, int userId) {

        System.out.println("\n========================================");
        System.out.println("             SUBMIT A CLAIM");
        System.out.println("========================================\n");

        System.out.print("  Enter Claim Title       : ");
        String title = sc.nextLine();

        System.out.print("\n Enter Claim Description (optional): ");
String description = sc.nextLine();

if (description.trim().isEmpty()) {
    description = "Not provided";
}

        String sql = "INSERT INTO claims (user_id, claim_title, claim_description, status) VALUES (?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, title);
            ps.setString(3, description);
            ps.setString(4, "PENDING");

            int result = ps.executeUpdate();

            if (result > 0) {

                System.out.println("\n========================================");
                System.out.println("          CLAIM SUBMITTED");
                System.out.println("========================================\n");

                System.out.println("  Claim Title : " + title);
                System.out.println("  Status      : PENDING");

                System.out.println("\n========================================");
            }

        } catch (SQLException e) {
            System.out.println("\n  Claim submission failed!");
            e.printStackTrace();
        }
    }
}
