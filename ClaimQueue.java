
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.Queue;

public class ClaimQueue {

    // VIEW PENDING CLAIMS USING QUEUE

    public static void viewPendingClaims() {

        Queue<String> pendingClaims = new LinkedList<>();

        String sql = "SELECT claim_id, claim_title FROM claims " +
                     "WHERE status = 'PENDING' ORDER BY claim_id ASC";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                int claimId = rs.getInt("claim_id");
                String title = rs.getString("claim_title");

                pendingClaims.add(
                    "Claim ID: " + claimId + " - " + title
                );
            }

            System.out.println("\n========================================");
            System.out.println("          PENDING CLAIM QUEUE");
            System.out.println("========================================\n");

            if (pendingClaims.isEmpty()) {
                System.out.println("  No pending claims found.\n");
                return;
            }

            int position = 1;

            while (!pendingClaims.isEmpty()) {

                System.out.println("  Position : " + position + "\n");

                System.out.println("  " + pendingClaims.poll());

                System.out.println("\n----------------------------------------\n");

                position++;
            }

            System.out.println("  All pending claims displayed!\n");

            System.out.println("========================================");

        } catch (SQLException e) {
            System.out.println("\n  Unable to load pending claims!");
            e.printStackTrace();
        }
    }
}
