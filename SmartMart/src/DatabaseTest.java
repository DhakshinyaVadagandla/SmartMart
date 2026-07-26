import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseTest {
    public static void main(String[] args) {
        // Replace 'your_database_name' with the actual database name in MySQL
        String url = "jdbc:mysql://localhost:3306/smartmart_db"; 
        
        // Replace with your MySQL username and password (default username is usually 'root')
        String user = "root"; 
        String password = "root"; 

        try {
            // Establish connection
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to MySQL database successfully!");
            
            // Always close the connection when done
            conn.close(); 
        } catch (SQLException e) {
            System.err.println("Database connection failed!");
            e.printStackTrace();
        }
    }
}