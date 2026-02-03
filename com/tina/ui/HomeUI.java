/*
package com.tina.ui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.sql.Connection;
import java.sql.DriverManager;

public class HomeUI extends Application {

    Budget bUI = new Budget();

    @Override
    public void start(Stage primaryStage) {
        // Title
        Label title = new Label("Mind and Money");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        // Welcome Message
        Label welcome = new Label("Hey! Ready to reflect and grow today?");
        welcome.setStyle("-fx-font-size: 16px; -fx-text-fill: #444;");

        // Mood Input (Dropdown + Editable)
        ComboBox<String> moodDropdown = new ComboBox<>();
        moodDropdown.getItems().addAll("Very Good", "Good", "Tired", "Very Dull");
        moodDropdown.setPromptText("What's your mood?");
        moodDropdown.setEditable(true);  // Editable for custom input

        VBox currentMoodBox = new VBox(new Label("Current Mood"), moodDropdown);
        currentMoodBox.setSpacing(5);

        //  Average Mood (ProgressBar for now)
        ProgressBar avgMoodBar = new ProgressBar(0.6); // Static for now
        VBox avgMoodBox = new VBox(new Label("Average Mood %"), avgMoodBar);
        avgMoodBox.setSpacing(5);

        // Combine Mood Panels
        HBox moodSection = new HBox(20, currentMoodBox, avgMoodBox);
        moodSection.setPadding(new Insets(10));

        // Habit Input Field (instead of button)
        TextField habitField = new TextField();
        habitField.setPromptText("Enter your habit...");
        habitField.setMinWidth(50);
        //habitField.setPrefWidth(50); // Start small

        // Make it grow as user types
        habitField.textProperty().addListener((obs, oldText, newText) -> {
            int baseWidth = 50;
            int charWidth = 7; // average char width in pixels
        });

        VBox centerContent = new VBox(15, title, welcome, moodSection, habitField);
        centerContent.setAlignment(Pos.TOP_CENTER);
        centerContent.setPadding(new Insets(20));

        Button journal = new Button("Journal");
        Button budget = new Button("Budget");
        Button scheduler = new Button("Schedule");

        //  Side Menu (Journal, Budget, Schedule)
        VBox sideMenu = new VBox(15, journal, budget, scheduler);
        sideMenu.setPadding(new Insets(20));
        sideMenu.setStyle("-fx-background-color: #f0f0f0;");
        sideMenu.setAlignment(Pos.TOP_LEFT);

//        journal.setOnAction();

        budget.setOnAction(e -> {
            Budget ui = new Budget();
            ui.start(new Stage());
        });
        journal.setOnAction(e -> {
            JournalUI ui = new JournalUI();
            ui.start(new Stage());
        });
        scheduler.setOnAction(e -> {
            ScheduleUI ui = new ScheduleUI();
            ui.start(new Stage());
        });

        //  Settings Menu (Toggle visible on click)
        MenuItem themeItem = new MenuItem("Themes");
        MenuItem logoutItem = new MenuItem("Logout");

        MenuButton settingsMenu = new MenuButton("⚙️", null, themeItem, logoutItem);
        settingsMenu.setStyle("-fx-font-size: 14px;");
        HBox topRight = new HBox(settingsMenu);
        topRight.setAlignment(Pos.TOP_RIGHT);
        topRight.setPadding(new Insets(10, 20, 0, 0));

        // BorderPane Layout
        BorderPane root = new BorderPane();
        root.setCenter(centerContent);
        root.setLeft(sideMenu);
        root.setTop(topRight);

        Scene scene = new Scene(root, 800, 500);
        primaryStage.setTitle("Mind and Money");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {

        final String url = "jdbc:mysql://localhost:3306/mindandmoney";
        final String username = "root";
        final String password = "";

        boolean connected = false;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(url, username, password);
        } catch (Exception e) {
            e.printStackTrace();
        }
        launch(args);
    }
}*/
