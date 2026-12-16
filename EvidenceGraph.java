
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

public class EvidenceGraph {

    // DISPLAY EVIDENCE RELATIONSHIP GRAPH

    public static void displayGraph() {

        HashMap<Integer, ArrayList<String>> graph = new HashMap<>();

        String sql = "SELECT claims.claim_id, claims.claim_title, " +
                     "evidence.evidence_id, evidence.evidence_title " +
                     "FROM claims " +
                     "LEFT JOIN evidence ON claims.claim_id = evidence.claim_id " +
                     "ORDER BY claims.claim_id";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            HashMap<Integer, String> claimNames = new HashMap<>();

            while (rs.next()) {

                int claimId = rs.getInt("claim_id");
                String claimTitle = rs.getString("claim_title");

                claimNames.put(claimId, claimTitle);

                graph.putIfAbsent(claimId, new ArrayList<>());

                int evidenceId = rs.getInt("evidence_id");

                if (!rs.wasNull()) {

                    String evidenceTitle = rs.getString("evidence_title");

                    graph.get(claimId).add(
                        "Evidence ID: " + evidenceId +
                        " - " + evidenceTitle
                    );
                }
            }

            System.out.println("\n========================================");
            System.out.println("       EVIDENCE RELATIONSHIP GRAPH");
            System.out.println("========================================\n");

            if (graph.isEmpty()) {
                System.out.println("  No claims available.\n");
                return;
            }

            for (int claimId : graph.keySet()) {

                System.out.println("  Claim ID : " + claimId + "\n");

                System.out.println("  Claim    : " + claimNames.get(claimId) + "\n");

                System.out.println("             |");

                for (String evidence : graph.get(claimId)) {

                    System.out.println("             |------> " + evidence);
                }

                if (graph.get(claimId).isEmpty()) {
                    System.out.println("             No evidence connected.");
                }

                System.out.println("\n----------------------------------------\n");
            }

            System.out.println("  Graph displayed successfully!\n");

            System.out.println("========================================");

        } catch (SQLException e) {
            System.out.println("\n  Unable to display evidence graph!");
            e.printStackTrace();
        }
    }
}

