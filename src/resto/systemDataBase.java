
package resto;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class systemDataBase {

    // Change these to match your database
    private static final String URL = "jdbc:mysql://localhost:3306/restaurant"; // your DB name
    private static final String USER = "root"; // default XAMPP MySQL user
    private static final String PASSWORD = ""; // default XAMPP MySQL password is empty

    public static Connection connectDB() {
        Connection conn = null;
        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Connect to database
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Database Connected!");
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Connection Failed!");
            e.printStackTrace();
        }
        return conn;
    }
}
