
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Login {

    public static int login(String role, Scanner sc) {

        System.out.println("\n========================================");
        System.out.println("              " + role + " LOGIN");
        System.out.println("========================================\n");

        System.out.print("  Enter Username : ");
        String username = sc.nextLine();

        String password = PasswordUtil.readPassword(sc);

        String sql = "SELECT * FROM users WHERE username = ? AND password = ? AND role = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, role);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    int userId = rs.getInt("user_id");

                    System.out.println("\n========================================");
                    System.out.println("             LOGIN SUCCESSFUL");
                    System.out.println("========================================\n");

                    System.out.println("  Welcome, " + rs.getString("name") + "\n");

                    if (role.equals("USER")) {
                        System.out.println("  Welcome to User Dashboard\n");
                    } else {
                        System.out.println("  Welcome to Investigator Dashboard\n");
                    }

                    return userId;

                } else {
                    System.out.println("\n  Invalid Username or Password!\n");
                }
            }

        } catch (SQLException e) {
            System.out.println("\n  Database Error!");
            e.printStackTrace();
        }

        return -1;
    }
}






