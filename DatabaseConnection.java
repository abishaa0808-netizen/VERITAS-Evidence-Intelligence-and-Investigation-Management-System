
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    public static Connection getConnection() throws SQLException {

        String url = "jdbc:mysql://localhost:3306/veritas_db";
        String username = "root";
        String password = System.getenv("VERITAS_DB_PASSWORD");

        if (password == null || password.isEmpty()) {
            throw new SQLException("Database password is not configured!");
        }


        return DriverManager.getConnection(url, username, password);
    }
}
