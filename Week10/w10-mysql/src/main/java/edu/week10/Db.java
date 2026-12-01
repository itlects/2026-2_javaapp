package edu.week10;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class Db {
    private Db() { }

    public static Connection open() throws SQLException {
        try {
            // Explicit loading also works with Tomcat's web-application class loader.
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            throw new SQLException("MySQL Connector/J is missing from WEB-INF/lib", ex);
        }
        return DriverManager.getConnection(required("W10_DB_URL"),
                required("W10_DB_USER"), required("W10_DB_PASSWORD"));
    }

    private static String required(String key) throws SQLException {
        String value = System.getenv(key);
        if (value == null || value.isBlank()) {
            throw new SQLException("Missing environment variable: " + key);
        }
        return value;
    }
}

