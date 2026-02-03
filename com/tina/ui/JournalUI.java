package com.tina.ui;

import com.tina.Exception.DataAccessException;
import com.tina.logic.Journal_Logic;
import com.tina.logic.Journal_Logic.Journal;
import com.tina.logic.Journal_Logic.Page;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.List;
import java.util.Optional;

public class JournalUI {

    private final Journal_Logic logic = Journal_Logic.getInstance();

    private TreeView<Object> journalTree;
    private TextField titleField;
    private TextArea contentArea;
    private TreeItem<Object> rootItem;
    private Stage primaryStage;

    private byte[] selectedFileContent = null;
    private Label selectedFileNameLabel;


    public void launchJournal(Stage primaryStage) {
        this.primaryStage = primaryStage;
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #F4F6F8;");

        VBox titleBox = createTitleSection();
        BorderPane journalContent = createJournalContent();
        VBox centerContent = new VBox(40, titleBox, journalContent);
        VBox.setVgrow(journalContent, javafx.scene.layout.Priority.ALWAYS);
        centerContent.setAlignment(Pos.TOP_CENTER);
        centerContent.setPadding(new Insets(40));

        root.setCenter(centerContent);

        root.setLeft(NavigateUI.createSideMenu(primaryStage));
        root.setTop(NavigateUI.createSettingsMenu(primaryStage));

        ScrollPane scrollPane = new ScrollPane(root);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);

        scrollPane.getProperties().put("controller", this);

