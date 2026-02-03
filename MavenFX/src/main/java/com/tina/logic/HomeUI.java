package MavenFX.src.main.java.com.tina.logic;

import javafx.application.Application;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import javax.swing.*;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HomeUI extends Application {
    private final ObservableList<String> MoodList = FXCollections.observableArrayList("Very Happy", "Happy", "Tired", "Very Dull");

    private final List<String> goodMoods = Arrays.asList("Happy", "Very Happy", "Excited", "Calm");
    private final List<String> badMoods = Arrays.asList("Sad", "Angry", "Tired", "Frustrated");

    private final Map<String, List<String>> userHabits = new HashMap<>();
    private final List<String> defaultHabits = Arrays.asList("Exercise", "Read", "Meditate", "Study");
    
    @Override
    public void start(Stage primaryStage) {

        // Title
        Label title = new Label("Mind and Money");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        // Welcome Message
        Label welcome = new Label("Hey there! Ready to reflect and grow today?");
        welcome.setStyle("-fx-font-size: 16px; -fx-text-fill: #444;");



        // Mood Input (Dropdown + Editable)
        FilteredList<String> filteredList = new FilteredList<>(MoodList, mood -> true);
        ComboBox<String> moodCombobox = new ComboBox<>(MoodList);
        moodCombobox.setPromptText("What's your mood?");
        moodCombobox.setEditable(true);  // Editable for custom input

        moodCombobox.getEditor().textProperty().addListener((obs,oldMood, newMood)->{
            if(newMood==null || newMood.isEmpty()){
                moodCombobox.setItems(MoodList);
                moodCombobox.hide();
            }else {
                FilteredList<String> filteredList1 = new FilteredList<>(MoodList,
                        mood-> mood.toLowerCase().startsWith(newMood.toLowerCase()));
                moodCombobox.setItems(filteredList1);
                moodCombobox.show();
            }
        });



        VBox currentMoodBox = new VBox(new Label("Current Mood"), moodCombobox);
        currentMoodBox.setSpacing(5);

        //  Average Mood (ProgressBar for now)
        ProgressBar avgMoodBar = new ProgressBar(0.6); // Static for now
        VBox avgMoodBox = new VBox(new Label("Average Mood %"), avgMoodBar);
        avgMoodBox.setSpacing(5);

        // Combine Mood Panels
        HBox moodSection = new HBox(40, currentMoodBox, avgMoodBox);
        moodSection.setPadding(new Insets(10));

        // Habit Input Field (instead of button)
        TextField habitField = new TextField();
        habitField.setPromptText("Enter your habit...");
        habitField.setPrefWidth(50);
        //habitField.setPrefWidth(50); // Start small

        // Make it grow as user types
        habitField.textProperty().addListener((obs, oldText, newText) -> {
            int baseWidth = 50;
            int charWidth = 7; // average char width in pixels
            //int newWidth = Math.max(baseWidth, newText.length() * charWidth);
            //habitField.setPrefWidth(newWidth);
        });


        VBox centerContent = new VBox(15, title, welcome, moodSection, habitField);
        centerContent.setAlignment(Pos.TOP_CENTER);
        centerContent.setPadding(new Insets(20));

        //  Side Menu (Journal, Budget, Schedule)
        VBox sideMenu = new VBox(15,
                new Button("Journal"),
                new Button("Budget"),
                new Button("Schedule")
        );
        sideMenu.setPadding(new Insets(20));
        sideMenu.setStyle("-fx-background-color: #f0f0f0;");
        sideMenu.setAlignment(Pos.TOP_LEFT);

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
        launch(args);
    }
}
