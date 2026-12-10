import java.sql.*;
public class JDBCConnection {
    public static void main(String[] args){
        try {
            // Load the JDBC driver
            Class.forName("lib/com.mysql.cj.jdbc.Driver");
            
            // Establish a connection to the database
            String url = "jdbc:mysql://localhost:3306/mydatabase";
            String user = "root";
            String password = "password";
            Connection connection = DriverManager.getConnection(url, user, password);
            
            System.out.println("Connection established successfully!");
            
            // Close the connection
            connection.close();
        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("SQL Exception: " + e.getMessage());
        }
    }
}
