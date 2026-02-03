package com.tina.ui;

import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Callback;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

public class Budget {

    // --- Data Model Class for Spending ---
    public static class SpendingEntry {
        private final SimpleDoubleProperty amount;
        private final SimpleStringProperty description;
        private final SimpleStringProperty tag;
        private final SimpleObjectProperty<LocalDate> date;

        public SpendingEntry(double amount, String description, String tag, LocalDate date) {
            this.amount = new SimpleDoubleProperty(amount);
            this.description = new SimpleStringProperty(description);
            this.tag = new SimpleStringProperty(tag);
            this.date = new SimpleObjectProperty<>(date);
        }

        public double getAmount() { return amount.get(); }
        public String getDescription() { return description.get(); }
        public String getTag() { return tag.get(); }
        public LocalDate getDate() { return date.get(); }

        public String getFormattedDate() {
            return date.get().format(DateTimeFormatter.ofPattern("dd MMM yyyy"));
        }
    }

    private double totalBudget = 0.0;
    private double totalSpending = 0.0;
    private Label savingsLabel;
    private Label totalBudgetLabel;
    private final ObservableList<SpendingEntry> spendingHistory = FXCollections.observableArrayList();
    private TableView<SpendingEntry> spendingTable;

    public void launchBudget(Stage primaryStage) {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #F4F6F8;");

        // --- Top Title Section ---
        VBox titleBox = createTitleSection();

        // --- Main Content ---
        VBox budgetContent = createBudgetSection();
        VBox centerContent = new VBox(40, titleBox, budgetContent);
        centerContent.setAlignment(Pos.TOP_CENTER);
        centerContent.setPadding(new Insets(40));

        root.setCenter(centerContent);
        root.setLeft(createSideMenu(primaryStage));
        root.setTop(createSettingsMenu());

        // --- Create and configure ScrollPane ---
        ScrollPane scrollPane = new ScrollPane(root);
        scrollPane.setFitToWidth(true); // Makes the content fit the width of the scroll pane
        scrollPane.setFitToHeight(true); // Makes the content fit the height of the scroll pane

        Scene scene = new Scene(scrollPane, 1200, 900); // Use the scrollPane as the root of the scene
        primaryStage.setTitle("Mind and Money - Budget");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private VBox createTitleSection() {
        Text title = new Text("MIND & MONEY");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 32));
        title.setFill(Color.web("#2C3E50"));

        Text subtitle = new Text("Your Financial Overview");
        subtitle.setFont(Font.font("Arial", 18));
        subtitle.setFill(Color.web("#34495E"));

