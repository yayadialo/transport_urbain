package config;

import java.sql.DriverManager;
import java.sql.SQLException;

public class Connection {
    private static final String URL = "jdbc:mysql://localhost:8889/transport_urbain";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    private Connection() {}

    public static java.sql.Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Pilote MySQL JDBC introuvable : " + e.getMessage());
        }
    }
}

