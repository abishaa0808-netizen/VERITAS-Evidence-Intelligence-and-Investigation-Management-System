
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Investigator {

    public static void dashboard(Scanner sc, int investigatorId) {

        while (true) {

            System.out.println("\n========================================");
            System.out.println("          INVESTIGATOR DASHBOARD");
            System.out.println("========================================\n");

            System.out.println("  1.  View Submitted Claims\n");
            System.out.println("  2.  Add Evidence\n");
            System.out.println("  3.  Generate Investigation Report\n");
            System.out.println("  4.  View Previous Reports\n");
            System.out.println("  5.  Logout\n");
            System.out.println("  6.  Start Investigation\n");
            System.out.println("  7.  View Investigations\n");
            System.out.println("  8.  Update Investigation Status\n");
            System.out.println("  9.  View Pending Claim Queue\n");
            System.out.println("  10. View Investigation Activity History\n");
            System.out.println("  11. Search Claim by ID\n");
            System.out.println("  12. Sort Claims by ID\n");
            System.out.println("  13. View Evidence Relationship Graph\n");

            System.out.println("========================================");
            System.out.print("  Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("\n  Invalid input. Enter a number.\n");

                if (sc.hasNext()) {
                    sc.next();
                } else {
                    return;
                }

                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    viewClaims();
                    break;

                case 2:
                    System.out.print("\n  Enter Claim ID: ");
                    int evidenceClaimId = sc.nextInt();
                    sc.nextLine();
                    Evidence.addEvidence(sc, evidenceClaimId);
                    break;

                case 3:
                    System.out.print("\n  Enter Claim ID: ");
                    int reportClaimId = sc.nextInt();
                    sc.nextLine();
                    Report.generateReport(reportClaimId);
                    break;

                case 4:
                    Report.viewReports();
                    break;

                case 5:
                    System.out.println("\n  Investigator logged out.\n");
                    return;

                case 6:
                    Investigation.startInvestigation(sc, investigatorId);
                    break;

                case 7:
                    viewInvestigations();
                    break;

                case 8:
                    Investigation.updateInvestigationStatus(sc);
                    break;

                case 9:
                    ClaimQueue.viewPendingClaims();
                    break;

                case 10:
                    InvestigationStack.viewHistory();
                    break;

                case 11:
                    System.out.print("\n  Enter Claim ID to search: ");
                    int searchId = sc.nextInt();
                    sc.nextLine();
                    ClaimSearch.searchClaim(searchId);
                    break;

                case 12:
                    ClaimSort.sortClaims();
                    break;

                case 13:
                    EvidenceGraph.displayGraph();
                    break;

                default:
                    System.out.println("\n  Invalid choice!\n");
            }
        }
    }

    // VIEW SUBMITTED CLAIMS

    public static void viewClaims() {

        String sql = "SELECT * FROM claims";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n========================================");
            System.out.println("             SUBMITTED CLAIMS");
            System.out.println("========================================\n");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("  Claim ID     : " + rs.getInt("claim_id") + "\n");

                System.out.println("  Title        : " + rs.getString("claim_title") + "\n");

                System.out.println("  Description  : " + rs.getString("claim_description") + "\n");

                System.out.println("  Status       : " + rs.getString("status"));

                System.out.println("\n----------------------------------------\n");
            }

            if (!found) {
                System.out.println("  No claims available.\n");
            }

        } catch (SQLException e) {
            System.out.println("\n  Error viewing claims!");
            e.printStackTrace();
        }
    }

    // VIEW INVESTIGATIONS

    public static void viewInvestigations() {

        String sql = "SELECT investigations.investigation_id, investigations.claim_id, " +
                     "claims.claim_title, users.name AS investigator_name, " +
                     "investigations.investigation_date, investigations.investigation_status " +
                     "FROM investigations " +
                     "JOIN claims ON investigations.claim_id = claims.claim_id " +
                     "JOIN users ON investigations.investigator_id = users.user_id";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n========================================");
            System.out.println("           INVESTIGATION RECORDS");
            System.out.println("========================================\n");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("  Investigation ID : " +
                                   rs.getInt("investigation_id") + "\n");

                System.out.println("  Claim ID         : " +
                                   rs.getInt("claim_id") + "\n");

                System.out.println("  Claim Title      : " +
                                   rs.getString("claim_title") + "\n");

                System.out.println("  Investigator     : " +
                                   rs.getString("investigator_name") + "\n");

                System.out.println("  Date             : " +
                                   rs.getDate("investigation_date") + "\n");

                System.out.println("  Status           : " +
                                   rs.getString("investigation_status"));

                System.out.println("\n----------------------------------------\n");
            }

            if (!found) {
                System.out.println("  No investigations found.\n");
            }

        } catch (SQLException e) {
            System.out.println("\n  Error viewing investigations!");
            e.printStackTrace();
        }
    }
}
