import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // Change DB URL / user / password for your system
    private static final String URL = "jdbc:mysql://localhost:3306/smart_lost_found_db";
    private static final String USER = "root";      // your MySQL username
    private static final String PASSWORD = "nithidd30";  // your MySQL password

    public static Connection getConnection() throws SQLException {
        // For older drivers, uncomment the below
        /*
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        */
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
