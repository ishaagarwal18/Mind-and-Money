package com.tina.ui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class CloseWindow extends Application {

    Stage window;
    Button button;

    public static void main(String[] args) {
        launch(args);
    }

    public  void start(Stage stage ){
        window=stage;
        window.setTitle("Javafx tutorial");
        button=new Button("Close programs");
        button.setOnAction(e->closeProgram());

        window.setOnCloseRequest(e-> {
            e.consume();
            closeProgram();
        });

        StackPane layout = new StackPane();
        layout.getChildren().add(button);
        Scene scene=new Scene(layout,300,250);
        window.setScene(scene);
        window.show();
    }

    private void closeProgram() {
        /*System.out.println("File is saved!");
        window.close();*/
        boolean answer = ConfirmBox.display("Title","Sure you want to exit?");
        if(answer)
            window.close();
    }
}
