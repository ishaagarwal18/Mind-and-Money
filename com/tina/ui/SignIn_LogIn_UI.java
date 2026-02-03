package com.tina.ui;

import com.tina.Exception.*;
import com.tina.logic.DB_Ops;
import com.tina.logic.Session;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;


public class SignIn_LogIn_UI {
    DB_Ops ops = new DB_Ops();

    // Define styles once to be used by both login and sign-up pages
    final String errorBoxStyle = "-fx-background-color: rgba(255, 205, 210, 0.7); -fx-border-color: #D32F2F; -fx-border-width: 1.5px; -fx-background-radius: 12px; -fx-border-radius: 12px;";
    final String successBoxStyle = "-fx-background-color: rgba(200, 230, 201, 0.7); -fx-border-color: #388E3C; -fx-border-width: 1.5px; -fx-background-radius: 12px; -fx-border-radius: 12px;";

    public void showLoginPage(Stage stage) {
        //VBox
        VBox layout = new VBox(20);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(40));
        layout.setStyle("-fx-background-color: #F4F6F8;");

        // Title
        Text title = new Text("MIND & MONEY");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 32));
        title.setFill(Color.web("#2C3E50"));

        Text subtitle = new Text("Welcome Back!");
        subtitle.setFont(Font.font("Arial", 18));
        subtitle.setFill(Color.web("#34495E"));

        VBox titleBox = new VBox(5, title, subtitle);
        titleBox.setAlignment(Pos.CENTER);

        // Form Fields
        VBox fieldsBox = new VBox(15);
        fieldsBox.setMaxWidth(350);

        // Username Field
        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");
        styleTextField(usernameField);

        // Password Field with Visibility Toggle
        HBox passwordBox = createPasswordFieldWithToggle("passwordField");

        fieldsBox.getChildren().addAll(usernameField, passwordBox);

        // Login Button
        Button loginButton = new Button("LOG IN");
        styleButton(loginButton, "#3498DB");
        loginButton.setPrefWidth(350);

        // Label for showing login feedback
        Label feedbackLabel = new Label();
        feedbackLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        feedbackLabel.setWrapText(true);

        // Create a styled container for the feedback label
        StackPane feedbackBox = new StackPane(feedbackLabel);
        feedbackBox.setPadding(new Insets(10));
        feedbackBox.setMaxWidth(350);
        feedbackBox.setVisible(false); // Hide it initially
        feedbackBox.setManaged(false);

        //Sign Up Link
        Hyperlink signUpLink = new Hyperlink("Don't have an account? Sign Up");
        styleHyperlink(signUpLink);
        signUpLink.setOnAction(e -> showSignUpPage(stage));

        // Add all components to the main layout
        layout.getChildren().addAll(titleBox, fieldsBox, loginButton, feedbackBox, signUpLink);
        VBox.setMargin(titleBox, new Insets(0, 0, 20, 0));

        Scene scene = new Scene(layout, 450, 600);

        loginButton.setOnAction(e -> {
            String username = usernameField.getText();
            PasswordField aPasswordField = (PasswordField) scene.lookup("#passwordField");
            String password = aPasswordField.getText();

            feedbackBox.setVisible(true);
            feedbackBox.setManaged(true);

            try {
                // Corrected: Use the new, efficient single-call login method
                ops.loginAndFetchDetails(username, password);

                feedbackLabel.setText("✔ Login Successful!");
                feedbackLabel.setTextFill(Color.web("#388E3C"));
                feedbackBox.setStyle(successBoxStyle);

                stage.close();
                Stage homeStage = new Stage();
                new HomePageUI().launchHome(homeStage);

            } catch (UserNotFoundException ex) {
                feedbackLabel.setText("❗ " + ex.getMessage());
                feedbackLabel.setTextFill(Color.web("#D32F2F"));
                feedbackBox.setStyle(errorBoxStyle);
            } catch (DataAccessException ex) {
                feedbackLabel.setText("❗ An internal error occurred. Please try again.");
                feedbackLabel.setTextFill(Color.web("#D32F2F"));
                feedbackBox.setStyle(errorBoxStyle);
                ex.printStackTrace();
            }
        });

        stage.setScene(scene);
        stage.setTitle("Log In - Mind & Money");
        stage.show();
    }

    public void showSignUpPage(Stage stage) {
        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(40, 40, 20, 40));
        layout.setStyle("-fx-background-color: #F4F6F8;");

        // Title
        Text title = new Text("Create Your Account");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        title.setFill(Color.web("#2C3E50"));
        VBox.setMargin(title, new Insets(0, 0, 10, 0));

        // Form Fields
        VBox fieldsBox = new VBox(15);
        fieldsBox.setMaxWidth(350);

        TextField firstNameField = new TextField();
        firstNameField.setPromptText("First Name");
        styleTextField(firstNameField);

        TextField lastNameField = new TextField();
        lastNameField.setPromptText("Last Name");
        styleTextField(lastNameField);

        HBox nameBox = new HBox(15, firstNameField, lastNameField);
        HBox.setHgrow(firstNameField, Priority.ALWAYS);
        HBox.setHgrow(lastNameField, Priority.ALWAYS);

        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");
        usernameField.setId("signupUsername");
        styleTextField(usernameField);

        TextField emailField = new TextField();
        emailField.setPromptText("E-mail");
        emailField.setId("signupEmail");
        styleTextField(emailField);

        HBox passwordBox = createPasswordFieldWithToggle("signupPasswordField");
        HBox confirmPasswordBox = createPasswordFieldWithToggle("signupConfirmPasswordField");

        fieldsBox.getChildren().addAll(nameBox, usernameField, emailField, passwordBox, confirmPasswordBox);

        // Sign Up Button
        Button signUpButton = new Button("SIGN UP");
        styleButton(signUpButton, "#2ECC71");
        signUpButton.setPrefWidth(350);

        // Feedbackbox for showing sign up feedback
        Label feedbackLabel = new Label();
        feedbackLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        feedbackLabel.setWrapText(true);

        StackPane feedbackBox = new StackPane(feedbackLabel);
        feedbackBox.setPadding(new Insets(10));
        feedbackBox.setMaxWidth(350);
        feedbackBox.setVisible(false);
        feedbackBox.setManaged(false);

        // Back to Login Link
        Hyperlink backToLoginLink = new Hyperlink("Already have an account? Log In");
        styleHyperlink(backToLoginLink);
        backToLoginLink.setOnAction(e -> showLoginPage(stage));

        layout.getChildren().addAll(title, fieldsBox, signUpButton, feedbackBox, backToLoginLink);

        Scene scene = new Scene(layout, 450, 700); // Increased height for feedback box

        signUpButton.setOnAction(e -> {
            String fName = firstNameField.getText();
            String lName = lastNameField.getText();
            String signupUser = usernameField.getText();
            String signupEmail = emailField.getText();
            String signupPass = ((PasswordField) scene.lookup("#signupPasswordField")).getText();
            String signupConfirmPass = ((PasswordField) scene.lookup("#signupConfirmPasswordField")).getText();

            feedbackBox.setVisible(true);
            feedbackBox.setManaged(true);


            try {
                ops.checkValidity(fName, lName, signupUser, signupPass, signupConfirmPass, signupEmail);
                ops.registerUser(fName, lName, signupUser, signupPass, signupEmail);

                // After successful registration, log the user in automatically
                ops.loginAndFetchDetails(signupUser, signupPass);

                feedbackLabel.setText("✔ Registration Successful! Redirecting to home...");
                feedbackLabel.setTextFill(Color.web("#388E3C"));
                feedbackBox.setStyle(successBoxStyle);

                stage.close();
                Stage homeStage = new Stage();
                new HomePageUI().launchHome(homeStage);

            } catch (EmptyFieldException | InvalidEmailFormatException | PasswordMismatchException | WeakPasswordException | UsernameAlreadyExistsException | UserNotFoundException ex) {
                feedbackLabel.setText("❗ " + ex.getMessage());
                feedbackLabel.setTextFill(Color.web("#D32F2F"));
                feedbackBox.setStyle(errorBoxStyle);

            } catch (DataAccessException ex) {
                feedbackLabel.setText("❗ An internal error occurred. Please try again.");
                feedbackLabel.setTextFill(Color.web("#D32F2F"));
                feedbackBox.setStyle(errorBoxStyle);
                ex.printStackTrace();
            }
        });

        stage.setTitle("Sign Up - Mind & Money");
        stage.setScene(scene);
        stage.show();
    }

    // HELPER METHODS FOR STYLING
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
                "-fx-background-color: #FFFFFF, #F4F6F8;" +
                        "-fx-background-insets: 0, 1;" +
                        "-fx-background-radius: 8px;" +
                        "-fx-border-color: #DDE3E8;" +
                        "-fx-border-width: 1.5px;" +
                        "-fx-border-radius: 8px;" +
                        "-fx-padding: 10px;" +
                        "-fx-prompt-text-fill: #AABBC3;"
        );
    }

    private void styleHyperlink(Hyperlink link) {
        link.setFont(Font.font("Arial", 14));
        link.setTextFill(Color.web("#3498DB"));
        link.setBorder(Border.EMPTY);
    }

    private HBox createPasswordFieldWithToggle(String passwordFieldId) {
        StackPane passwordStack = new StackPane();

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.setId(passwordFieldId);
        styleTextField(passwordField);

        TextField visiblePasswordField = new TextField();
        visiblePasswordField.setPromptText("Password");
        styleTextField(visiblePasswordField);
        visiblePasswordField.setManaged(false);
        visiblePasswordField.setVisible(false);

        // Binding the text fields
        visiblePasswordField.textProperty().bindBidirectional(passwordField.textProperty());
        passwordStack.getChildren().addAll(passwordField, visiblePasswordField);

        // Toggle button (e.g., an eye icon)
        Button toggleButton = new Button("👁");
        toggleButton.setStyle("-fx-background-color: transparent; -fx-text-fill: #7F8C8D; -fx-font-size: 16;");
        toggleButton.setOnAction(e -> {
            boolean isVisible = visiblePasswordField.isVisible();
            visiblePasswordField.setManaged(!isVisible);
            visiblePasswordField.setVisible(!isVisible);
            passwordField.setManaged(isVisible);
            passwordField.setVisible(isVisible);

            // Transfer focus when toggling
            if (isVisible) {
                passwordField.requestFocus();
                passwordField.positionCaret(passwordField.getText().length());
            } else {
                visiblePasswordField.requestFocus();
                visiblePasswordField.positionCaret(visiblePasswordField.getText().length());
            }
        });

        HBox passwordBox = new HBox(-40, passwordStack, toggleButton);
        passwordBox.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(passwordStack, Priority.ALWAYS);
        passwordBox.setPadding(new Insets(0, 10, 0, 0));

        return passwordBox;
    }
}