package MavenFX.src.main.java.com.tina.ui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class JavaFxDemo3 extends Application {
    Button button;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        stage.setTitle("Title of Window");
        button= new Button("Click me");

        /*button.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                System.out.println("I am learning javaFx");
            }
        });*/

        //button.setOnAction(e-> System.out.println("Hello their!"));

        button.setOnAction(e->{
            System.out.println("Hii");
            System.out.println("Bye");
        });

        StackPane layout=new StackPane();
        layout.getChildren().add(button);
        Scene scene=new Scene(layout,300,250);
        stage.setScene(scene);
        stage.show();
    }
}
