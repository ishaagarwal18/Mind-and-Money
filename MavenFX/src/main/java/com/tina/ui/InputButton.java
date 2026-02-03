package MavenFX.src.main.java.com.tina.ui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class InputButton extends Application {

    Stage window;

    public static void main(String[] args) {
        launch(args);
    }
    @Override
    public void start(Stage stage) throws Exception {
        window=stage;
        window.setTitle("Hello Friends!");

        TextField input=new TextField();
        Button button=new Button("Click me ");
        button.setOnAction(e-> System.out.println(input.getText()));

        VBox layout=new VBox();
        layout.setPadding(new Insets(20,10,10,10));
        layout.getChildren().addAll(input,button);
        Scene scene=new Scene(layout,300,200);
        window.setScene(scene);
        window.show();
    }
}