        Scene scene = new Scene(scrollPane, 1100, 750);
        primaryStage.setTitle("Mind and Money - Journal");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private VBox createTitleSection() {
        Text title = new Text("MIND & MONEY");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 32));
        title.setFill(Color.web("#2C3E50"));

        Text subtitle = new Text("Your Personal Journal");
        subtitle.setFont(Font.font("Arial", 18));
        subtitle.setFill(Color.web("#34495E"));

        VBox titleBox = new VBox(5, title, subtitle);
        titleBox.setAlignment(Pos.CENTER);
        return titleBox;
    }

    private BorderPane createJournalContent() {
        rootItem = new TreeItem<>("My Journals");
        rootItem.setExpanded(true);

        journalTree = new TreeView<>(rootItem);
        journalTree.setShowRoot(false);
        journalTree.setPrefWidth(250);
        journalTree.setStyle("-fx-background-color: #FFFFFF; -fx-border-color: #DDE3E8; -fx-border-radius: 8px; -fx-background-radius: 8px;");

        populateTree();

        titleField = new TextField();
        titleField.setPromptText("Entry Title");
        styleTextField(titleField);

        contentArea = new TextArea();
        contentArea.setPromptText("Start writing your thoughts here...");
        contentArea.setWrapText(true);
        contentArea.setStyle("-fx-background-color: #FFFFFF; -fx-border-color: #DDE3E8; -fx-border-radius: 8px; -fx-background-radius: 8px; -fx-font-size: 14px;");
        VBox.setVgrow(contentArea, javafx.scene.layout.Priority.ALWAYS);

        Button uploadBtn = new Button("Upload .txt File");
        styleButton(uploadBtn, "#8E44AD");
        selectedFileNameLabel = new Label("No file selected.");
        HBox fileBox = new HBox(10, uploadBtn, selectedFileNameLabel);
        fileBox.setAlignment(Pos.CENTER_LEFT);

        Button saveBtn = new Button("SAVE ENTRY");
        styleButton(saveBtn, "#27AE60");

        VBox editorPane = new VBox(15, titleField, contentArea, fileBox, saveBtn);
        editorPane.setPadding(new Insets(0, 0, 0, 20));

        Button addJournalBtn = new Button("New Journal");
        styleButton(addJournalBtn, "#3498DB");
        addJournalBtn.setPrefWidth(250);

        Button addPageBtn = new Button("New Page");
        styleButton(addPageBtn, "#9B59B6");
        addPageBtn.setPrefWidth(250);

        Button deleteBtn = new Button("Delete Selected");
        styleButton(deleteBtn, "#E74C3C");
        deleteBtn.setPrefWidth(250);

        VBox treeControls = new VBox(10, journalTree, addJournalBtn, addPageBtn, deleteBtn);
        VBox.setVgrow(journalTree, javafx.scene.layout.Priority.ALWAYS);

        BorderPane layout = new BorderPane();
        layout.setLeft(treeControls);
        layout.setCenter(editorPane);
        layout.setStyle("-fx-background-color: #FFFFFF; -fx-background-radius: 10px; -fx-padding: 20px; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 5);");

        setupEventHandlers(addJournalBtn, addPageBtn, deleteBtn, saveBtn, uploadBtn);
        attachSelectionListener();

        return layout;
    }

    private void populateTree() {
        List<Journal> allJournals = logic.getAllJournals();
        rootItem.getChildren().clear();

        for (Journal journal : allJournals) {
            TreeItem<Object> journalItem = new TreeItem<>(journal);
            for (String pageId : journal.getPageOrder()) {
                Page page = journal.getPages().get(pageId);
                if (page != null) {
                    TreeItem<Object> pageItem = new TreeItem<>(page);
                    journalItem.getChildren().add(pageItem);
                }
            }
            rootItem.getChildren().add(journalItem);
            journalItem.setExpanded(true);
        }
    }

    private void setupEventHandlers(Button addJournalBtn, Button addPageBtn, Button deleteBtn, Button saveBtn, Button uploadBtn) {
        addJournalBtn.setOnAction(e -> {
            try {
                logic.createJournal("New Journal", "");
                populateTree();
            } catch (DataAccessException ex) {
                showAlert("Database Error", "Could not create a new journal.");
                ex.printStackTrace();
            }
        });

        addPageBtn.setOnAction(e -> {
            TreeItem<Object> selectedItem = journalTree.getSelectionModel().getSelectedItem();
            if (selectedItem == null) {
                showAlert("No Selection", "Please select a journal to add a page to.");
                return;
            }

            Object selectedValue = selectedItem.getValue();
            Journal targetJournal = null;
            if (selectedValue instanceof Journal) {
                targetJournal = (Journal) selectedValue;
            } else if (selectedValue instanceof Page) {
                targetJournal = logic.getJournal(((Page) selectedValue).getJournalId());
            }

            if (targetJournal != null) {
                try {
                    logic.createPage(targetJournal.getId(), "Untitled Page", "");
                    populateTree();
                } catch (DataAccessException ex) {
                    showAlert("Database Error", "Could not create a new page.");
                    ex.printStackTrace();
                }
            }
        });

        deleteBtn.setOnAction(e -> {
            TreeItem<Object> selectedItem = journalTree.getSelectionModel().getSelectedItem();
            if (selectedItem == null || selectedItem.getParent() == null) {
                showAlert("Nothing Selected", "Please select a journal or page to delete.");
                return;
            }

            Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
            confirmation.setTitle("Delete Confirmation");
            confirmation.setHeaderText("Delete '" + selectedItem.getValue().toString() + "'?");
            confirmation.setContentText("Are you sure you want to permanently delete this item?");

            Optional<ButtonType> result = confirmation.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                Object itemToDelete = selectedItem.getValue();
                try {
                    if (itemToDelete instanceof Journal) {
                        logic.deleteJournal(((Journal) itemToDelete).getId());
                    } else if (itemToDelete instanceof Page) {
                        logic.deletePage(((Page) itemToDelete).getJournalId(), ((Page) itemToDelete).getId());
                    }
                    populateTree();
                    clearEditor();
                } catch (DataAccessException ex) {
                    showAlert("Database Error", "Could not delete the item.");
                    ex.printStackTrace();
                }
            }
        });

        saveBtn.setOnAction(e -> {
            TreeItem<Object> selected = journalTree.getSelectionModel().getSelectedItem();
            if (selected == null) return;

            Object itemToSave = selected.getValue();
            String newTitle = titleField.getText();
            String newContent = contentArea.getText();

            try {
                if (itemToSave instanceof Journal) {
                    logic.updateJournal(((Journal) itemToSave).getId(), newTitle, newContent); // Pass newContent as description
                } else if (itemToSave instanceof Page) {
                    Page pageToSave = (Page) itemToSave;
                    // Always save the text from the contentArea. selectedFileContent is for non-text files.
                    logic.updatePage(pageToSave.getJournalId(), pageToSave.getId(), newTitle, newContent, selectedFileContent);
                }
                populateTree();
                reselectItem(itemToSave);
            } catch (DataAccessException ex) {
                showAlert("Database Error", "Could not save the changes.");
                ex.printStackTrace();
            }
        });

        uploadBtn.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Open Text File");
            fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
            File file = fileChooser.showOpenDialog(primaryStage);
            if (file != null) {
                try {
                    // Corrected: Read file content and display it in the TextArea
                    byte[] fileBytes = Files.readAllBytes(file.toPath());
                    String fileText = new String(fileBytes, StandardCharsets.UTF_8);
                    contentArea.setText(fileText);
                    selectedFileNameLabel.setText(file.getName());
                    // We set this to null because we are treating it as text content, not a binary attachment
                    selectedFileContent = null;
                } catch (IOException ex) {
                    showAlert("File Error", "Could not read the selected file.");
                    ex.printStackTrace();
                    selectedFileContent = null;
                    selectedFileNameLabel.setText("Error reading file.");
                }
            }
        });
    }

    private void attachSelectionListener() {
        journalTree.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            selectedFileContent = null;
            selectedFileNameLabel.setText("No file selected.");

            if (newVal != null) {
                Object val = newVal.getValue();
                if (val instanceof Page) {
                    Page page = (Page) val;
                    titleField.setText(page.getTitle());
                    contentArea.setText(page.getContent());
                    contentArea.setDisable(false);
                    titleField.setDisable(false);
                    if (page.getFileContent() != null) {
                        selectedFileNameLabel.setText("Binary file attached (" + page.getFileContent().length + " bytes)");
                    }
                } else if (val instanceof Journal) {
                    Journal journal = (Journal) val;
                    titleField.setText(journal.getTitle());
                    contentArea.setText(journal.getDescription()); // Show description in content area for journals
                    contentArea.setDisable(false); // Allow editing description
                    titleField.setDisable(false);
                }
            } else {
                clearEditor();
            }
        });
    }

    private void clearEditor() {
        titleField.clear();
        contentArea.clear();
        titleField.setDisable(true);
        contentArea.setDisable(true);
        selectedFileContent = null;
        selectedFileNameLabel.setText("No file selected.");
    }

    private void reselectItem(Object itemToSelect) {
        for (TreeItem<Object> journalItem : rootItem.getChildren()) {
            if (journalItem.getValue().equals(itemToSelect)) {
                journalTree.getSelectionModel().select(journalItem);
                return;
            }
            for (TreeItem<Object> pageItem : journalItem.getChildren()) {
                if (pageItem.getValue().equals(itemToSelect)) {
                    journalTree.getSelectionModel().select(pageItem);
                    return;
                }
            }
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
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
}