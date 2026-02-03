package com.Isha.ui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Budget extends Application {

    double totalBudget = 0.0;
    double totalSpending = 0.0;
    public static String Totalbudget;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        stage.setTitle("Budget Tracker");

        Button totalBudgetBtn = new Button("Total Budget (Week/Month)");
        totalBudgetBtn.setPrefWidth(250);

        Button spendingsBtn = new Button("Spendings (Day/Week/Month)");
        spendingsBtn.setPrefWidth(250);

        Label savingsLabel = new Label("Savings: ₹0.00");
        savingsLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        Button describe =new Button("Distribute your spendings");

        totalBudgetBtn.setOnAction(e -> {
            Dialog<Double> budgetDialog = new Dialog<>();
            budgetDialog.setTitle("Set Your Budget");
            budgetDialog.getDialogPane().setPrefSize(300,300);

            TextField budgetInput = new TextField();
            budgetInput.setPromptText("e.g. 5000");
            Totalbudget=budgetInput.getText();
            System.out.println(Totalbudget);

            ComboBox<String> periodComboBox = new ComboBox<>();
            periodComboBox.getItems().addAll("Day", "Week", "Month");
            periodComboBox.setPromptText("Select Period");

            DatePicker startDatePicker = new DatePicker();
            startDatePicker.setPromptText("Start Date");

            DatePicker endDatePicker = new DatePicker();
            endDatePicker.setPromptText("End Date");

            DatePicker singleDatePicker = new DatePicker();
            singleDatePicker.setPromptText("Date");

            VBox dateBox = new VBox(10);

            periodComboBox.setOnAction(event -> {
                String selected = periodComboBox.getValue();
                dateBox.getChildren().clear();
                if ("Day".equals(selected)) {
                    dateBox.getChildren().add(singleDatePicker);
                } else if ("Week".equals(selected) || "Month".equals(selected)) {
                    dateBox.getChildren().addAll(startDatePicker, endDatePicker);
                }
            });

            VBox dialogContent = new VBox(10,
                    new Label("Enter Budget (₹):"), budgetInput,
                    new Label("Select Period:"), periodComboBox,
                    new Label("Date(s):"), dateBox);
            dialogContent.setPadding(new Insets(10));
            budgetDialog.getDialogPane().setContent(dialogContent);

            final ButtonType saveButtonType = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);
            budgetDialog.getDialogPane().getButtonTypes().addAll(saveButtonType, ButtonType.CANCEL);

            budgetDialog.setResultConverter(dialogButton -> {
                if (dialogButton == saveButtonType) {
                    try {
                        return Double.parseDouble(budgetInput.getText());
                    } catch (Exception ex) {
                        return null;
                    }
                }
                return null;
            });

            budgetDialog.showAndWait().ifPresent(budgetAmount -> {
                totalBudget = budgetAmount;
                savingsLabel.setText("Budget Set: ₹" + totalBudget);
                updateSavingsLabel(savingsLabel);

                System.out.println("Budget Period: " + periodComboBox.getValue());
                if ("Day".equals(periodComboBox.getValue())) {
                    System.out.println("🗓 Date: " + singleDatePicker.getValue());
                } else {
                    System.out.println("Start: " + startDatePicker.getValue());
                    System.out.println("End: " + endDatePicker.getValue());
                }
            });
        });



        spendingsBtn.setOnAction(e -> {
            Dialog<Double> spendDialog = new Dialog<>();
            spendDialog.setTitle("Add Spending");
            spendDialog.setResizable(true);
            spendDialog.getDialogPane().setPrefSize(300,300);

            TextField spendInput = new TextField();
            spendInput.setPromptText("e.g. 1200");

            ComboBox<String> periodBox = new ComboBox<>();
            periodBox.getItems().addAll("Day", "Week", "Month");
            periodBox.setPromptText("Choose Period");

            DatePicker spendStartDate = new DatePicker();
            spendStartDate.setPromptText("Start Date");

            DatePicker spendEndDate = new DatePicker();
            spendEndDate.setPromptText("End Date");

            DatePicker spendSingleDate = new DatePicker();
            spendSingleDate.setPromptText("Date");

            VBox spendDateBox = new VBox(10);

            periodBox.setOnAction(event -> {
                String choice = periodBox.getValue();
                spendDateBox.getChildren().clear();
                if ("Day".equals(choice)) {
                    spendDateBox.getChildren().add(spendSingleDate);
                } else {
                    spendDateBox.getChildren().addAll(spendStartDate, spendEndDate);
                }
            });

            VBox content = new VBox(10,
                    new Label("Spending Amount (₹):"), spendInput,
                    new Label("Select Period:"), periodBox,
                    new Label("Date(s):"), spendDateBox);
            content.setPadding(new Insets(10));
            spendDialog.getDialogPane().setContent(content);

            final ButtonType saveBtnType = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);
            spendDialog.getDialogPane().getButtonTypes().addAll(saveBtnType, ButtonType.CANCEL);

            spendDialog.setResultConverter(dialogButton -> {
                if (dialogButton == saveBtnType) {
                    try {
                        return Double.parseDouble(spendInput.getText());
                    } catch (Exception ex) {
                        return null;
                    }
                }
                return null;
            });

            spendDialog.showAndWait().ifPresent(spent -> {
                totalSpending += spent;
                updateSavingsLabel(savingsLabel);

                System.out.println("Spent: ₹" + spent);
                System.out.println("Period: " + periodBox.getValue());
                if ("Day".equals(periodBox.getValue())) {
                    System.out.println("Date: " + spendSingleDate.getValue());
                } else {
                    System.out.println(" Start: " + spendStartDate.getValue());
                    System.out.println(" End: " + spendEndDate.getValue());
                }
            });
        });

        VBox layout = new VBox(20, totalBudgetBtn, spendingsBtn, savingsLabel);
        layout.setPadding(new Insets(30));
        layout.setAlignment(Pos.TOP_CENTER);

        Scene scene = new Scene(layout, 550, 450);
        stage.setScene(scene);
        stage.show();
    }

    void updateSavingsLabel(Label savingsLabel) {
        double savings = totalBudget - totalSpending;
        savingsLabel.setText("Savings: ₹" + String.format("%.2f", savings));
    }
}