package com.tina.logic;

public class Session {
    private static String currUID = null;
    private static String currUName = null;
    private static String currPassword = null;
    private static String currEmail = null;
    private static String currFirstName = null;
    private static String currLastName = null;

    // Getters
    public static String getCurrUID() {return currUID;}
    public static String getCurrUName() {return currUName;}
    public static String getCurrPassword() {return currPassword;}
    public static String getCurrEmail() {return currEmail;}
    public static String getCurrFirstName() {return currFirstName;}
    public static String getCurrLastName() {return currLastName;}

    // Setters (Only used internally or if profile editing is added later)
    public static void setCurrUID(String currUID) {Session.currUID = currUID;}
    public static void setCurrEmail(String currEmail) {Session.currEmail = currEmail;}
    public static void setCurrFirstName(String currFirstName) {Session.currFirstName = currFirstName;}
    public static void setCurrLastName(String currLastName) {Session.currLastName = currLastName;}

    /**
     * Corrected: Starts a new session with all user details provided at once.
     * This method is called by DB_Ops after a successful login, eliminating
     * the need for this class to make its own database calls.
     */
    public static void startSession(String username, String password, String userID, String firstName, String lastName, String email) {
        currUName = username;
        currPassword = password;
        currUID = userID;
        currFirstName = firstName;
        currLastName = lastName;
        currEmail = email;
    }

    // End Session
    public static void endSession() {
        currUID = null;
        currUName = null;
        currPassword = null;
        currEmail = null;
        currFirstName = null;
        currLastName = null;
    }
}