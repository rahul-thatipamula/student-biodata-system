package com.student.config;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Database configuration manager.
 * Loads connection properties from db.properties file and provides
 * a reusable method to obtain JDBC connections.
 */
public class DatabaseConfig {

    private static final Properties properties = new Properties();
    private static String url;
    private static String username;
    private static String password;

    static {
        try (InputStream input = DatabaseConfig.class
                .getClassLoader()
                .getResourceAsStream("db.properties")) {

            if (input == null) {
                System.err.println("[WARN] db.properties not found on classpath. Using defaults.");
                url      = "jdbc:postgresql://localhost:5432/student_db";
                username = "postgres";
                password = "postgres";
            } else {
                properties.load(input);
                url      = properties.getProperty("db.url",      "jdbc:postgresql://localhost:5432/student_db");
                username = properties.getProperty("db.username",  "postgres");
                password = properties.getProperty("db.password",  "postgres");
            }

            // Load PostgreSQL JDBC driver
            Class.forName("org.postgresql.Driver");

        } catch (IOException e) {
            System.err.println("Error loading database configuration: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.err.println("PostgreSQL JDBC driver not found. Make sure postgresql-*.jar is in the classpath.");
            System.err.println("Download from: https://jdbc.postgresql.org/download/");
            System.exit(1);
        }
    }

    /**
     * Returns a new database connection.
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }

    /**
     * Silently closes a connection (null-safe).
     */
    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                System.err.println("Error closing connection: " + e.getMessage());
            }
        }
    }
}
