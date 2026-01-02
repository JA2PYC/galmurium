package repository;

import util.ConfigUtil;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    private static final String URL = ConfigUtil.get("db.url");
    private static final String USER = ConfigUtil.get("db.user");
    private static final String PASSWORD = ConfigUtil.get("db.password");

    public static Connection connect() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to connect to SQLite", e);
        }
    }
}