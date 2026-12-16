
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Registration {

    public static void register(String role, Scanner sc) {

        System.out.println("\n========================================");

        if (role.equals("USER")) {
            System.out.println("           USER REGISTRATION");
        } else {
            System.out.println("      INVESTIGATOR REGISTRATION");
        }

        System.out.println("========================================\n");

        System.out.print("  Enter Name: ");
        String name = sc.nextLine();

        System.out.print("  Enter Username: ");
        String username = sc.nextLine();

        String password = PasswordUtil.readPassword(sc);

System.out.print("  Confirm Password: ");
String confirmPassword = PasswordUtil.readPassword(sc);

        if (name.trim().isEmpty() ||
            username.trim().isEmpty() ||
            password.isEmpty()) {

            System.out.println("\n  All fields are required!");
            return;
        }

        if (!password.equals(confirmPassword)) {
            System.out.println("\n  Passwords do not match!");
            return;
        }

        String checkSql =
            "SELECT user_id FROM users WHERE username = ?";

        String insertSql =
            "INSERT INTO users (name, username, password, role) " +
            "VALUES (?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection()) {

            try (PreparedStatement check =
                    con.prepareStatement(checkSql)) {

                check.setString(1, username);

                try (ResultSet rs = check.executeQuery()) {

                    if (rs.next()) {
                        System.out.println(
                            "\n  Username already exists! Try another."
                        );
                        return;
                    }
                }
            }

            try (PreparedStatement ps =
                    con.prepareStatement(insertSql)) {

                ps.setString(1, name);
                ps.setString(2, username);
                ps.setString(3, password);
                ps.setString(4, role);

                int rows = ps.executeUpdate();

                if (rows > 0) {

                    System.out.println("\n========================================");

                    if (role.equals("USER")) {
                        System.out.println(
                            "       USER ACCOUNT CREATED!"
                        );
                    } else {
                        System.out.println(
                            "   INVESTIGATOR ACCOUNT CREATED!"
                        );
                    }

                    System.out.println("========================================");
                    System.out.println("\n  You can now login using your credentials.");

                }
            }

        } catch (SQLException e) {

            System.out.println("\n  Registration Failed!");
            e.printStackTrace();
        }
    }
}
