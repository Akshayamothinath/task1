package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    public static Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/task2";
        String uname = "root";
        String password = "0530";
        return DriverManager.getConnection(url, uname, password);
    }
}