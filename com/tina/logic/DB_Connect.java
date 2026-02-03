package com.tina.logic;

import java.sql.Connection;
import java.sql.DriverManager;

public class DB_Connect {
    private static final String url = "jdbc:mysql://localhost:3306/mindandmoney";
    private static final String username = "root";
    private static final String password = "";

    public static Connection conn = null;

    public static Connection getConnection() {
        try {
            if (conn == null || conn.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                conn = DriverManager.getConnection(url, username, password);
                System.out.println("Successfully connected to the database");
            }
        } catch (Exception e) {
            e.printStackTrace();
            conn = null;
        }
        return conn;
    }

    public static void closeConnection() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
                System.out.println("Connection closed");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

