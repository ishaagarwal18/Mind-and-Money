package MavenFX.src.main.java.com.tina.ui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Validation extends Application {

    Stage window;

    public static void main(String[] args) {
        launch(args);
    }
    public void start(Stage stage){
        window=stage;
        window.setTitle("thenewboston");

        TextField input=new TextField();
        Button button=new Button("Click me");
        button.setOnAction(e-> isInt(input,input.getText()) );

        VBox layout=new VBox(10);
        layout.setPadding(new Insets(20,20,20,20));
        layout.getChildren().addAll(input,button);

        Scene scene=new Scene(layout,300,200);
        window.setScene(scene);
        window.show();
    }

    private boolean isInt(TextField input, String text) {
        try{
            int age=Integer.parseInt(text);
            System.out.println("User is of age : "+age);
            return true;
        } catch (Exception e) {
            System.out.println("Error : "+text + " is not a number");
            return false;
        }
    }

}
