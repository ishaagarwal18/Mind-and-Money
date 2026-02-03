package com.tina.ui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class JavaFxDemo5 extends Application {

    Button button;
    Stage window;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        window=stage;
        window.setTitle("Welcome");

        button=new Button("Click me");

        //MavenFX.src.main.java.com.tina.ui.AlertBox
        button.setOnAction(e-> AlertBox.display("Title of Window","This alert box is awesome!"));

        //MavenFX.src.main.java.com.tina.ui.ConfirmBox
        /*button.setOnAction(e-> {
            boolean result= MavenFX.src.main.java.com.tina.ui.ConfirmBox.display("Title of Window","Are you sure you want to close!");
            System.out.println(result);
        });*/

        StackPane layout=new StackPane();
        layout.getChildren().add(button);
        Scene scene=new Scene(layout,300,200);
        window.setScene(scene);
        window.show();
    }
}