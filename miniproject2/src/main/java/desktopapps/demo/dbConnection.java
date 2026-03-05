package desktopapps.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Utility class for managing database connections.
 * Provides a static method to get a connection to the restaurant management database.
 */
public class dbConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/Restaurant_management";
    private static final String USER = "root";
    private static final String PASSWORD = "123456";

    /**
     * Gets a connection to the restaurant management database.
     * @return a Connection object
     * @throws SQLException if a database access error occurs
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}