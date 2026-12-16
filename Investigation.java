
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Investigation {

    // START INVESTIGATION

    public static void startInvestigation(Scanner sc, int investigatorId) {

        String sql = "SELECT c.claim_id, c.claim_title FROM claims c " +
                     "WHERE NOT EXISTS (" +
                     "SELECT 1 FROM investigations i " +
                     "WHERE i.claim_id = c.claim_id) " +
                     "ORDER BY c.claim_id";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            Map<Integer, Integer> claimMap = new LinkedHashMap<>();

            System.out.println("\n========================================");
            System.out.println("             AVAILABLE CLAIMS");
            System.out.println("========================================\n");

            int number = 1;

            while (rs.next()) {

                int claimId = rs.getInt("claim_id");
                String title = rs.getString("claim_title");

                claimMap.put(number, claimId);

                System.out.println("  Selection Number : " + number);
                System.out.println("  Claim ID         : " + claimId);
                System.out.println("  Claim Title      : " + title);
                System.out.println("----------------------------------------");

                number++;
            }

            if (claimMap.isEmpty()) {
                System.out.println("  No available claims to investigate.\n");
                return;
            }

            System.out.println("\n  IMPORTANT: Enter the Selection Number,");
            System.out.print("  NOT the Claim ID: ");

            if (!sc.hasNextInt()) {
                System.out.println("\n  Invalid input!");
                sc.nextLine();
                return;
            }

            int choice = sc.nextInt();
            sc.nextLine();

            if (!claimMap.containsKey(choice)) {
                System.out.println("\n  Invalid selection!");
                return;
            }

            int claimId = claimMap.get(choice);

            String insertSql = "INSERT INTO investigations " +
                "(claim_id, investigator_id, investigation_date, investigation_status) " +
                "VALUES (?, ?, ?, ?)";

            try (PreparedStatement insert = con.prepareStatement(insertSql)) {

                insert.setInt(1, claimId);
                insert.setInt(2, investigatorId);
                insert.setDate(3, java.sql.Date.valueOf(LocalDate.now()));
                insert.setString(4, "IN_PROGRESS");

                int result = insert.executeUpdate();

                if (result > 0) {

                    System.out.println("\n========================================");
                    System.out.println("       INVESTIGATION STARTED");
                    System.out.println("========================================");
                    System.out.println("  Claim ID        : " + claimId);
                    System.out.println("  Investigator ID : " + investigatorId);
                    System.out.println("  Date            : " + LocalDate.now());
                    System.out.println("  Status          : IN_PROGRESS");
                    System.out.println("========================================");

                    InvestigationStack.addActivity(
                        "Investigation started for Claim ID: " + claimId
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("\n  Investigation could not be started!");
            e.printStackTrace();
        }
    }


    // UPDATE INVESTIGATION STATUS

    public static void updateInvestigationStatus(Scanner sc) {

        String sql = "SELECT i.investigation_id, i.claim_id, " +
                     "c.claim_title, i.investigation_status " +
                     "FROM investigations i " +
                     "JOIN claims c ON i.claim_id = c.claim_id " +
                     "WHERE i.investigation_status = 'IN_PROGRESS' " +
                     "ORDER BY i.investigation_id";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            Map<Integer, Integer> investigationMap = new LinkedHashMap<>();

            System.out.println("\n========================================");
            System.out.println("        UPDATE INVESTIGATION");
            System.out.println("========================================\n");

            int number = 1;

            while (rs.next()) {

                int investigationId = rs.getInt("investigation_id");
                int claimId = rs.getInt("claim_id");

                investigationMap.put(number, investigationId);

                System.out.println("  Selection Number : " + number);
                System.out.println("  Investigation ID : " + investigationId);
                System.out.println("  Claim ID         : " + claimId);
                System.out.println("  Claim Title      : " +
                                   rs.getString("claim_title"));
                System.out.println("  Current Status   : " +
                                   rs.getString("investigation_status"));
                System.out.println("----------------------------------------");

                number++;
            }

            if (investigationMap.isEmpty()) {
                System.out.println("  No pending investigations to update.\n");
                return;
            }

            System.out.println("\n  IMPORTANT: Enter the Selection Number,");
            System.out.print("  NOT the Investigation ID or Claim ID: ");

            if (!sc.hasNextInt()) {
                System.out.println("\n  Invalid input!");
                sc.nextLine();
                return;
            }

            int choice = sc.nextInt();
            sc.nextLine();

            if (!investigationMap.containsKey(choice)) {
                System.out.println("\n  Invalid selection!");
                return;
            }

            int investigationId = investigationMap.get(choice);

            System.out.println("\n  Select New Status:");
            System.out.println("  1. IN_PROGRESS");
            System.out.println("  2. COMPLETED");

            System.out.print("\n  Enter status choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("\n  Invalid input!");
                sc.nextLine();
                return;
            }

            int statusChoice = sc.nextInt();
            sc.nextLine();

            String newStatus;

            if (statusChoice == 1) {
                newStatus = "IN_PROGRESS";
            } else if (statusChoice == 2) {
                newStatus = "COMPLETED";
            } else {
                System.out.println("\n  Invalid status selection!");
                return;
            }

            String updateSql = "UPDATE investigations " +
                "SET investigation_status = ? " +
                "WHERE investigation_id = ? " +
                "AND investigation_status = 'IN_PROGRESS'";

            try (PreparedStatement update = con.prepareStatement(updateSql)) {

                update.setString(1, newStatus);
                update.setInt(2, investigationId);

                int result = update.executeUpdate();

                if (result > 0) {

                    System.out.println("\n========================================");
                    System.out.println("      INVESTIGATION UPDATED");
                    System.out.println("========================================");

                    if (newStatus.equals("COMPLETED")) {
                        InvestigationStack.addActivity(
                            "Investigation completed. Investigation ID: "
                            + investigationId
                        );
                    }

                    String verifySql =
                        "SELECT i.investigation_id, i.claim_id, " +
                        "c.claim_title, i.investigation_status " +
                        "FROM investigations i " +
                        "JOIN claims c ON i.claim_id = c.claim_id " +
                        "WHERE i.investigation_id = ?";

                    try (PreparedStatement verify =
                            con.prepareStatement(verifySql)) {

                        verify.setInt(1, investigationId);

                        try (ResultSet updated = verify.executeQuery()) {

                            if (updated.next()) {

                                System.out.println("  Investigation ID : " +
                                    updated.getInt("investigation_id"));

                                System.out.println("  Claim ID         : " +
                                    updated.getInt("claim_id"));

                                System.out.println("  Claim Title      : " +
                                    updated.getString("claim_title"));

                                System.out.println("  Updated Status   : " +
                                    updated.getString("investigation_status"));
                            }
                        }
                    }

                    System.out.println("========================================");

                } else {
                    System.out.println("\n  Investigation could not be updated!");
                }
            }

        } catch (SQLException e) {
            System.out.println("\n  Unable to update investigation status!");
            e.printStackTrace();
        }
    }
}
