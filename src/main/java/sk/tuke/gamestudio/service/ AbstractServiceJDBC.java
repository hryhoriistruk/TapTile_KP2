package org.taptile.core.services;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public abstract class AbstractServiceJDBC {
    public static final String URL = "jdbc:postgresql://localhost/gamestudiodb";
    public static final String USER = "postgres";
    public static final String PASSWORD = "12102021egorDem";

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
