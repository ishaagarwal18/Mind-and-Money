package com.tina.logic;

import com.tina.ui.SignIn_LogIn_UI;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

public class IntroUI extends Application {

    // Main entry point for the JavaFX application
    @Override
    public void start(Stage primaryStage) {
        // Set the primary stage properties
        primaryStage.setTitle("Mind & Money");
        primaryStage.setResizable(false);

        // Initially show the intro page
        showIntroPage(primaryStage);
    }

    private void showIntroPage(Stage stage) {
        // Use a VBox for simple vertical alignment
        VBox layout = new VBox(40);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(40));
        layout.setStyle("-fx-background-color: #F4F6F8;");

        // Application Title
        Text title = new Text("MIND & MONEY");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        title.setFill(Color.web("#2C3E50"));

        // Welcome Subtitle
        Text subtitle = new Text("Your Personal Finance Companion");
        subtitle.setFont(Font.font("Arial", 18));
        subtitle.setFill(Color.web("#34495E"));

        // A brief description or tagline
        Text description = new Text("Take control of your finances and achieve your monetary goals with ease.");
        description.setFont(Font.font("Arial", 14));
        description.setFill(Color.web("#7F8C8D"));
        description.setWrappingWidth(350);
        description.setTextAlignment(TextAlignment.CENTER);

        // Container for the text elements
        VBox textContainer = new VBox(15, title, subtitle, description);
        textContainer.setAlignment(Pos.CENTER);

        // --- Buttons ---

        SignIn_LogIn_UI signInLogInUI = new SignIn_LogIn_UI();

        // Log In Button
        Button loginButton = new Button("LOG IN");
        styleButton(loginButton, "#3498DB", true);
        // Update the action to call showLoginPage from the SignIn_LogIn_UI instance
        loginButton.setOnAction(e -> signInLogInUI.showLoginPage(stage));

        // Sign Up Button
        Button signUpButton = new Button("SIGN UP");
        styleButton(signUpButton, "#2ECC71", true);
        // Update the action to call showSignUpPage from the SignIn_LogIn_UI instance
        signUpButton.setOnAction(e -> signInLogInUI.showSignUpPage(stage));


        // HBox to hold the buttons horizontally
        HBox buttonBox = new HBox(20, loginButton, signUpButton);
        buttonBox.setAlignment(Pos.CENTER);

        // Add all elements to the main layout
        layout.getChildren().addAll(textContainer, buttonBox);

        // Create and set the scene
        Scene scene = new Scene(layout, 450, 600);
        stage.setScene(scene);
        stage.setTitle("Welcome to Mind & Money");
        stage.show();
    }

    private void styleButton(Button button, String hexColor, boolean isPrimary) {
        button.setPrefSize(150, 50);
        button.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        String textColor = isPrimary ? "white" : "#2C3E50";
        button.setStyle(
                "-fx-background-color: " + hexColor + ";" +
                        "-fx-text-fill: " + textColor + ";" +
                        "-fx-background-radius: 8px;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 2);"
        );

        // Hover effect
        button.setOnMouseEntered(e -> button.setStyle(
                "-fx-background-color: " + Color.web(hexColor).brighter().toString().replace("0x", "#") + ";" +
                        "-fx-text-fill: " + textColor + ";" +
                        "-fx-background-radius: 8px;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 8, 0, 0, 3);"
        ));

        button.setOnMouseExited(e -> button.setStyle(
                "-fx-background-color: " + hexColor + ";" +
                        "-fx-text-fill: " + textColor + ";" +
                        "-fx-background-radius: 8px;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 2);"
        ));
    }

    public static void main(String[] args) {
        launch(args);
    }
}
