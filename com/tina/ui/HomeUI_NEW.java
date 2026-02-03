/*
package com.tina.ui;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.util.*;
import java.util.List;


public class HomeUI_NEW extends Application {
    // Mood tracking lists
    private final List<String> goodMoods = Arrays.asList("Very Happy", "Happy", "Excited", "Calm", "Content");
    private final List<String> neutralMoods = Arrays.asList("Neutral", "Okay", "Fine", "Average");
    private final List<String> badMoods = Arrays.asList("Sad", "Angry", "Tired", "Frustrated", "Very Dull", "Depressed");

    // Habit tracking
    private final ObservableList<String> habitList = FXCollections.observableArrayList();
    private final Map<String, CheckBox> habitCheckBoxes = new HashMap<>();

    // Mood tracking for pie chart
    private final ObservableList<String> moodHistory = FXCollections.observableArrayList();
    private final ObservableList<PieChart.Data> pieChartData = FXCollections.observableArrayList();

    // UI Components
    private VBox habitContainer;
    private PieChart moodChart;
    private TextField currentMoodField;

    @Override
    public void start(Stage primaryStage) {
        // Initialize with some sample data
        initializeSampleData();

        // Title - matching LoginUI style
        Text title = new Text("MIND & MONEY");
        title.setStyle("-fx-font-size: 26px; -fx-font-weight: 600;");
        title.setFont(Font.font("Arial", 24));

        // Welcome Message - matching LoginUI subtitle style
        Text welcome = new Text("Hey there! Ready to reflect and grow today?");
        welcome.setStyle("-fx-font-size: 18px; -fx-text-fill: #444;");

        // Title section with proper alignment
        VBox titleBox = new VBox(title, welcome);
        titleBox.setSpacing(10);
        titleBox.setAlignment(Pos.CENTER);

        // Current Mood Input - TextField instead of ComboBox
        Label moodLabel = new Label("Current Mood");
        moodLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #444;");

        currentMoodField = new TextField();
        currentMoodField.setPromptText("How are you feeling today?");
        currentMoodField.setPrefWidth(200);

        Button recordMoodButton = new Button("RECORD MOOD");
        recordMoodButton.setPrefSize(120, 20);
        recordMoodButton.setOnAction(e -> recordCurrentMood());

        VBox currentMoodBox = new VBox(moodLabel, currentMoodField, recordMoodButton);
        currentMoodBox.setSpacing(5);
        currentMoodBox.setAlignment(Pos.TOP_LEFT);

        // Dynamic Mood Pie Chart
        moodChart = new PieChart(pieChartData);
        moodChart.setTitle("Mood Distribution");
        moodChart.setPrefSize(250, 200);
        moodChart.setLegendVisible(true);
//        updateMoodChart();

        Label chartLabel = new Label("Mood Analytics");
        chartLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #444;");

        VBox avgMoodBox = new VBox(chartLabel, moodChart);
        avgMoodBox.setSpacing(5);
        avgMoodBox.setAlignment(Pos.TOP_LEFT);

        // Combine Mood Panels
        HBox moodSection = new HBox(40, currentMoodBox, avgMoodBox);
        moodSection.setPadding(new Insets(10));
        moodSection.setAlignment(Pos.CENTER);

        // Habit Tracking Section
        VBox habitSection = createHabitSection();

        // Center content with proper spacing and alignment
        VBox centerContent = new VBox(20, titleBox, moodSection, habitSection);
        centerContent.setAlignment(Pos.TOP_CENTER);
        centerContent.setPadding(new Insets(30));

        // Side Menu - enhanced styling to match LoginUI aesthetics
        Button journalBtn = new Button("Journal");
        Button budgetBtn = new Button("Budget");
        Button scheduleBtn = new Button("Schedule");

        budgetBtn.setOnAction(e -> {
            Budget ui = new Budget();
            ui.start(new Stage());
        });
        journalBtn.setOnAction(e -> {
            JournalUI ui = new JournalUI();
            ui.start(new Stage());
        });
        scheduleBtn.setOnAction(e -> {
            ScheduleUI ui = new ScheduleUI();
            ui.start(new Stage());
        });
        // Style side menu buttons
        String buttonStyle = "-fx-font-size: 14px; -fx-text-fill: #444; -fx-background-color: #ffffff; " +
                "-fx-border-color: #cccccc; -fx-border-radius: 3px; -fx-background-radius: 3px; " +
                "-fx-padding: 10px 15px;";

        journalBtn.setStyle(buttonStyle);
        budgetBtn.setStyle(buttonStyle);
        scheduleBtn.setStyle(buttonStyle);

        journalBtn.setPrefWidth(120);
        budgetBtn.setPrefWidth(120);
        scheduleBtn.setPrefWidth(120);

        VBox sideMenu = new VBox(15, journalBtn, budgetBtn, scheduleBtn);
        sideMenu.setPadding(new Insets(30, 20, 20, 20));
        sideMenu.setStyle("-fx-background-color: #f8f8f8; -fx-border-color: #e0e0e0; -fx-border-width: 0 1 0 0;");
        sideMenu.setAlignment(Pos.TOP_LEFT);

        // Settings Menu - enhanced styling
        MenuItem themeItem = new MenuItem("Themes");
        MenuItem logoutItem = new MenuItem("Logout");

        MenuButton settingsMenu = new MenuButton("⚙️", null, themeItem, logoutItem);
        settingsMenu.setStyle("-fx-font-size: 16px; -fx-background-color: transparent; -fx-text-fill: #444;");

        HBox topRight = new HBox(settingsMenu);
        topRight.setAlignment(Pos.TOP_RIGHT);
        topRight.setPadding(new Insets(15, 25, 0, 0));

        // BorderPane Layout
        BorderPane root = new BorderPane();
        root.setCenter(centerContent);
        root.setLeft(sideMenu);
        root.setTop(topRight);
        root.setStyle("-fx-background-color: #ffffff;");

        Scene scene = new Scene(root, 900, 600);
        primaryStage.setTitle("Mind and Money - Home");
        primaryStage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();
    }


    private void initializeSampleData() {
        // Add some sample habits
        habitList.addAll(Arrays.asList("Exercise", "Read", "Meditate", "Study"));

        // Add some sample mood history
        moodHistory.addAll(Arrays.asList("Happy", "Neutral", "Happy", "Sad", "Very Happy", "Tired", "Happy"));
    }

    private VBox createHabitSection() {
        // Habit Input Section
        Label habitLabel = new Label("Habit Tracker");
        habitLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #444; -fx-font-weight: bold;");

        TextField newHabitField = new TextField();
        newHabitField.setPromptText("Enter new habit...");
        newHabitField.setPrefWidth(200);

        Button addHabitButton = new Button("ADD HABIT");
        addHabitButton.setPrefSize(100, 20);
        addHabitButton.setOnAction(e -> addNewHabit(newHabitField));

        HBox habitInputBox = new HBox(10, newHabitField, addHabitButton);
        habitInputBox.setAlignment(Pos.CENTER_LEFT);

        // Habit CheckBox Container
        habitContainer = new VBox(5);
        habitContainer.setStyle("-fx-background-color: #f9f9f9; -fx-border-color: #e0e0e0; " +
                "-fx-border-radius: 5px; -fx-background-radius: 5px; -fx-padding: 10px;");
        habitContainer.setPrefWidth(300);
        habitContainer.setMinHeight(150);

        // Initialize existing habits
        for (String habit : habitList) {
            addHabitCheckBox(habit);
        }

        ScrollPane habitScrollPane = new ScrollPane(habitContainer);
        habitScrollPane.setFitToWidth(true);
        habitScrollPane.setPrefHeight(150);
        habitScrollPane.setStyle("-fx-background-color: transparent;");

        VBox habitSection = new VBox(10, habitLabel, habitInputBox, habitScrollPane);
        habitSection.setAlignment(Pos.TOP_LEFT);

        return habitSection;
    }

    private void addNewHabit(TextField habitField) {
        String newHabit = habitField.getText().trim();
        if (!newHabit.isEmpty() && !habitList.contains(newHabit)) {
            habitList.add(newHabit);
            addHabitCheckBox(newHabit);
            habitField.clear();
        }
    }

    private void addHabitCheckBox(String habit) {
        CheckBox checkBox = new CheckBox(habit);
        checkBox.setStyle("-fx-font-size: 14px; -fx-text-fill: #444;");

        Button deleteButton = new Button("×");
        deleteButton.setStyle("-fx-font-size: 10px; -fx-background-color: #ff6b6b; -fx-text-fill: white; " +
                "-fx-border-radius: 5px; -fx-background-radius: 5px; -fx-padding: 2px 6px;");
        deleteButton.setOnAction(e -> removeHabit(habit, checkBox));

        HBox habitRow = new HBox(10, checkBox, deleteButton);
        habitRow.setAlignment(Pos.CENTER_LEFT);

        habitCheckBoxes.put(habit, checkBox);
        habitContainer.getChildren().add(habitRow);
    }

    private void removeHabit(String habit, CheckBox checkBox) {
        habitList.remove(habit);
        habitCheckBoxes.remove(habit);

        // Remove the HBox containing the checkbox and delete button
        habitContainer.getChildren().removeIf(node -> {
            if (node instanceof HBox) {
                HBox hbox = (HBox) node;
                return hbox.getChildren().contains(checkBox);
            }
            return false;
        });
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
        // Clear existing data
        pieChartData.clear();

        if (moodHistory.isEmpty()) {
            pieChartData.add(new PieChart.Data("No data", 1));
            return;
        }

        // Count mood categories
        Map<String, Integer> moodCounts = new HashMap<>();

        for (String mood : moodHistory) {
            String category = categorizeMood(mood);
            moodCounts.put(category, moodCounts.getOrDefault(category, 0) + 1);
        }

        // Convert to pie chart data
        for (Map.Entry<String, Integer> entry : moodCounts.entrySet()) {
            pieChartData.add(new PieChart.Data(entry.getKey(), entry.getValue()));
        }

        // Update chart
        moodChart.setData(pieChartData);
    }

    private String categorizeMood(String mood) {
        String lowerMood = mood.toLowerCase();

        // Check if it's a good mood
        for (String goodMood : goodMoods) {
            if (lowerMood.contains(goodMood.toLowerCase())) {
                return "Positive";
            }
        }

        // Check if it's a bad mood
        for (String badMood : badMoods) {
            if (lowerMood.contains(badMood.toLowerCase())) {
                return "Negative";
            }
        }

        // Check if it's neutral
        for (String neutralMood : neutralMoods) {
            if (lowerMood.contains(neutralMood.toLowerCase())) {
                return "Neutral";
            }
        }

        // Default to neutral if no match
        return "Neutral";
    }
}*//*



package com.tina.ui;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.util.*;
import java.util.List;

public class HomeUI_NEW extends Application {
    // Mood tracking lists
    private final List<String> goodMoods = Arrays.asList("Very Happy", "Happy", "Excited", "Calm", "Content");
    private final List<String> neutralMoods = Arrays.asList("Neutral", "Okay", "Fine", "Average");
    private final List<String> badMoods = Arrays.asList("Sad", "Angry", "Tired", "Frustrated", "Very Dull", "Depressed");

    // Habit tracking
    private final ObservableList<String> habitList = FXCollections.observableArrayList();
    private final Map<String, CheckBox> habitCheckBoxes = new HashMap<>();

    // Mood tracking (mood + date)
    private final List<MoodEntry> moodHistory = new ArrayList<>();
    private final ObservableList<PieChart.Data> pieChartData = FXCollections.observableArrayList();

    // UI Components
    private VBox habitContainer;
    private PieChart moodChart;
    private TextField currentMoodField;
    private ComboBox<String> filterComboBox;

    @Override
    public void start(Stage primaryStage) {
        // Initialize with some sample data
        initializeSampleData();

        // Title - matching LoginUI style
        Text title = new Text("MIND & MONEY");
        title.setStyle("-fx-font-size: 26px; -fx-font-weight: 600;");
        title.setFont(Font.font("Arial", 24));

        Text welcome = new Text("Hey there! Ready to reflect and grow today?");
        welcome.setStyle("-fx-font-size: 18px; -fx-text-fill: #444;");

        VBox titleBox = new VBox(title, welcome);
        titleBox.setSpacing(10);
        titleBox.setAlignment(Pos.CENTER);

        // Habit Tracking Section (comes first now)
        VBox habitSection = createHabitSection();

        // Mood Section
        VBox moodSection = createMoodSection();

        // Center content
        VBox centerContent = new VBox(20, titleBox,moodSection, habitSection );
        centerContent.setAlignment(Pos.TOP_CENTER);
        centerContent.setPadding(new Insets(30));

        // Side Menu
        Button journalBtn = new Button("Journal");
        Button budgetBtn = new Button("Budget");
        Button scheduleBtn = new Button("Schedule");

        budgetBtn.setOnAction(e -> {
            Budget ui = new Budget();
            ui.start(new Stage());
        });
        journalBtn.setOnAction(e -> {
            JournalUI ui = new JournalUI();
            ui.start(new Stage());
        });
        scheduleBtn.setOnAction(e -> {
            ScheduleUI ui = new ScheduleUI();
            ui.start(new Stage());
        });

        String buttonStyle = "-fx-font-size: 14px; -fx-text-fill: #444; -fx-background-color: #ffffff; " +
                "-fx-border-color: #cccccc; -fx-border-radius: 3px; -fx-background-radius: 3px; " +
                "-fx-padding: 10px 15px;";

        journalBtn.setStyle(buttonStyle);
        budgetBtn.setStyle(buttonStyle);
        scheduleBtn.setStyle(buttonStyle);

        journalBtn.setPrefWidth(120);
        budgetBtn.setPrefWidth(120);
        scheduleBtn.setPrefWidth(120);

        VBox sideMenu = new VBox(15, journalBtn, budgetBtn, scheduleBtn);
        sideMenu.setPadding(new Insets(30, 20, 20, 20));
        sideMenu.setStyle("-fx-background-color: #f8f8f8; -fx-border-color: #e0e0e0; -fx-border-width: 0 1 0 0;");
        sideMenu.setAlignment(Pos.TOP_LEFT);

        MenuItem themeItem = new MenuItem("Themes");
        MenuItem logoutItem = new MenuItem("Logout");

        MenuButton settingsMenu = new MenuButton("⚙️", null, themeItem, logoutItem);
        settingsMenu.setStyle("-fx-font-size: 16px; -fx-background-color: transparent; -fx-text-fill: #444;");

        HBox topRight = new HBox(settingsMenu);
        topRight.setAlignment(Pos.TOP_RIGHT);
        topRight.setPadding(new Insets(15, 25, 0, 0));

        BorderPane root = new BorderPane();
        root.setCenter(centerContent);
        root.setLeft(sideMenu);
        root.setTop(topRight);
        root.setStyle("-fx-background-color: #ffffff;");

        Scene scene = new Scene(root, 900, 600);
        primaryStage.setTitle("Mind and Money - Home");
        primaryStage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void initializeSampleData() {
        // Add sample habits
        habitList.addAll(Arrays.asList("Exercise", "Read", "Meditate", "Study"));

        // Add sample mood history with dates
        moodHistory.add(new MoodEntry("Happy", LocalDate.now()));
        moodHistory.add(new MoodEntry("Neutral", LocalDate.now().minusDays(1)));
        moodHistory.add(new MoodEntry("Sad", LocalDate.now().minusDays(2)));
        moodHistory.add(new MoodEntry("Very Happy", LocalDate.now().minusWeeks(1)));
        moodHistory.add(new MoodEntry("Tired", LocalDate.now().minusWeeks(2)));
    }

    private VBox createHabitSection() {
        Label habitLabel = new Label("Habit Tracker");
        habitLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #444; -fx-font-weight: bold;");

        TextField newHabitField = new TextField();
        newHabitField.setPromptText("Enter new habit...");
        newHabitField.setPrefWidth(200);

        Button addHabitButton = new Button("ADD HABIT");
        addHabitButton.setPrefSize(100, 20);
        addHabitButton.setOnAction(e -> addNewHabit(newHabitField));

        HBox habitInputBox = new HBox(10, newHabitField, addHabitButton);
        habitInputBox.setAlignment(Pos.CENTER_LEFT);

        habitContainer = new VBox(5);
        habitContainer.setStyle("-fx-background-color: #f9f9f9; -fx-border-color: #e0e0e0; " +
                "-fx-border-radius: 5px; -fx-background-radius: 5px; -fx-padding: 10px;");
        habitContainer.setPrefWidth(300);
        habitContainer.setMinHeight(150);

        for (String habit : habitList) {
            addHabitCheckBox(habit);
        }

        ScrollPane habitScrollPane = new ScrollPane(habitContainer);
        habitScrollPane.setFitToWidth(true);
        habitScrollPane.setPrefHeight(150);
        habitScrollPane.setStyle("-fx-background-color: transparent;");

        return new VBox(10, habitLabel, habitInputBox, habitScrollPane);
    }

    private VBox createMoodSection() {
        Label moodLabel = new Label("Current Mood");
        moodLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #444;");

        currentMoodField = new TextField();
        currentMoodField.setPromptText("How are you feeling today?");
        currentMoodField.setPrefWidth(200);

        Button recordMoodButton = new Button("RECORD MOOD");
        recordMoodButton.setPrefSize(120, 20);
        recordMoodButton.setOnAction(e -> recordCurrentMood());

        VBox currentMoodBox = new VBox(5, moodLabel, currentMoodField, recordMoodButton);
        currentMoodBox.setAlignment(Pos.TOP_LEFT);

        // Filter ComboBox
        filterComboBox = new ComboBox<>();
        filterComboBox.getItems().addAll("Daily", "Weekly", "Monthly");
        filterComboBox.setValue("Daily");
        filterComboBox.setOnAction(e -> updateMoodChart());

        moodChart = new PieChart(pieChartData);
        moodChart.setTitle("Mood Distribution");
        moodChart.setPrefSize(250, 200);
        moodChart.setLegendVisible(true);

        VBox avgMoodBox = new VBox(5, new Label("Mood Analytics"), filterComboBox, moodChart);
        avgMoodBox.setAlignment(Pos.TOP_LEFT);

        HBox moodRow = new HBox(40, currentMoodBox, avgMoodBox);
        moodRow.setPadding(new Insets(10));
        moodRow.setAlignment(Pos.CENTER);

        updateMoodChart();

        return new VBox(moodRow);
    }

    private void addNewHabit(TextField habitField) {
        String newHabit = habitField.getText().trim();
        if (!newHabit.isEmpty() && !habitList.contains(newHabit)) {
            habitList.add(newHabit);
            addHabitCheckBox(newHabit);
            habitField.clear();
        }
    }

    private void addHabitCheckBox(String habit) {
        CheckBox checkBox = new CheckBox(habit);
        checkBox.setStyle("-fx-font-size: 14px; -fx-text-fill: #444;");

        Button deleteButton = new Button("×");
        deleteButton.setStyle("-fx-font-size: 10px; -fx-background-color: #ff6b6b; -fx-text-fill: white; " +
                "-fx-border-radius: 5px; -fx-background-radius: 5px; -fx-padding: 2px 6px;");
        deleteButton.setOnAction(e -> removeHabit(habit, checkBox));

        HBox habitRow = new HBox(10, checkBox, deleteButton);
        habitRow.setAlignment(Pos.CENTER_LEFT);

        habitCheckBoxes.put(habit, checkBox);
        habitContainer.getChildren().add(habitRow);
    }

    private void removeHabit(String habit, CheckBox checkBox) {
        habitList.remove(habit);
        habitCheckBoxes.remove(habit);
        habitContainer.getChildren().removeIf(node -> node instanceof HBox && ((HBox) node).getChildren().contains(checkBox));
    }

    private void recordCurrentMood() {
        String mood = currentMoodField.getText().trim();
        if (!mood.isEmpty()) {
            moodHistory.add(new MoodEntry(mood, LocalDate.now()));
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

        LocalDate now = LocalDate.now();
        String filter = filterComboBox != null ? filterComboBox.getValue() : "Daily";

        Map<String, Integer> moodCounts = new HashMap<>();

        for (MoodEntry entry : moodHistory) {
            boolean include = switch (filter) {
                case "Daily" -> entry.date.isEqual(now);
                case "Weekly" -> !entry.date.isBefore(now.minusDays(7));
                case "Monthly" -> !entry.date.isBefore(now.minusDays(30));
                default -> true;
            };

            if (include) {
                String category = categorizeMood(entry.mood);
                moodCounts.put(category, moodCounts.getOrDefault(category, 0) + 1);
            }
        }

        if (moodCounts.isEmpty()) {
            pieChartData.add(new PieChart.Data("No data", 1));
        } else {
            for (Map.Entry<String, Integer> entry : moodCounts.entrySet()) {
                pieChartData.add(new PieChart.Data(entry.getKey(), entry.getValue()));
            }
        }

        moodChart.setData(pieChartData);
    }

    private String categorizeMood(String mood) {
        String lowerMood = mood.toLowerCase();
        for (String goodMood : goodMoods) if (lowerMood.contains(goodMood.toLowerCase())) return "Positive";
        for (String badMood : badMoods) if (lowerMood.contains(badMood.toLowerCase())) return "Negative";
        for (String neutralMood : neutralMoods) if (lowerMood.contains(neutralMood.toLowerCase())) return "Neutral";
        return "Neutral";
    }

    // Helper class for mood entry with date
    private static class MoodEntry {
        String mood;
        LocalDate date;

        MoodEntry(String mood, LocalDate date) {
            this.mood = mood;
            this.date = date;
        }
    }
}
*/