        VBox titleBox = new VBox(5, title, subtitle);
        titleBox.setAlignment(Pos.CENTER);
        return titleBox;
    }

    private VBox createBudgetSection() {
        HBox displaySection = createDisplaySection();
        GridPane budgetInputGrid = createBudgetInputGrid();
        GridPane spendingInputGrid = createSpendingInputGrid();
        HBox historyControlSection = createHistoryControlSection();
        spendingTable = createSpendingTable();
        Button saveButton = createSaveButton();

        VBox layout = new VBox(20, displaySection, budgetInputGrid, spendingInputGrid, new Separator(), historyControlSection, spendingTable, saveButton);
        layout.setPadding(new Insets(30));
        layout.setAlignment(Pos.TOP_CENTER);
        layout.setStyle("-fx-background-color: #FFFFFF; -fx-background-radius: 10px; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 5);");
        layout.setMaxWidth(950);
        VBox.setVgrow(spendingTable, Priority.ALWAYS);

        return layout;
    }

    private HBox createDisplaySection() {
        totalBudgetLabel = new Label("Total Budget: ₹0.00");
        totalBudgetLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        totalBudgetLabel.setTextFill(Color.web("#2C3E50"));

        savingsLabel = new Label("Savings: ₹0.00");
        savingsLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        savingsLabel.setTextFill(Color.web("#16A085"));

        HBox displayBox = new HBox(50, totalBudgetLabel, savingsLabel);
        displayBox.setAlignment(Pos.CENTER);
        displayBox.setPadding(new Insets(0, 0, 15, 0));
        return displayBox;
    }

    private GridPane createBudgetInputGrid() {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setAlignment(Pos.CENTER);

        grid.add(createSectionLabel("Set Your Budget"), 0, 0, 4, 1);

        // --- Labels for input fields ---
        grid.add(createInputLabel("Amount"), 0, 1);
        grid.add(createInputLabel("Start Date"), 1, 1);
        grid.add(createInputLabel("End Date"), 2, 1);

        // --- Input Fields ---
        TextField budgetAmountField = new TextField();
        budgetAmountField.setPromptText("e.g., 5000");
        styleTextField(budgetAmountField);

        DatePicker budgetStartDate = new DatePicker();
        DatePicker budgetEndDate = new DatePicker();

        Button setBudgetButton = new Button("SET BUDGET");
        styleButton(setBudgetButton, "#3498DB");
        setBudgetButton.setPrefWidth(150);

        // Add fields to the grid in the next row
        grid.add(budgetAmountField, 0, 2);
        grid.add(budgetStartDate, 1, 2);
        grid.add(budgetEndDate, 2, 2);
        grid.add(setBudgetButton, 3, 2);

        setBudgetButton.setOnAction(e -> {
            try {
                double amount = Double.parseDouble(budgetAmountField.getText());
                if (budgetStartDate.getValue() == null || budgetEndDate.getValue() == null) {
                    showAlert("Date Error", "Please select both a start and end date for the budget.");
                    return;
                }
                if (budgetStartDate.getValue().isAfter(budgetEndDate.getValue())) {
                    showAlert("Date Error", "Start date cannot be after the end date.");
                    return;
                }
                totalBudget = amount;
                updateLabels();
                budgetAmountField.clear();
            } catch (NumberFormatException ex) {
                showAlert("Input Error", "Please enter a valid number for the budget amount.");
            }
        });

        return grid;
    }

    private GridPane createSpendingInputGrid() {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setAlignment(Pos.CENTER);

        grid.add(createSectionLabel("Add a Spending Transaction"), 0, 0, 5, 1);

        // --- Labels for input fields ---
        grid.add(createInputLabel("Amount"), 0, 1);
        grid.add(createInputLabel("Description"), 1, 1);
        grid.add(createInputLabel("Tags"), 2, 1);

        // --- Input Fields (Row 1) ---
        TextField amountField = new TextField();
        styleTextField(amountField);

        TextField descriptionField = new TextField();
        styleTextField(descriptionField);

        TextField tagsField = new TextField();
        tagsField.setPromptText("e.g., food, travel");
        styleTextField(tagsField);

        grid.add(amountField, 0, 2);
        grid.add(descriptionField, 1, 2);
        grid.add(tagsField, 2, 2);

        // --- Labels for input fields (Row 2) ---
        grid.add(createInputLabel("Start Date"), 0, 3);
        grid.add(createInputLabel("End Date"), 1, 3);

        // --- Input Fields (Row 2) ---
        DatePicker startDate = new DatePicker(LocalDate.now());
        DatePicker endDate = new DatePicker(LocalDate.now());

        Button addSpendingButton = new Button("ADD SPENDING");
        styleButton(addSpendingButton, "#E74C3C");
        addSpendingButton.setPrefWidth(150);

        grid.add(startDate, 0, 4);
        grid.add(endDate, 1, 4);
        grid.add(addSpendingButton, 2, 4);
        GridPane.setHalignment(addSpendingButton, HPos.LEFT);


        addSpendingButton.setOnAction(e -> {
            try {
                double amount = Double.parseDouble(amountField.getText());
                String description = descriptionField.getText();
                String tags = tagsField.getText();
                LocalDate start = startDate.getValue();
                LocalDate end = endDate.getValue();

                if (description.isEmpty() || start == null || end == null) {
                    showAlert("Input Error", "Please provide description and select valid dates.");
                    return;
                }
                if (start.isAfter(end)) {
                    showAlert("Date Error", "Start date cannot be after the end date.");
                    return;
                }

                for (LocalDate date = start; !date.isAfter(end); date = date.plusDays(1)) {
                    spendingHistory.add(new SpendingEntry(amount, description, tags, date));
                    totalSpending += amount;
                }

                updateLabels();
                amountField.clear();
                descriptionField.clear();
                tagsField.clear();

            } catch (NumberFormatException ex) {
                showAlert("Input Error", "Please enter a valid number for the spending amount.");
            }
        });

        return grid;
    }

    private HBox createHistoryControlSection() {
        Label historyLabel = createSectionLabel("Spending History");

        Button sortBySpendingBtn = new Button("Sort by Amount");
        Button sortByTagBtn = new Button("Sort by Tag");
        Button groupByDateBtn = new Button("Group by Date");

        styleSecondaryButton(sortBySpendingBtn);
        styleSecondaryButton(sortByTagBtn);
        styleSecondaryButton(groupByDateBtn);

        sortBySpendingBtn.setOnAction(e -> System.out.println("Sorting by spending..."));
        sortByTagBtn.setOnAction(e -> System.out.println("Sorting by tag..."));
        groupByDateBtn.setOnAction(e -> System.out.println("Grouping by date..."));

        HBox controls = new HBox(10, sortBySpendingBtn, sortByTagBtn, groupByDateBtn);
        controls.setAlignment(Pos.CENTER_RIGHT);

        HBox container = new HBox(historyLabel, new Region(), controls);
        HBox.setHgrow(new Region(), Priority.ALWAYS);
        container.setAlignment(Pos.CENTER_LEFT);
        return container;
    }

    private TableView<SpendingEntry> createSpendingTable() {
        TableView<SpendingEntry> table = new TableView<>();
        table.setItems(spendingHistory);

        TableColumn<SpendingEntry, String> amountCol = new TableColumn<>("Amount");
        amountCol.setCellValueFactory(cellData -> new SimpleStringProperty(String.format("₹%.2f", cellData.getValue().getAmount())));
        amountCol.setPrefWidth(100);

        TableColumn<SpendingEntry, String> descCol = new TableColumn<>("Description");
        descCol.setCellValueFactory(new PropertyValueFactory<>("description"));
        descCol.setPrefWidth(250);

        TableColumn<SpendingEntry, String> tagCol = new TableColumn<>("Tags");
        tagCol.setCellValueFactory(new PropertyValueFactory<>("tag"));
        tagCol.setPrefWidth(200);

        TableColumn<SpendingEntry, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(new PropertyValueFactory<>("formattedDate"));
        dateCol.setPrefWidth(120);

        TableColumn<SpendingEntry, Void> deleteCol = new TableColumn<>("Action");
        addDeleteButtonToTable(deleteCol);
        deleteCol.setPrefWidth(80);

        table.getColumns().addAll(amountCol, descCol, tagCol, dateCol, deleteCol);
        return table;
    }

    private void addDeleteButtonToTable(TableColumn<SpendingEntry, Void> column) {
        Callback<TableColumn<SpendingEntry, Void>, TableCell<SpendingEntry, Void>> cellFactory = new Callback<>() {
            @Override
            public TableCell<SpendingEntry, Void> call(final TableColumn<SpendingEntry, Void> param) {
                return new TableCell<>() {
                    private final Button btn = new Button("Delete");
                    {
                        btn.setStyle("-fx-background-color: #E74C3C; -fx-text-fill: white; -fx-font-size: 10px; -fx-background-radius: 5px;");
                        btn.setOnAction(event -> {
                            SpendingEntry entry = getTableView().getItems().get(getIndex());

                            Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to delete this entry?", ButtonType.YES, ButtonType.NO);
                            Optional<ButtonType> result = confirmation.showAndWait();

                            if (result.isPresent() && result.get() == ButtonType.YES) {
                                spendingHistory.remove(entry);
                                totalSpending -= entry.getAmount();
                                updateLabels();
                            }
                        });
                    }

                    @Override
                    public void updateItem(Void item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty) {
                            setGraphic(null);
                        } else {
                            setGraphic(btn);
                            setAlignment(Pos.CENTER);
                        }
                    }
                };
            }
        };
        column.setCellFactory(cellFactory);
    }

    private Button createSaveButton() {
        Button saveButton = new Button("SAVE CHANGES");
        styleButton(saveButton, "#27AE60");
        saveButton.setPrefWidth(200);
        saveButton.setOnAction(e -> {
            System.out.println("Saving changes to the database...");
            showAlert("Success", "Your changes have been saved (simulation).");
        });
        return saveButton;
    }

    private void updateLabels() {
        totalBudgetLabel.setText(String.format("Total Budget: ₹%.2f", totalBudget));
        double savings = totalBudget - totalSpending;
        savingsLabel.setText(String.format("Savings: ₹%.2f", savings));
        if (savings < 0) {
            savingsLabel.setTextFill(Color.web("#E74C3C"));
        } else {
            savingsLabel.setTextFill(Color.web("#16A085"));
        }
    }

    // Helper method for creating input field labels
    private Label createInputLabel(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
        label.setTextFill(Color.web("#34495E"));
        return label;
    }

    private Label createSectionLabel(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        label.setTextFill(Color.web("#34495E"));
        return label;
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private VBox createSideMenu(Stage stage) {
        Button homeBtn = new Button("Home");
        Button journalBtn = new Button("Journal");
        Button budgetBtn = new Button("Budget");
        Button scheduleBtn = new Button("Schedule");

        styleSideMenuButton(homeBtn);
        styleSideMenuButton(journalBtn);
        styleSideMenuButton(budgetBtn);
        styleSideMenuButton(scheduleBtn);

        homeBtn.setOnAction(e -> {
            HomePageUI homePage = new HomePageUI();
            homePage.launchHome(stage);
        });

        VBox sideMenu = new VBox(15, homeBtn, journalBtn, budgetBtn, scheduleBtn);
        sideMenu.setPadding(new Insets(40, 20, 20, 20));
        sideMenu.setStyle("-fx-background-color: #EAECEE;");
        sideMenu.setAlignment(Pos.TOP_CENTER);
        return sideMenu;
    }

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

    private void styleSecondaryButton(Button button) {
        button.setFont(Font.font("Arial", FontWeight.NORMAL, 12));
        button.setPrefHeight(30);
        String baseStyle = "-fx-background-color: #ECF0F1;" +
                "-fx-text-fill: #34495E;" +
                "-fx-background-radius: 5px;" +
                "-fx-border-color: #BDC3C7;" +
                "-fx-border-radius: 5px;";

        String hoverStyle = "-fx-background-color: #D5D8DC;" +
                "-fx-text-fill: #2C3E50;" +
                "-fx-background-radius: 5px;" +
                "-fx-border-color: #3498DB;";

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
}