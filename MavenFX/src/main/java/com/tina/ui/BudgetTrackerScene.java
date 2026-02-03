package com.tina.ui;/*
package com.tina.ui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class BudgetTrackerScene extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Budget Tracker");

        // 🧮 Total Budget Button
        Button totalBudgetBtn = new Button("Total Budget (Week/Month)");
        totalBudgetBtn.setPrefWidth(250);

        // 💸 Spending Button
        Button spendingsBtn = new Button("Spendings (Day/Week/Month)");
        spendingsBtn.setPrefWidth(250);

        // 💰 Savings (Auto Calculated)
        Label savingsLabel = new Label("Savings: ₹0.00");
        savingsLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        // ➕ Add Previous Spending
        Label addSpendingLabel = new Label("Add Previous Spending:");
        TextField amountField = new TextField();
        amountField.setPromptText("Amount (₹)");

        DatePicker datePicker = new DatePicker();
        datePicker.setPromptText("Date");

        Button addSpendingBtn = new Button("Add Spending");

        // Just for now: when clicked, calculate and show savings
        addSpendingBtn.setOnAction(e -> {
            try {
                double budget = 5000.0; // dummy weekly budget
                double spend = Double.parseDouble(amountField.getText());
                double savings = budget - spend;
                savingsLabel.setText("Savings: ₹" + String.format("%.2f", savings));
            } catch (Exception ex) {
                savingsLabel.setText("Please enter a valid amount.");
            }
        });

        // Spending Input Box
        HBox spendingInputBox = new HBox(10, amountField, datePicker, addSpendingBtn);
        spendingInputBox.setAlignment(Pos.CENTER);

        // VBox Layout for All
        VBox layout = new VBox(20,
                totalBudgetBtn,
                spendingsBtn,
                savingsLabel,
                addSpendingLabel,
                spendingInputBox
        );
        layout.setPadding(new Insets(30));
        layout.setAlignment(Pos.TOP_CENTER);

        Scene scene = new Scene(layout, 500, 400);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
*/
/*

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class BudgetTrackerScene extends Application {

    private double totalBudget = 0.0;  // global variable to store user-entered budget

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Budget Tracker");

        // 🧮 Total Budget Button
        Button totalBudgetBtn = new Button("Total Budget (Week/Month)");
        totalBudgetBtn.setPrefWidth(250);

        // 💸 Spending Button
        Button spendingsBtn = new Button("Spendings (Day/Week/Month)");
        spendingsBtn.setPrefWidth(250);

        // 💰 Savings (Auto Calculated)
        Label savingsLabel = new Label("Savings: ₹0.00");
        savingsLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        // ➕ Add Previous Spending
        Label addSpendingLabel = new Label("Add Previous Spending:");
        TextField amountField = new TextField();
        amountField.setPromptText("Amount (₹)");

        DatePicker datePicker = new DatePicker();
        datePicker.setPromptText("Date");

        Button addSpendingBtn = new Button("Add Spending");

        // 🔘 Action for Total Budget Button
        totalBudgetBtn.setOnAction(e -> {
            Dialog<Double> budgetDialog = new Dialog<>();
            budgetDialog.setTitle("Set Your Budget");

            // Set the dialog content
            Label budgetLabel = new Label("Enter Amount (₹):");
            TextField budgetInput = new TextField();
            budgetInput.setPromptText("e.g. 5000");

            Label typeLabel = new Label("Select Period:");
            ComboBox<String> periodComboBox = new ComboBox<>();
            periodComboBox.getItems().addAll("Week", "Month");
            periodComboBox.setPromptText("Select...");

            VBox dialogContent = new VBox(10, budgetLabel, budgetInput, typeLabel, periodComboBox);
            dialogContent.setPadding(new Insets(10));
            budgetDialog.getDialogPane().setContent(dialogContent);

            ButtonType saveButtonType = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);
            budgetDialog.getDialogPane().getButtonTypes().addAll(saveButtonType, ButtonType.CANCEL);

            // Convert the result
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
            });
        });

        // Action for Add Spending
        addSpendingBtn.setOnAction(e -> {
            try {
                double spend = Double.parseDouble(amountField.getText());
                double savings = totalBudget - spend;
                savingsLabel.setText("Savings: ₹" + String.format("%.2f", savings));
            } catch (Exception ex) {
                savingsLabel.setText("Please enter a valid amount.");
            }
        });

        // Spending Input Box
        HBox spendingInputBox = new HBox(10, amountField, datePicker, addSpendingBtn);
        spendingInputBox.setAlignment(Pos.CENTER);

        // VBox Layout for All
        VBox layout = new VBox(20,
                totalBudgetBtn,
                spendingsBtn,
                savingsLabel,
                addSpendingLabel,
                spendingInputBox
        );
        layout.setPadding(new Insets(30));
        layout.setAlignment(Pos.TOP_CENTER);

        Scene scene = new Scene(layout, 500, 400);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
*/
/*

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class BudgetTrackerScene extends Application {

    private double totalBudget = 0.0;
    private double totalSpending = 0.0;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Budget Tracker");

        // Total Budget Button
        Button totalBudgetBtn = new Button("Total Budget (Week/Month)");
        totalBudgetBtn.setPrefWidth(250);

        //  Spending Button
        Button spendingsBtn = new Button("Add Spendings (Day/Week/Month)");
        spendingsBtn.setPrefWidth(250);

        //  Savings (Auto Calculated)
        Label savingsLabel = new Label("Savings: ₹0.00");
        savingsLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        //  Add Previous Spending
        Label addSpendingLabel = new Label("Add Previous Spending:");
        TextField amountField = new TextField();
        amountField.setPromptText("Amount (₹)");

        DatePicker datePicker = new DatePicker();
        datePicker.setPromptText("Date");

        Button addSpendingBtn = new Button("Add Spending");

        // 👉 Total Budget Action
        totalBudgetBtn.setOnAction(e -> {
            Dialog<Double> budgetDialog = new Dialog<>();
            budgetDialog.setTitle("Set Your Budget");

            Label budgetLabel = new Label("Enter Amount (₹):");
            TextField budgetInput = new TextField();
            budgetInput.setPromptText("e.g. 5000");

            Label typeLabel = new Label("Select Period:");
            ComboBox<String> periodComboBox = new ComboBox<>();
            periodComboBox.getItems().addAll("Week", "Month");
            periodComboBox.setPromptText("Select...");

            VBox dialogContent = new VBox(10, budgetLabel, budgetInput, typeLabel, periodComboBox);
            dialogContent.setPadding(new Insets(10));
            budgetDialog.getDialogPane().setContent(dialogContent);

            ButtonType saveButtonType = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);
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
            });
        });

        // 👉 Spendings Button Action (Dialog)
        spendingsBtn.setOnAction(e -> {
            Dialog<Double> spendDialog = new Dialog<>();
            spendDialog.setTitle("Add New Spending");

            Label spendLabel = new Label("Enter Spending Amount (₹):");
            TextField spendInput = new TextField();
            spendInput.setPromptText("e.g. 800");

            Label typeLabel = new Label("Select Period:");
            ComboBox<String> spendPeriodComboBox = new ComboBox<>();
            spendPeriodComboBox.getItems().addAll("Day", "Week", "Month");
            spendPeriodComboBox.setPromptText("Select...");

            VBox dialogContent = new VBox(10, spendLabel, spendInput, typeLabel, spendPeriodComboBox);
            dialogContent.setPadding(new Insets(10));
            spendDialog.getDialogPane().setContent(dialogContent);

            ButtonType saveButtonType = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);
            spendDialog.getDialogPane().getButtonTypes().addAll(saveButtonType, ButtonType.CANCEL);

            spendDialog.setResultConverter(dialogButton -> {
                if (dialogButton == saveButtonType) {
                    try {
                        return Double.parseDouble(spendInput.getText());
                    } catch (Exception ex) {
                        return null;
                    }
                }
                return null;
            });

            spendDialog.showAndWait().ifPresent(spentAmount -> {
                totalSpending += spentAmount;
                updateSavingsLabel(savingsLabel);
            });
        });

        // 👉 Manual Spending Entry
        addSpendingBtn.setOnAction(e -> {
            try {
                double spend = Double.parseDouble(amountField.getText());
                totalSpending += spend;
                updateSavingsLabel(savingsLabel);
            } catch (Exception ex) {
                savingsLabel.setText("Please enter a valid amount.");
            }
        });

        // Spending Input Box
        HBox spendingInputBox = new HBox(10, amountField, datePicker, addSpendingBtn);
        spendingInputBox.setAlignment(Pos.CENTER);

        // VBox Layout for All
        VBox layout = new VBox(20,
                totalBudgetBtn,
                spendingsBtn,
                savingsLabel,
                addSpendingLabel,
                spendingInputBox
        );
        layout.setPadding(new Insets(30));
        layout.setAlignment(Pos.TOP_CENTER);

        Scene scene = new Scene(layout, 550, 450);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // 🔁 Helper to update savings
    private void updateSavingsLabel(Label label) {
        double savings = totalBudget - totalSpending;
        label.setText("Savings: ₹" + String.format("%.2f", savings));
    }

    public static void main(String[] args) {
        launch(args);
    }
}
*/
/*

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class BudgetTrackerScene extends Application {

    private double totalBudget = 0.0;
    private double totalSpending = 0.0;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Budget Tracker");

        // 🧮 Total Budget Button
        Button totalBudgetBtn = new Button("Total Budget (Week/Month)");
        totalBudgetBtn.setPrefWidth(250);

        // 💸 Spending Button
        Button spendingsBtn = new Button("Add Spendings (Day/Week/Month)");
        spendingsBtn.setPrefWidth(250);

        // 🕘 Previous Spending Button
        Button addPreviousSpendBtn = new Button("Add Previous Spendings");
        addPreviousSpendBtn.setPrefWidth(250);

        // 💰 Savings Display
        Label savingsLabel = new Label("Savings: ₹0.00");
        savingsLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        // ➕ Manual Add Spending
        Label addSpendingLabel = new Label("Add Spending Below:");
        TextField amountField = new TextField();
        amountField.setPromptText("Amount (₹)");

        DatePicker datePicker = new DatePicker();
        datePicker.setPromptText("Date");

        Button addSpendingBtn = new Button("Add Spending");

        // 👉 Total Budget Dialog
        totalBudgetBtn.setOnAction(e -> {
            Dialog<Double> budgetDialog = new Dialog<>();
            budgetDialog.setTitle("Set Your Budget");

            Label budgetLabel = new Label("Enter Amount (₹):");
            TextField budgetInput = new TextField();
            budgetInput.setPromptText("e.g. 5000");

            Label typeLabel = new Label("Select Period:");
            ComboBox<String> periodComboBox = new ComboBox<>();
            periodComboBox.getItems().addAll("Week", "Month");
            periodComboBox.setPromptText("Select...");

            VBox dialogContent = new VBox(10, budgetLabel, budgetInput, typeLabel, periodComboBox);
            dialogContent.setPadding(new Insets(10));
            budgetDialog.getDialogPane().setContent(dialogContent);

            ButtonType saveButtonType = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);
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
            });
        });

        // 👉 Spendings Dialog
        spendingsBtn.setOnAction(e -> {
            Dialog<Double> spendDialog = new Dialog<>();
            spendDialog.setTitle("Add New Spending");

            Label spendLabel = new Label("Enter Spending Amount (₹):");
            TextField spendInput = new TextField();
            spendInput.setPromptText("e.g. 800");

            Label typeLabel = new Label("Select Period:");
            ComboBox<String> spendPeriodComboBox = new ComboBox<>();
            spendPeriodComboBox.getItems().addAll("Day", "Week", "Month");
            spendPeriodComboBox.setPromptText("Select...");

            VBox dialogContent = new VBox(10, spendLabel, spendInput, typeLabel, spendPeriodComboBox);
            dialogContent.setPadding(new Insets(10));
            spendDialog.getDialogPane().setContent(dialogContent);

            ButtonType saveButtonType = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);
            spendDialog.getDialogPane().getButtonTypes().addAll(saveButtonType, ButtonType.CANCEL);

            spendDialog.setResultConverter(dialogButton -> {
                if (dialogButton == saveButtonType) {
                    try {
                        return Double.parseDouble(spendInput.getText());
                    } catch (Exception ex) {
                        return null;
                    }
                }
                return null;
            });

            spendDialog.showAndWait().ifPresent(spentAmount -> {
                totalSpending += spentAmount;
                updateSavingsLabel(savingsLabel);
            });
        });

        // 👉 Previous Spendings Dialog
        addPreviousSpendBtn.setOnAction(e -> {
            Dialog<Double> prevSpendDialog = new Dialog<>();
            prevSpendDialog.setTitle("Add Previous Spending");

            Label spendLabel = new Label("Amount (₹):");
            TextField spendInput = new TextField();
            spendInput.setPromptText("e.g. 1200");

            Label dateLabel = new Label("Date:");
            DatePicker previousDate = new DatePicker();

            Label periodLabel = new Label("Select Period:");
            ComboBox<String> periodBox = new ComboBox<>();
            periodBox.getItems().addAll("Day", "Week", "Month");
            periodBox.setPromptText("Choose...");

            VBox content = new VBox(10, spendLabel, spendInput, dateLabel, previousDate, periodLabel, periodBox);
            content.setPadding(new Insets(10));
            prevSpendDialog.getDialogPane().setContent(content);

            ButtonType saveBtnType = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);
            prevSpendDialog.getDialogPane().getButtonTypes().addAll(saveBtnType, ButtonType.CANCEL);

            prevSpendDialog.setResultConverter(dialogButton -> {
                if (dialogButton == saveBtnType) {
                    try {
                        return Double.parseDouble(spendInput.getText());
                    } catch (Exception ex) {
                        return null;
                    }
                }
                return null;
            });

            prevSpendDialog.showAndWait().ifPresent(spent -> {
                totalSpending += spent;
                updateSavingsLabel(savingsLabel);
            });
        });

        // 👉 Manual Spending Entry
        addSpendingBtn.setOnAction(e -> {
            try {
                double spend = Double.parseDouble(amountField.getText());
                totalSpending += spend;
                updateSavingsLabel(savingsLabel);
            } catch (Exception ex) {
                savingsLabel.setText("Please enter a valid amount.");
            }
        });

        // Spending Input Box
        HBox spendingInputBox = new HBox(10, amountField, datePicker, addSpendingBtn);
        spendingInputBox.setAlignment(Pos.CENTER);

        // Layout
        VBox layout = new VBox(20,
                totalBudgetBtn,
                spendingsBtn,
                addPreviousSpendBtn,
                savingsLabel,
                addSpendingLabel,
                spendingInputBox
        );
        layout.setPadding(new Insets(30));
        layout.setAlignment(Pos.TOP_CENTER);

        Scene scene = new Scene(layout, 550, 500);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // 🔁 Update savings display
    private void updateSavingsLabel(Label label) {
        double savings = totalBudget - totalSpending;
        label.setText("Savings: ₹" + String.format("%.2f", savings));
    }

    public static void main(String[] args) {
        launch(args);
    }
}
*/

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.time.LocalDate;

