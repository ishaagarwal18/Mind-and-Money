package com.tina.ui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class LoginUI extends Application {

    @Override
    public void start(Stage primaryStage) {
        showLoginPage(primaryStage);
    }

    private void showLoginPage(Stage stage) {
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setVgap(15);
        grid.setPadding(new Insets(30));

//  Title
        Text title = new Text("MIND & MONEY");
        title.setStyle("-fx-font-size: 26px; -fx-font-weight: 600;");
        Text subtitle = new Text("Log In");
        subtitle.setStyle("-fx-font-size: 18px; -fx-text-fill: #444;");
        title.setFont(Font.font("Arial", 24));
        VBox titleBox = new VBox(title, subtitle);
        titleBox.setSpacing(10);
        titleBox.setAlignment(Pos.CENTER);
        grid.add(titleBox, 0, 0);

//  Username
        Label usernameLabel = new Label("Username");
        usernameLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #444;");
        TextField usernameField = new TextField();
        usernameField.setPromptText("");
        VBox usernameBox = new VBox(usernameLabel, usernameField);
        usernameBox.setSpacing(5);
        usernameBox.setAlignment(Pos.TOP_LEFT);
        grid.add(usernameBox, 0, 1);

//  Password
        Label passwordLabel = new Label("Password");
        passwordLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #444;");

        // Real password input fields
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("");

        TextField visiblePasswordField = new TextField();
        visiblePasswordField.setManaged(false);
        visiblePasswordField.setVisible(false);
        visiblePasswordField.setPromptText("");

        // Bind text between both fields
        visiblePasswordField.textProperty().bindBidirectional(passwordField.textProperty());

        // Toggle button (eye icon or text)
        Button toggleButton = new Button("👁");
        toggleButton.setFocusTraversable(false);
        toggleButton.setMouseTransparent(false);
        toggleButton.setStyle("-fx-font-size: 12px; -fx-background-color: transparent; -fx-border-color: transparent;");

        // Toggle behavior
        toggleButton.setOnAction(e -> {
            boolean isVisible = visiblePasswordField.isVisible();
            boolean passwordFieldHadFocus = passwordField.isFocused();
            boolean visiblePasswordFieldHadFocus = visiblePasswordField.isFocused();

            visiblePasswordField.setVisible(!isVisible);
            visiblePasswordField.setManaged(!isVisible);

            passwordField.setVisible(isVisible);
            passwordField.setManaged(isVisible);

            // Maintain focus on the appropriate field
            if (passwordFieldHadFocus || visiblePasswordFieldHadFocus) {
                if (!isVisible) {
                    visiblePasswordField.requestFocus();
                } else {
                    passwordField.requestFocus();
                }
            }
        });

        // Layout: Stack fields + toggle in an HBox
        StackPane passwordStack = new StackPane(passwordField, visiblePasswordField);

        visiblePasswordField.setMaxWidth(Double.MAX_VALUE);
        passwordField.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(passwordStack, Priority.ALWAYS);

        HBox passwordInputBox = new HBox(passwordStack, toggleButton);
        passwordInputBox.setSpacing(5);
        passwordInputBox.setAlignment(Pos.CENTER_LEFT);

        VBox passwordBox = new VBox(passwordLabel, passwordInputBox);
        passwordBox.setSpacing(5);
        passwordBox.setAlignment(Pos.TOP_LEFT);
        grid.add(passwordBox, 0, 2);

//  Button
        Button loginButton = new Button("LOG IN");
        loginButton.setPrefSize(100,20);
        grid.add(loginButton, 0, 3);
        GridPane.setHalignment(loginButton, javafx.geometry.HPos.CENTER);
//  Button Action
        loginButton.setOnAction(e -> {
            String username = usernameField.getText();
            String password = passwordField.getText();

            // Check if connection is successful
//            if (DB_Connect.connected) {
//                new home_ui().launchHome(new Stage());
//            }
        });

//  Sign Up Link
        Label signUpLabel = new Label("Don't have an account?");
        signUpLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #444;");
        Hyperlink signInLink = new Hyperlink("Sign-In");
        signInLink.setStyle("-fx-font-size: 16px");
        HBox signInBox = new HBox(signUpLabel, signInLink);
        signInBox.setSpacing(3);
        signInBox.setAlignment(Pos.CENTER);
        grid.add(signInBox, 0, 4);
        GridPane.setHalignment(signInBox, javafx.geometry.HPos.CENTER);

        signInLink.setOnAction(e -> showSignUpPage(stage));

        Scene scene = new Scene(grid, 450, 600);
        stage.setTitle("Log In");
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }

    private void showSignUpPage(Stage stage) {
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setVgap(15);
        grid.setPadding(new Insets(30));

// Title
        Text title = new Text("MIND & MONEY");
        title.setStyle("-fx-font-size: 26px; -fx-font-weight: 600;");
        Label subtitle = new Label("Sign Up");
        subtitle.setStyle("-fx-font-size: 18px; -fx-text-fill: #444;");
        VBox titleBox = new VBox(title, subtitle);
        titleBox.setSpacing(10);
        titleBox.setAlignment(Pos.CENTER);
        title.setFont(Font.font("Arial", 24));
        grid.add(titleBox, 0, 0);

// First Name
        Label firstNameLabel = new Label("First Name");
        firstNameLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #444;");
        TextField firstNameField = new TextField();
        firstNameField.setPromptText("First Name");
        VBox firstNameBox = new VBox(firstNameLabel, firstNameField);
        firstNameBox.setSpacing(5);
        firstNameBox.setAlignment(Pos.TOP_LEFT);


// Last Name
        Label lastNameLabel = new Label("Last Name");
        lastNameLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #444;");
        TextField lastNameField = new TextField();
        lastNameField.setPromptText("Last Name");
        VBox lastNameBox = new VBox(lastNameLabel, lastNameField);
        lastNameBox.setSpacing(5);
        lastNameBox.setAlignment(Pos.TOP_LEFT);

        HBox nameBox = new HBox(firstNameBox, lastNameBox);
        nameBox.setSpacing(10);
        grid.add(nameBox, 0, 1);

// Username
        Label usernameLabel = new Label("Username");
        usernameLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #444;");
        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");
        VBox usernameBox = new VBox(usernameLabel, usernameField);
        usernameBox.setSpacing(5);
        usernameBox.setAlignment(Pos.TOP_LEFT);
        grid.add(usernameBox, 0, 3);

// E-mail
        Label emailLabel = new Label("E-mail");
        emailLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #444;");
        TextField emailField = new TextField();
        emailField.setPromptText("E-mail");
        VBox emailBox = new VBox(emailLabel, emailField);
        emailBox.setSpacing(5);
        emailBox.setAlignment(Pos.TOP_LEFT);
        grid.add(emailBox, 0, 4);

// Password
        // Label
        Label passwordLabel = new Label("Password");
        passwordLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #444;");

        // Real password input fields
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");

        TextField visiblePasswordField = new TextField();
        visiblePasswordField.setManaged(false);
        visiblePasswordField.setVisible(false);
        visiblePasswordField.setPromptText("Password");

        // Bind text between both fields
        visiblePasswordField.textProperty().bindBidirectional(passwordField.textProperty());

        // Toggle button (eye icon or text)
        Button toggleButton = new Button("👁");
        toggleButton.setFocusTraversable(false);
        toggleButton.setStyle("-fx-font-size: 12px; -fx-background-color: transparent;");

        // Toggle behavior
        toggleButton.setOnAction(e -> {
            boolean isVisible = visiblePasswordField.isVisible();
            boolean passwordFieldHadFocus = passwordField.isFocused();
            boolean visiblePasswordFieldHadFocus = visiblePasswordField.isFocused();

            visiblePasswordField.setVisible(!isVisible);
            visiblePasswordField.setManaged(!isVisible);

            passwordField.setVisible(isVisible);
            passwordField.setManaged(isVisible);

            // Maintain focus on the appropriate field
            if (passwordFieldHadFocus || visiblePasswordFieldHadFocus) {
                if (!isVisible) {
                    visiblePasswordField.requestFocus();
                } else {
                    passwordField.requestFocus();
                }
            }
        });

        // Layout: Stack fields + toggle in an HBox
        StackPane passwordStack = new StackPane(passwordField, visiblePasswordField);

        visiblePasswordField.setMaxWidth(Double.MAX_VALUE);
        passwordField.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(passwordStack, Priority.ALWAYS);

        HBox passwordInputBox = new HBox(passwordStack, toggleButton);
        passwordInputBox.setSpacing(5);
        passwordInputBox.setAlignment(Pos.CENTER_LEFT);

        VBox passwordBox = new VBox(passwordLabel, passwordInputBox);
        passwordBox.setSpacing(5);
        passwordBox.setAlignment(Pos.TOP_LEFT);

        grid.add(passwordBox, 0, 5);


// Confirm Password
        Label confirmPasswordLabel = new Label("Confirm Password");
        confirmPasswordLabel.setStyle("-fx-font-size: 16px ; -fx-text-fill: #444;");

        PasswordField confirmPasswordField = new PasswordField();
        confirmPasswordField.setPromptText("Confirm Password");

        TextField visibleConfirmPasswordField = new TextField();
        visibleConfirmPasswordField.setManaged(false);
        visibleConfirmPasswordField.setVisible(false);
        visibleConfirmPasswordField.setPromptText("Confirm Password");

        // Bind text between both fields
        visibleConfirmPasswordField.textProperty().bindBidirectional(confirmPasswordField.textProperty());

        // Toggle button (eye icon or text)
        Button toggleConfirmButton = new Button("👁");
        toggleConfirmButton.setFocusTraversable(false);
        toggleConfirmButton.setMouseTransparent(false);
        toggleConfirmButton.setStyle("-fx-font-size: 12px; -fx-background-color: transparent; -fx-border-color: transparent;");

        // Toggle behavior
        toggleConfirmButton.setOnAction(e -> {
            boolean isVisible = visibleConfirmPasswordField.isVisible();
            boolean confirmPasswordFieldHadFocus = confirmPasswordField.isFocused();
            boolean visibleConfirmPasswordFieldHadFocus = visibleConfirmPasswordField.isFocused();

            visibleConfirmPasswordField.setVisible(!isVisible);
            visibleConfirmPasswordField.setManaged(!isVisible);

            confirmPasswordField.setVisible(isVisible);
            confirmPasswordField.setManaged(isVisible);

            // Maintain focus on the appropriate field
            if (confirmPasswordFieldHadFocus || visibleConfirmPasswordFieldHadFocus) {
                if (!isVisible) {
                    visibleConfirmPasswordField.requestFocus();
                } else {
                    confirmPasswordField.requestFocus();
                }
            }
        });

        // Layout: Stack fields + toggle in an HBox
        StackPane confirmPasswordStack = new StackPane(confirmPasswordField, visibleConfirmPasswordField);

        confirmPasswordField.setMaxWidth(Double.MAX_VALUE);
        visibleConfirmPasswordField.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(confirmPasswordStack, Priority.ALWAYS);

        HBox confirmPasswordInputBox = new HBox(confirmPasswordStack, toggleConfirmButton);
        HBox.setHgrow(confirmPasswordInputBox, Priority.ALWAYS);
        confirmPasswordInputBox.setSpacing(5);
        confirmPasswordInputBox.setAlignment(Pos.CENTER_LEFT);
        VBox confirmPasswordBox = new VBox(confirmPasswordLabel, confirmPasswordInputBox);
        confirmPasswordBox.setSpacing(5);
        confirmPasswordBox.setAlignment(Pos.TOP_LEFT);
        grid.add(confirmPasswordBox, 0, 6);

// Sign Up Button
        Button signUpButton = new Button("SIGN UP");
        signUpButton.setPrefWidth(150);
        grid.add(signUpButton, 0, 7);
        GridPane.setHalignment(signUpButton, javafx.geometry.HPos.CENTER);

// Back to Log in Link
        Label backToLoginLabel = new Label("Already have an account?");
        backToLoginLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #444;");
        Hyperlink backToLogin = new Hyperlink("Log In");
        backToLogin.setStyle("-fx-font-size: 16px");
        HBox backToLoginBox = new HBox(backToLoginLabel, backToLogin);
        backToLoginBox.setSpacing(5);
        backToLoginBox.setAlignment(Pos.CENTER);
        grid.add(backToLoginBox, 0, 8);
        GridPane.setHalignment(backToLogin, javafx.geometry.HPos.CENTER);

        backToLogin.setOnAction(e -> showLoginPage(stage));

// Scene setup
        Scene scene = new Scene(grid, 450, 600);
        stage.setTitle("Sign Up");
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();

    }

    public static void main(String[] args) {
        launch(args);
    }
}