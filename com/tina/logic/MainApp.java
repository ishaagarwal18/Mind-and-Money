package com.tina.logic;


public class MainApp {
    public static void main(String[] args) {
        DB_Connect.getConnection();
        com.tina.logic.IntroUI.main(args);
    }
}
