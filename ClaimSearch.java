
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ClaimSearch {

    // SEARCH CLAIM USING LINEAR SEARCH

    public static void searchClaim(int searchId) {

        ArrayList<Integer> claimIds = new ArrayList<>();

        String sql = "SELECT claim_id FROM claims ORDER BY claim_id";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                claimIds.add(rs.getInt("claim_id"));
            }

            boolean found = false;

            // LINEAR SEARCH

            for (int id : claimIds) {

                if (id == searchId) {
                    found = true;
                    break;
                }
            }

            if (found) {

                String searchSql = "SELECT * FROM claims WHERE claim_id = ?";

                try (PreparedStatement searchPs = con.prepareStatement(searchSql)) {

                    searchPs.setInt(1, searchId);

                    try (ResultSet searchRs = searchPs.executeQuery()) {

                        if (searchRs.next()) {

                            System.out.println("\n========================================");
                            System.out.println("              CLAIM FOUND");
                            System.out.println("========================================\n");

                            System.out.println("  Claim ID     : " +
                                    searchRs.getInt("claim_id") + "\n");

                            System.out.println("  Title        : " +
                                    searchRs.getString("claim_title") + "\n");

                            System.out.println("  Description  : " +
                                    searchRs.getString("claim_description") + "\n");

                            System.out.println("  Status       : " +
                                    searchRs.getString("status"));

                            System.out.println("\n========================================");
                        }
                    }
                }

            } else {

                System.out.println("\n========================================");
                System.out.println("             CLAIM NOT FOUND");
                System.out.println("========================================\n");

                System.out.println("  No claim exists with ID: " + searchId + "\n");
            }

        } catch (SQLException e) {
            System.out.println("\n  Claim search failed!");
            e.printStackTrace();
        }
    }
}