public class BudgetTrackerScene extends Application {

    private double totalBudget = 0.0;
    private double totalSpending = 0.0;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Budget Tracker");

        // 🧮 Total Budget Button
        Button totalBudgetBtn = new Button("Total Budget (Week/Month)");
        totalBudgetBtn.setPrefWidth(250);

        // 💸 Spending Button
        Button spendingsBtn = new Button("Add Spendings (Day/Week/Month)");
        spendingsBtn.setPrefWidth(250);

        // 💰 Savings Display
        Label savingsLabel = new Label("Savings: ₹0.00");
        savingsLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        // 👉 Total Budget Dialog
        totalBudgetBtn.setOnAction(e -> {
            Dialog<Double> budgetDialog = new Dialog<>();
            budgetDialog.setTitle("Set Your Budget");

            Label budgetLabel = new Label("Enter Amount (₹):");
            TextField budgetInput = new TextField();
            budgetInput.setPromptText("e.g. 5000");

            Label typeLabel = new Label("Select Period:");
            ComboBox<String> periodComboBox = new ComboBox<>();
            periodComboBox.getItems().addAll("Week", "Month");
            periodComboBox.setPromptText("Select...");

            VBox dialogContent = new VBox(10, budgetLabel, budgetInput, typeLabel, periodComboBox);
            dialogContent.setPadding(new Insets(10));
            budgetDialog.getDialogPane().setContent(dialogContent);

            ButtonType saveButtonType = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);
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
                Alert alert = new Alert(Alert.AlertType.INFORMATION, "Budget saved successfully!");
                alert.showAndWait();
            });
        });

        // 👉 Spendings Dialog (Now includes previous spending details)
        spendingsBtn.setOnAction(e -> {
            Dialog<Double> spendDialog = new Dialog<>();
            spendDialog.setTitle("Add Spending");

            Label spendLabel = new Label("Amount (₹):");
            TextField spendInput = new TextField();
            spendInput.setPromptText("e.g. 1200");

            Label dateLabel = new Label("Date:");
            DatePicker spendDate = new DatePicker(LocalDate.now());

            Label periodLabel = new Label("Select Period:");
            ComboBox<String> periodBox = new ComboBox<>();
            periodBox.getItems().addAll("Day", "Week", "Month");
            periodBox.setPromptText("Choose...");

            VBox content = new VBox(10, spendLabel, spendInput, dateLabel, spendDate, periodLabel, periodBox);
            content.setPadding(new Insets(10));
            spendDialog.getDialogPane().setContent(content);

            ButtonType saveBtnType = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);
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
            });
        });

        // VBox Layout
        VBox layout = new VBox(20,
                totalBudgetBtn,
                spendingsBtn,
                savingsLabel
        );
        layout.setPadding(new Insets(30));
        layout.setAlignment(Pos.TOP_CENTER);

        Scene scene = new Scene(layout, 550, 400);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // 🔁 Update savings display
    private void updateSavingsLabel(Label label) {
        double savings = totalBudget - totalSpending;
        label.setText("Savings: ₹" + String.format("%.2f", savings));
    }

    public static void main(String[] args) {
        launch(args);
    }
}
