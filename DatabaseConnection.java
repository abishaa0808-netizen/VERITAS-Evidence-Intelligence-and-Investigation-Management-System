
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    public static Connection getConnection() throws SQLException {

        String url = "jdbc:mysql://localhost:3306/veritas_db";
        String username = "root";
        String password = "Agustin@2588";

        return DriverManager.getConnection(url, username, password);
    }
}
