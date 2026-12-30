import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/*
 * Day 1 - JDBC Database Connection
 * Author: Pooja Avhad
 *
 * Purpose: Connect Java application with MySQL
 * JDBC Driver: MySQL Connector/J (Type 4)
 */

public class JDBCConnection {

    public static void main(String[] args) {

        // Database connection details
        String url = "jdbc:mysql://localhost:3306/collage_db";
        String username = "root";

        // Read password securely from environment variable
        String password = System.getenv("MYSQL_PASSWORD");

        // Establish database connection
        try (Connection con = DriverManager.getConnection(
                url, username, password)) {

            System.out.println("Database Connected Successfully!");

        } catch (SQLException e) {

            // Handle database connection errors
            System.out.println("Connection Failed!");
            System.out.println(e.getMessage());
        }
    }
}

/*
 * Output:
 * Database Connected Successfully!
 *
 * Note:
 * Try-with-resources automatically closes the connection.
 * Set MYSQL_PASSWORD before running the program.
 * MySQL Connector/J must be available in the classpath.
 */
