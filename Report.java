
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class Report {

    // GENERATE INVESTIGATION REPORT

    public static void generateReport(int claimId) {

        ArrayList<String> evidenceList = new ArrayList<>();

        String sql = "SELECT evidence_type FROM evidence WHERE claim_id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, claimId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    evidenceList.add(rs.getString("evidence_type"));
                }
            }

            int supporting = 0;
            int contradicting = 0;
            int neutral = 0;

            for (String type : evidenceList) {

                if (type.equals("SUPPORTS")) {
                    supporting++;
                } else if (type.equals("CONTRADICTS")) {
                    contradicting++;
                } else if (type.equals("NEUTRAL")) {
                    neutral++;
                }
            }

            int total = evidenceList.size();

            String assessment = "INCONCLUSIVE";
            String gaps;

            if (total == 0) {
                gaps = "No evidence submitted.";
            } else {
                gaps = "Independent verification is required before confirming the claim.";
            }

            System.out.println("\n========================================");
            System.out.println("             VERITAS REPORT");
            System.out.println("========================================\n");

            System.out.println("  Claim ID          : " + claimId + "\n");

            System.out.println("  Total Evidence    : " + total + "\n");

            System.out.println("  Supporting        : " + supporting + "\n");

            System.out.println("  Contradicting     : " + contradicting + "\n");

            System.out.println("  Neutral           : " + neutral + "\n");

            System.out.println("----------------------------------------\n");

            System.out.println("  Evidence Gaps     : " + gaps + "\n");

            System.out.println("  Final Assessment  : " + assessment);

            System.out.println("\n========================================");

            String insert = "INSERT INTO reports " +
                    "(claim_id, total_evidence, supporting, contradicting, neutral, final_assessment, evidence_gaps) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)";

            try (PreparedStatement reportPs = con.prepareStatement(insert)) {

                reportPs.setInt(1, claimId);
                reportPs.setInt(2, total);
                reportPs.setInt(3, supporting);
                reportPs.setInt(4, contradicting);
                reportPs.setInt(5, neutral);
                reportPs.setString(6, assessment);
                reportPs.setString(7, gaps);

                reportPs.executeUpdate();

                System.out.println("\n  Report saved successfully!\n");

                InvestigationStack.addActivity(
                    "Investigation report generated for Claim ID: " + claimId
                );
            }

        } catch (SQLException e) {
            System.out.println("\n  Report generation failed!");
            e.printStackTrace();
        }
    }

    // VIEW PREVIOUS REPORTS

    public static void viewReports() {

        String sql = "SELECT reports.*, claims.claim_title FROM reports " +
                     "JOIN claims ON reports.claim_id = claims.claim_id";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n========================================");
            System.out.println("        PREVIOUS INVESTIGATION REPORTS");
            System.out.println("========================================\n");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("  Report ID         : " + rs.getInt("report_id") + "\n");

                System.out.println("  Claim ID          : " + rs.getInt("claim_id") + "\n");

                System.out.println("  Claim Title       : " + rs.getString("claim_title") + "\n");

                System.out.println("  Total Evidence    : " + rs.getInt("total_evidence") + "\n");

                System.out.println("  Supporting        : " + rs.getInt("supporting") + "\n");

                System.out.println("  Contradicting     : " + rs.getInt("contradicting") + "\n");

                System.out.println("  Neutral           : " + rs.getInt("neutral") + "\n");

                System.out.println("  Evidence Gaps     : " + rs.getString("evidence_gaps") + "\n");

                System.out.println("  Final Assessment  : " + rs.getString("final_assessment"));

                System.out.println("\n----------------------------------------\n");
            }

            if (!found) {
                System.out.println("  No previous reports found.\n");
            }

        } catch (SQLException e) {
            System.out.println("\n  Unable to retrieve reports!");
            e.printStackTrace();
        }
    }
}
