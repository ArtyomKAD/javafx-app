package com.artyom.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DatabaseConnection {
    private static String url = "jdbc:postgresql://localhost:5432/toir_db";
    private static String user = "toir_user";
    private static String password  = "SECUREPASSWORD";
    Connection connection;

    private DatabaseConnection() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }
}
