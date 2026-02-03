package MavenFX.src.main.java.com.tina.logic;

import java.sql.*;

public class Session {
    private static String currUID = null;
    private static String currUName = null;
    private static String currPassword = null;

    public static void startSession(String UName, String Password) {
        currUName = UName;
        currPassword = Password;
    }

    public static String getCurrUID() {
        return currUID;
    }

    public static String getCurrUName() {
        return currUName;
    }

    public static String getCurrPassword() {
        return currPassword;
    }

    public static void fetchUID(String Uname, String Password) {
        String findQuery = "SELECT userID FROM user WHERE username = ? AND password = ?";
        try(Connection conn = DB_Connect.getConnection();
            PreparedStatement stmt = conn.prepareStatement(findQuery);){
            stmt.setString(1, Uname);
            stmt.setString(2, Password);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                // User found, get the userID
                currUID = rs.getString("userID");
            } else {
                // User not found or credentials invalid
                throw new RuntimeException("User not found or credentials invalid");
            }

        } catch (SQLException e) {
            System.err.println("Error fetching user ID: " + e.getMessage());
            currUID = null; // Set to invalid value on error
            throw new RuntimeException(e);
        }
    }

    public static void endSession() {
        currUID = null;
        currUName = null;
        currPassword = null;
    }
}
