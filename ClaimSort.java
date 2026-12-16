
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ClaimSort {

    // SORT CLAIMS USING BUBBLE SORT

    public static void sortClaims() {

        ArrayList<Integer> claimIds = new ArrayList<>();

        String sql = "SELECT claim_id FROM claims";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                claimIds.add(rs.getInt("claim_id"));
            }

            // BUBBLE SORT

            for (int i = 0; i < claimIds.size() - 1; i++) {

                for (int j = 0; j < claimIds.size() - i - 1; j++) {

                    if (claimIds.get(j) > claimIds.get(j + 1)) {

                        int temp = claimIds.get(j);

                        claimIds.set(j, claimIds.get(j + 1));

                        claimIds.set(j + 1, temp);
                    }
                }
            }

            System.out.println("\n========================================");
            System.out.println("              SORTED CLAIMS");
            System.out.println("========================================\n");

            if (claimIds.isEmpty()) {
                System.out.println("  No claims available.\n");
                return;
            }

            for (int id : claimIds) {

                System.out.println("  Claim ID : " + id + "\n");
            }

            System.out.println("  Claims sorted successfully!\n");

            System.out.println("========================================");

        } catch (SQLException e) {
            System.out.println("\n  Unable to sort claims!");
            e.printStackTrace();
        }
    }
}
