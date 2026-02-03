package com.tina.ui;

import com.tina.logic.Journal_Logic;
import com.tina.logic.Session;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class NavigateUI {

    public static VBox createSideMenu(Stage primaryStage) {
        Button homeBtn = new Button("Home");
        Button journalBtn = new Button("Journal");
        Button budgetBtn = new Button("Budget");
        Button scheduleBtn = new Button("Schedule");

        styleSideMenuButton(homeBtn);
        styleSideMenuButton(journalBtn);
        styleSideMenuButton(budgetBtn);
        styleSideMenuButton(scheduleBtn);

        VBox sideMenu = new VBox(15, homeBtn, journalBtn, budgetBtn, scheduleBtn);
        sideMenu.setPadding(new Insets(40, 20, 20, 20));
        sideMenu.setStyle("-fx-background-color: #EAECEE;");
        sideMenu.setAlignment(Pos.TOP_CENTER);

        // --- Corrected Navigation Logic ---
        homeBtn.setOnAction(e -> {
            // Get the controller instance from the root node's properties
            Object currentController = primaryStage.getScene().getRoot().getProperties().get("controller");
            // Avoid reloading if already on the home screen
            if (!(currentController instanceof HomePageUI)) {
                new HomePageUI().launchHome(primaryStage);
            }
        });

        journalBtn.setOnAction(e -> {
            // Get the controller instance from the root node's properties
            Object currentController = primaryStage.getScene().getRoot().getProperties().get("controller");
            // Avoid reloading if already on the journal screen
            if (!(currentController instanceof JournalUI)) {
                new JournalUI().launchJournal(primaryStage);
            }
        });

        budgetBtn.setOnAction(e -> {
            // Placeholder for future implementation
            System.out.println("Budget screen not yet implemented.");
        });

        scheduleBtn.setOnAction(e -> {
            // Placeholder for future implementation
            System.out.println("Schedule screen not yet implemented.");
        });

        return sideMenu;
    }

    public static HBox createSettingsMenu(Stage primaryStage) {
        MenuItem themeItem = new MenuItem("Themes");
        MenuItem logoutItem = new MenuItem("Logout");
        MenuButton settingsMenu = new MenuButton("⚙️ Settings");
        settingsMenu.getItems().addAll(themeItem, logoutItem);
        settingsMenu.setStyle("-fx-background-color: transparent; -fx-font-size: 14px; -fx-text-fill: #34495E;");

        logoutItem.setOnAction(e -> {
            // Corrected: Clear the singleton instance before ending the session
            Journal_Logic.logout();
            Session.endSession();

            primaryStage.close();
            new SignIn_LogIn_UI().showLoginPage(new Stage());
        });

        HBox topRight = new HBox(settingsMenu);
        topRight.setAlignment(Pos.TOP_RIGHT);
        topRight.setPadding(new Insets(15, 25, 0, 0));
        return topRight;
    }

    private static void styleSideMenuButton(Button button) {
        button.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
        button.setPrefWidth(120);
        button.setPrefHeight(40);
        String baseStyle = "-fx-background-color: #FFFFFF;" +
                "-fx-text-fill: #34495E;" +
                "-fx-background-radius: 8px;" +
                "-fx-border-color: #BDC3C7;" +
                "-fx-border-radius: 8px;";

        String hoverStyle = "-fx-background-color: #ECF0F1;" +
                "-fx-text-fill: #2C3E50;" +
                "-fx-background-radius: 8px;" +
                "-fx-border-color: #3498DB;" +
                "-fx-border-radius: 8px;";

        button.setStyle(baseStyle);
        button.setOnMouseEntered(e -> button.setStyle(hoverStyle));
        button.setOnMouseExited(e -> button.setStyle(baseStyle));
    }
}