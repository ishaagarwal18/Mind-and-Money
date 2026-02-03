/*package com.tina.ui;

import com.tina.logic.Session;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.util.*;

public class HomePageUI {
    private final List<String> goodMoods = Arrays.asList("Very Happy", "Happy", "Excited", "Calm", "Content");
    private final List<String> neutralMoods = Arrays.asList("Neutral", "Okay", "Fine", "Average");
    private final List<String> badMoods = Arrays.asList("Sad", "Angry", "Tired", "Frustrated", "Very Dull", "Depressed");

    private final ObservableList<String> habitList = FXCollections.observableArrayList();
    private final Map<String, HBox> habitRows = new HashMap<>();

    private final ObservableList<String> moodHistory = FXCollections.observableArrayList();
    private final ObservableList<PieChart.Data> pieChartData = FXCollections.observableArrayList();

    private VBox habitContainer;
    private PieChart moodChart;
    private TextField currentMoodField;

    public void launchHome(Stage primaryStage) {
        initializeSampleData();

        Text title = new Text("MIND & MONEY");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 32));
        title.setFill(Color.web("#2C3E50"));

        Text welcome = new Text("Hey there, " + Session.getCurrFirstName() + "! Ready to reflect and grow today?");
        welcome.setFont(Font.font("Arial", 18));
        welcome.setFill(Color.web("#34495E"));

        VBox titleBox = new VBox(5, title, welcome);
        titleBox.setAlignment(Pos.CENTER);

        VBox currentMoodBox = createCurrentMoodBox();
        VBox avgMoodBox = createAvgMoodBox();
        HBox moodSection = new HBox(50, currentMoodBox, avgMoodBox);
        moodSection.setAlignment(Pos.CENTER);

        VBox habitSection = createHabitSection();

        VBox centerContent = new VBox(40, titleBox, moodSection, habitSection);
        centerContent.setAlignment(Pos.TOP_CENTER);
        centerContent.setPadding(new Insets(40));

        BorderPane root = new BorderPane();
        root.setCenter(centerContent);

        // Corrected: Using the new, shared NavigationUI component
        root.setLeft(NavigateUI.createSideMenu(primaryStage));
        root.setTop(NavigateUI.createSettingsMenu(primaryStage));
        root.setStyle("-fx-background-color: #F4F6F8;");

        ScrollPane scrollPane = new ScrollPane(root);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);

        // Add a reference to this UI controller to the root pane's properties
        scrollPane.getProperties().put("controller", this);

        Scene scene = new Scene(scrollPane, 1100, 750);
        primaryStage.setTitle("Mind and Money - Home");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void initializeSampleData() {
        habitList.addAll("Exercise", "Read", "Meditate", "Study");
        moodHistory.addAll("Happy", "Neutral", "Happy", "Sad", "Very Happy", "Tired", "Happy");
    }

    private VBox createCurrentMoodBox() {
        Label moodLabel = new Label("Current Mood");
        moodLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        moodLabel.setTextFill(Color.web("#34495E"));

        currentMoodField = new TextField();
        currentMoodField.setPromptText("How are you feeling today?");
        styleTextField(currentMoodField);
        currentMoodField.setPrefWidth(280);

        Button recordMoodButton = new Button("RECORD MOOD");
        styleButton(recordMoodButton, "#3498DB");
        recordMoodButton.setPrefWidth(280);
        recordMoodButton.setOnAction(e -> recordCurrentMood());

        VBox currentMoodBox = new VBox(10, moodLabel, currentMoodField, recordMoodButton);
        currentMoodBox.setAlignment(Pos.TOP_LEFT);
        return currentMoodBox;
    }

    private VBox createAvgMoodBox() {
        Label chartLabel = new Label("Mood Analytics");
        chartLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        chartLabel.setTextFill(Color.web("#34495E"));

        moodChart = new PieChart(pieChartData);
        moodChart.setTitle("Mood Distribution");
        moodChart.setPrefSize(300, 300);
        moodChart.setLegendVisible(true);
        updateMoodChart();

        VBox avgMoodBox = new VBox(10, chartLabel, moodChart);
        avgMoodBox.setAlignment(Pos.TOP_LEFT);
        return avgMoodBox;
    }

    private VBox createHabitSection() {
        Label habitLabel = new Label("Habit Tracker");
        habitLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        habitLabel.setTextFill(Color.web("#34495E"));

        TextField newHabitField = new TextField();
        newHabitField.setPromptText("Enter a new habit...");
        styleTextField(newHabitField);

        Button addHabitButton = new Button("ADD HABIT");
        styleButton(addHabitButton, "#2ECC71");
        addHabitButton.setPrefWidth(140);
        addHabitButton.setOnAction(e -> addNewHabit(newHabitField));

        HBox habitInputBox = new HBox(15, newHabitField, addHabitButton);
        HBox.setHgrow(newHabitField, Priority.ALWAYS);
        habitInputBox.setAlignment(Pos.CENTER_LEFT);

        habitContainer = new VBox(8);
        habitContainer.setPadding(new Insets(10));

        for (String habit : habitList) {
            addHabitRow(habit);
        }

        ScrollPane habitScrollPane = new ScrollPane(habitContainer);
        habitScrollPane.setFitToWidth(true);
        habitScrollPane.setPrefHeight(180);
        habitScrollPane.setStyle("-fx-background-color: #FFFFFF; -fx-border-color: #DDE3E8; -fx-border-radius: 8px; -fx-background-radius: 8px;");

        VBox habitSection = new VBox(10, habitLabel, habitInputBox, habitScrollPane);
        habitSection.setAlignment(Pos.TOP_LEFT);
        habitSection.setMaxWidth(630);
        return habitSection;
    }

    private void addNewHabit(TextField habitField) {
        String newHabit = habitField.getText().trim();
        if (!newHabit.isEmpty() && !habitList.contains(newHabit)) {
            habitList.add(newHabit);
            addHabitRow(newHabit);
            habitField.clear();
        }
    }

    private void addHabitRow(String habit) {
        CheckBox checkBox = new CheckBox(habit);
        checkBox.setFont(Font.font("Arial", 14));
        checkBox.setTextFill(Color.web("#2C3E50"));

        Button deleteButton = new Button("×");
        deleteButton.setStyle("-fx-font-size: 12px; -fx-background-color: #E74C3C; -fx-text-fill: white; -fx-background-radius: 20px; -fx-padding: 2px 8px;");
        deleteButton.setOnAction(e -> removeHabit(habit));

        HBox habitRow = new HBox(10, checkBox, deleteButton);
        habitRow.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(checkBox, Priority.ALWAYS);

        habitRows.put(habit, habitRow);
        habitContainer.getChildren().add(habitRow);
    }

    private void removeHabit(String habit) {
        HBox habitRow = habitRows.get(habit);
        if (habitRow != null) {
            habitList.remove(habit);
            habitContainer.getChildren().remove(habitRow);
            habitRows.remove(habit);
        }
    }

    private void recordCurrentMood() {
        String mood = currentMoodField.getText().trim();
        if (!mood.isEmpty()) {
            moodHistory.add(mood);
            updateMoodChart();
            currentMoodField.clear();
        }
    }

    private void updateMoodChart() {
        pieChartData.clear();
        if (moodHistory.isEmpty()) {
            pieChartData.add(new PieChart.Data("No data", 1));
            return;
        }
        Map<String, Integer> moodCounts = new HashMap<>();
        for (String mood : moodHistory) {
            String category = categorizeMood(mood);
            moodCounts.put(category, moodCounts.getOrDefault(category, 0) + 1);
        }
        for (Map.Entry<String, Integer> entry : moodCounts.entrySet()) {
            pieChartData.add(new PieChart.Data(entry.getKey(), entry.getValue()));
        }
    }

    private String categorizeMood(String mood) {
        String lowerMood = mood.trim().toLowerCase();
        if (goodMoods.stream().anyMatch(m -> lowerMood.equalsIgnoreCase(m.toLowerCase()))) return "Positive";
        if (badMoods.stream().anyMatch(m -> lowerMood.equalsIgnoreCase(m.toLowerCase()))) return "Negative";
        if (neutralMoods.stream().anyMatch(m -> lowerMood.equalsIgnoreCase(m.toLowerCase()))) return "Neutral";

        if (goodMoods.stream().anyMatch(m -> lowerMood.contains(m.toLowerCase()))) return "Positive";
        if (badMoods.stream().anyMatch(m -> lowerMood.contains(m.toLowerCase()))) return "Negative";

        return "Neutral";
    }

    private void styleButton(Button button, String hexColor) {
        button.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        button.setPrefHeight(45);
        String baseStyle = "-fx-background-color: " + hexColor + ";" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 8px;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 2);";

        String hoverStyle = "-fx-background-color: " + Color.web(hexColor).brighter().toString().replace("0x", "#") + ";" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 8px;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 8, 0, 0, 3);";

        button.setStyle(baseStyle);
        button.setOnMouseEntered(e -> button.setStyle(hoverStyle));
        button.setOnMouseExited(e -> button.setStyle(baseStyle));
    }

    private void styleTextField(TextInputControl field) {
        field.setFont(Font.font("Arial", 14));
        field.setPrefHeight(45);
        field.setStyle(
                "-fx-background-color: #FFFFFF, #FFFFFF;" +
                        "-fx-background-insets: 0, 1;" +
                        "-fx-background-radius: 8px;" +
                        "-fx-border-color: #DDE3E8;" +
                        "-fx-border-width: 1.5px;" +
                        "-fx-border-radius: 8px;" +
                        "-fx-padding: 10px;" +
                        "-fx-prompt-text-fill: #AABBC3;"
        );
    }
}*/

