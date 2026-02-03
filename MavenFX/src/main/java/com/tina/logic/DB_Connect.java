package MavenFX.src.main.java.com.tina.logic;

import java.sql.Connection;
import java.sql.DriverManager;

public class DB_Connect {
    private static final String url = "jdbc:mysql://localhost:3306/mindandmoney";
    private static final String username = "root";
    private static final String password = "";

    public static boolean connected = false;

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(url, username, password);
            return conn;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
