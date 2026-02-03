package com.tina.ui;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class ScheduleUI extends Application {

    private final ObservableList<ScheduleEntry> daySchedule = FXCollections.observableArrayList();
    private final ObservableList<ScheduleEntry> weekSchedule = FXCollections.observableArrayList();
    private final ObservableList<ScheduleEntry> monthSchedule = FXCollections.observableArrayList();
    private final ObservableList<ScheduleEntry> overallSchedule = FXCollections.observableArrayList();
    private final ObservableList<ScheduleEntry> timetable = FXCollections.observableArrayList();

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Scheduler");

        TabPane tabPane = new TabPane();

        tabPane.getTabs().addAll(
                createTab("Day", daySchedule),
                createTab("Week", weekSchedule),
                createTab("Month", monthSchedule),
                createTab("Overall", overallSchedule),
                createTab("Timetable", timetable)
        );

        VBox root = new VBox(tabPane);
        Scene scene = new Scene(root, 800, 500);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private Tab createTab(String name, ObservableList<ScheduleEntry> scheduleList) {
        Tab tab = new Tab(name);
        tab.setClosable(false);

        TableView<ScheduleEntry> table = new TableView<>(scheduleList);
        table.setEditable(true);

        TableColumn<ScheduleEntry, String> taskCol = new TableColumn<>("Task");
        taskCol.setCellValueFactory(new PropertyValueFactory<>("task"));

        TableColumn<ScheduleEntry, String> timeCol = new TableColumn<>("Time");
        timeCol.setCellValueFactory(new PropertyValueFactory<>("time"));

        table.getColumns().addAll(taskCol, timeCol);

        TextField taskInput = new TextField();
        taskInput.setPromptText("Task");

        TextField timeInput = new TextField();
        timeInput.setPromptText("Time (e.g. 9AM - 10AM)");

        Button addBtn = new Button("Add");
        addBtn.setOnAction(e -> {
            String task = taskInput.getText();
            String time = timeInput.getText();
            if (!task.isEmpty() && !time.isEmpty()) {
                scheduleList.add(new ScheduleEntry(task, time));
                taskInput.clear();
                timeInput.clear();
            }
        });

        Button editBtn = new Button("Edit Selected");
        editBtn.setOnAction(e -> {
            ScheduleEntry selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                selected.setTask(taskInput.getText());
                selected.setTime(timeInput.getText());
                table.refresh();
                taskInput.clear();
                timeInput.clear();
            }
        });

        Button deleteBtn = new Button("Delete Selected");
        deleteBtn.setOnAction(e -> {
            ScheduleEntry selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                scheduleList.remove(selected);
            }
        });

        HBox inputLayout = new HBox(10, taskInput, timeInput, addBtn, editBtn, deleteBtn);
        inputLayout.setPadding(new Insets(10));

        VBox layout = new VBox(10, table, inputLayout);
        layout.setPadding(new Insets(10));
        tab.setContent(layout);
        return tab;
    }

    public static void main(String[] args) {
        launch(args);
    }

    public static class ScheduleEntry {
        private String task;
        private String time;

        public ScheduleEntry(String task, String time) {
            this.task = task;
            this.time = time;
        }

        public String getTask() {
            return task;
        }

        public void setTask(String task) {
            this.task = task;
        }

        public String getTime() {
            return time;
        }

        public void setTime(String time) {
            this.time = time;
        }
    }
}