package com.tina.ui;

import com.tina.logic.Session;
import com.tina.logic.MoodHabitLogic;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.util.*;

import static com.tina.ui.NavigateUI.createSideMenu;


public class HomePageUI {
    // Mood tracking lists
    private final List<String> goodMoods = Arrays.asList("Very Happy", "Happy", "Excited", "Calm", "Content");
    private final List<String> neutralMoods = Arrays.asList("Neutral", "Okay", "Fine", "Average");
    private final List<String> badMoods = Arrays.asList("Sad", "Angry", "Tired", "Frustrated", "Very Dull", "Depressed");

    // Habit tracking
    private final ObservableList<String> habitList = FXCollections.observableArrayList();
    private final Map<String, HBox> habitRows = new HashMap<>();

    // Mood tracking for pie chart
    private final ObservableList<String> moodHistory = FXCollections.observableArrayList();
    private final ObservableList<PieChart.Data> pieChartData = FXCollections.observableArrayList();

    // UI Components
    private VBox habitContainer;
    private PieChart moodChart;
    private TextField currentMoodField;

    // --- DB Logic ---
    private MoodHabitLogic logic = new MoodHabitLogic();
    private String userId = Session.getCurrUID(); // replace with actual session user

    public void launchHome(Stage primaryStage) {
        // Initialize with some sample data
        initializeSampleData();

        // --- Title Section ---
        Text title = new Text("MIND & MONEY");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 32));
        title.setFill(Color.web("#2C3E50"));

        Text welcome = new Text("Hey there, " + Session.getCurrFirstName() + "! Ready to reflect and grow today?");
        welcome.setFont(Font.font("Arial", 18));
        welcome.setFill(Color.web("#34495E"));

        VBox titleBox = new VBox(5, title, welcome);
        titleBox.setAlignment(Pos.CENTER);

        // --- Mood Section ---
        VBox currentMoodBox = createCurrentMoodBox();
        VBox avgMoodBox = createAvgMoodBox();

        HBox moodSection = new HBox(50, currentMoodBox, avgMoodBox);
        moodSection.setAlignment(Pos.CENTER);

        // --- Habit Tracking Section ---
        VBox habitSection = createHabitSection();

        // --- Center Layout ---
        VBox centerContent = new VBox(40, titleBox, moodSection, habitSection);
        centerContent.setAlignment(Pos.TOP_CENTER);
        centerContent.setPadding(new Insets(40));

        // --- Side Menu ---
        VBox sideMenu = createSideMenu(primaryStage);

        // --- Settings Menu ---
        HBox topRight = createSettingsMenu();

        // --- Root Layout ---
        BorderPane root = new BorderPane();
        root.setCenter(centerContent);
        root.setLeft(sideMenu);
        root.setTop(topRight);
        root.setStyle("-fx-background-color: #F4F6F8;");

        Scene scene = new Scene(root, 1100, 750);
        primaryStage.setTitle("Mind and Money - Home");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void initializeSampleData() {
        habitList.addAll("Exercise", "Read", "Meditate", "Study");
        moodHistory.addAll("Happy", "Neutral", "Happy", "Sad", "Very Happy", "Tired", "Happy");
    }

    private VBox createCurrentMoodBox() {
        Label moodLabel = new Label("Current Mood");
        moodLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        moodLabel.setTextFill(Color.web("#34495E"));

        currentMoodField = new TextField();
        currentMoodField.setPromptText("How are you feeling today?");
        styleTextField(currentMoodField);
        currentMoodField.setPrefWidth(280);

        Button recordMoodButton = new Button("RECORD MOOD");
        styleButton(recordMoodButton, "#3498DB");
        recordMoodButton.setPrefWidth(280);
        recordMoodButton.setOnAction(e -> recordCurrentMood());

        VBox currentMoodBox = new VBox(10, moodLabel, currentMoodField, recordMoodButton);
        currentMoodBox.setAlignment(Pos.TOP_LEFT);
        return currentMoodBox;
    }

    private VBox createAvgMoodBox() {
        Label chartLabel = new Label("Mood Analytics");
        chartLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        chartLabel.setTextFill(Color.web("#34495E"));

        moodChart = new PieChart(pieChartData);
        moodChart.setTitle("Mood Distribution");
        moodChart.setPrefSize(300, 300);
        moodChart.setLegendVisible(true);
        updateMoodChart(); // Load initial data

        VBox avgMoodBox = new VBox(10, chartLabel, moodChart);
        avgMoodBox.setAlignment(Pos.TOP_LEFT);
        return avgMoodBox;
    }

    private VBox createHabitSection() {
        Label habitLabel = new Label("Habit Tracker");
        habitLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        habitLabel.setTextFill(Color.web("#34495E"));

        TextField newHabitField = new TextField();
        newHabitField.setPromptText("Enter a new habit...");
        styleTextField(newHabitField);

        Button addHabitButton = new Button("ADD HABIT");
        styleButton(addHabitButton, "#2ECC71");
        addHabitButton.setPrefWidth(140);
        addHabitButton.setOnAction(e -> addNewHabit(newHabitField));

        HBox habitInputBox = new HBox(15, newHabitField, addHabitButton);
        HBox.setHgrow(newHabitField, Priority.ALWAYS);
        habitInputBox.setAlignment(Pos.CENTER_LEFT);

        habitContainer = new VBox(8);
        habitContainer.setPadding(new Insets(10));

        for (String habit : habitList) {
            addHabitRow(habit);
        }

        ScrollPane habitScrollPane = new ScrollPane(habitContainer);
        habitScrollPane.setFitToWidth(true);
        habitScrollPane.setPrefHeight(180);
        habitScrollPane.setStyle("-fx-background-color: #FFFFFF; -fx-border-color: #DDE3E8; -fx-border-radius: 8px; -fx-background-radius: 8px;");

        VBox habitSection = new VBox(10, habitLabel, habitInputBox, habitScrollPane);
        habitSection.setAlignment(Pos.TOP_LEFT);
        habitSection.setMaxWidth(630);
        return habitSection;
    }

    /*private VBox createSideMenu() {
        Button journalBtn = new Button("Journal");
        Button budgetBtn = new Button("Budget");
        Button scheduleBtn = new Button("Schedule");

        styleSideMenuButton(journalBtn);
        styleSideMenuButton(budgetBtn);
        styleSideMenuButton(scheduleBtn);

        VBox sideMenu = new VBox(15, journalBtn, budgetBtn, scheduleBtn);
        sideMenu.setPadding(new Insets(40, 20, 20, 20));
        sideMenu.setStyle("-fx-background-color: #EAECEE;");
        sideMenu.setAlignment(Pos.TOP_CENTER);
        return sideMenu;

    }*/

    private HBox createSettingsMenu() {
        MenuItem themeItem = new MenuItem("Themes");
        MenuItem logoutItem = new MenuItem("Logout");
        MenuButton settingsMenu = new MenuButton("⚙️ Settings");
        settingsMenu.getItems().addAll(themeItem, logoutItem);
        settingsMenu.setStyle("-fx-background-color: transparent; -fx-font-size: 14px; -fx-text-fill: #34495E;");

        HBox topRight = new HBox(settingsMenu);
        topRight.setAlignment(Pos.TOP_RIGHT);
        topRight.setPadding(new Insets(15, 25, 0, 0));
        return topRight;
    }

    private void addNewHabit(TextField habitField) {
        String newHabit = habitField.getText().trim();
        if (!newHabit.isEmpty() && !habitList.contains(newHabit)) {
            try {
                // Insert into DB
                logic.addHabit(userId, newHabit);

                // Update UI
                habitList.add(newHabit);
                addHabitRow(newHabit);
                habitField.clear();
            } catch (Exception ex) {
                ex.printStackTrace();
                showAlert("Error", "Could not save habit to DB!");
            }
        }
    }

    private void addHabitRow(String habit) {
        CheckBox checkBox = new CheckBox(habit);
        checkBox.setFont(Font.font("Arial", 14));
        checkBox.setTextFill(Color.web("#2C3E50"));

        Button deleteButton = new Button("×");
        deleteButton.setStyle("-fx-font-size: 12px; -fx-background-color: #E74C3C; -fx-text-fill: white; -fx-background-radius: 20px; -fx-padding: 2px 8px;");
        deleteButton.setOnAction(e -> removeHabit(habit));

        HBox habitRow = new HBox(10, checkBox, deleteButton);
        habitRow.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(checkBox, Priority.ALWAYS);

        habitRows.put(habit, habitRow);
        habitContainer.getChildren().add(habitRow);
    }

    private void removeHabit(String habit) {
        HBox habitRow = habitRows.get(habit);
        if (habitRow != null) {
            try {
                // Remove from DB
                logic.deleteHabit(userId, habit);

                // Update UI
                habitList.remove(habit);
                habitContainer.getChildren().remove(habitRow);
                habitRows.remove(habit);
            } catch (Exception ex) {
                ex.printStackTrace();
                showAlert("Error", "Could not delete habit from DB!");
            }
        }
    }

    private void recordCurrentMood() {
        String mood = currentMoodField.getText().trim();
        if (!mood.isEmpty()) {
            try {
                // Insert into DB
                logic.insertMood(mood);

                // Update UI
                moodHistory.add(mood);
                updateMoodChart();
                currentMoodField.clear();
            } catch (Exception ex) {
                ex.printStackTrace();
                showAlert("Error", "Could not save mood to DB!");
            }
        }
    }

    private void updateMoodChart() {
        pieChartData.clear();
        if (moodHistory.isEmpty()) {
            pieChartData.add(new PieChart.Data("No data", 1));
            return;
        }
        Map<String, Integer> moodCounts = new HashMap<>();
        for (String mood : moodHistory) {
            String category = categorizeMood(mood);
            moodCounts.put(category, moodCounts.getOrDefault(category, 0) + 1);
        }
        for (Map.Entry<String, Integer> entry : moodCounts.entrySet()) {
            pieChartData.add(new PieChart.Data(entry.getKey(), entry.getValue()));
        }
    }

    private String categorizeMood(String mood) {
        String lowerMood = mood.toLowerCase();
        if (goodMoods.stream().anyMatch(m -> lowerMood.contains(m.toLowerCase()))) return "Positive";
        if (badMoods.stream().anyMatch(m -> lowerMood.contains(m.toLowerCase()))) return "Negative";
        return "Neutral";
    }

    // --- HELPER METHODS ---
    private void styleButton(Button button, String hexColor) {
        button.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        button.setPrefHeight(45);
        String baseStyle = "-fx-background-color: " + hexColor + ";" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 8px;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 2);";

        String hoverStyle = "-fx-background-color: " + Color.web(hexColor).brighter().toString().replace("0x", "#") + ";" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 8px;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 8, 0, 0, 3);";

        button.setStyle(baseStyle);
        button.setOnMouseEntered(e -> button.setStyle(hoverStyle));
        button.setOnMouseExited(e -> button.setStyle(baseStyle));
    }

    private void styleSideMenuButton(Button button) {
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

    private void styleTextField(TextInputControl field) {
        field.setFont(Font.font("Arial", 14));
        field.setPrefHeight(45);
        field.setStyle(
                "-fx-background-color: #FFFFFF, #FFFFFF;" +
                        "-fx-background-insets: 0, 1;" +
                        "-fx-background-radius: 8px;" +
                        "-fx-border-color: #DDE3E8;" +
                        "-fx-border-width: 1.5px;" +
                        "-fx-border-radius: 8px;" +
                        "-fx-padding: 10px;" +
                        "-fx-prompt-text-fill: #AABBC3;"
        );
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
