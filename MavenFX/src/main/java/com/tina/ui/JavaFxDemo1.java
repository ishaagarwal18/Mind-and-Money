package MavenFX.src.main.java.com.tina.ui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

//Extending Application class to create a JavaFX application
//The core functionality of javafx is in Application class
public class JavaFxDemo1 extends Application {

    Button button;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    // This method is automatically called when the application starts
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Title of the Window");

        button = new Button();
        button.setText("Click me");
//        button=new Button("Click me");

        StackPane layout = new StackPane();
        layout.getChildren().add(button); // Add button to layout

        Scene scene = new Scene(layout, 300, 250); // Set layout size
        primaryStage.setScene(scene); // Add scene to stage
        primaryStage.show(); // Show stage
    }
}

/*
* The entire window is called the stage
* The content inside the window/stage is called the scene
* StackPane is just a layout that places elements in the center.*/