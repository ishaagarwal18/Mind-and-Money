package MavenFX.src.main.java.com.tina.ui;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

// Also implementing EventHandler<ActionEvent> to handle button click events
public class JavaFxDemo2 extends Application implements EventHandler<ActionEvent> {

    Button button;

    public static void main(String[] args) {
        launch(args);
    }

    public void start(Stage primaryStage) {
        primaryStage.setTitle("Title of the Window");

        button = new Button();
        button.setText("Click me");
//        button=new Button("Click me");

        button.setOnAction(this);

        StackPane layout = new StackPane();
        layout.getChildren().add(button);

        Scene scene = new Scene(layout, 300, 250);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    @Override
    //The handle() method deals with the click event.
    // This method is called when the button is clicked
    public void handle(ActionEvent actionEvent) {
        // Checking if the source of the event is our button
        if(actionEvent.getSource()==button)
        {
            System.out.println("Hello Friends!");
        }
    }
}
