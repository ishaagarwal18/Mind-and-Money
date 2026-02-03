package MavenFX.src.main.java.com.tina.ui;//Multiple Scene
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import javafx.scene.layout.VBox;
import javafx.scene.layout.StackPane;

public class JavaFxDemo4 extends Application {

    Stage window;
    Scene scene1,scene2;

    public static void main(String[] args) {
        launch(args);
    }

    public void start(Stage stage) {
        window=stage;

        Label label1=new Label("Welcome to the first scene!");
        Button button1=new Button("Go to scene 2");
        button1.setOnAction(e-> window.setScene(scene2));

        //Layout 1- children are laid out in vertical colum
        VBox layout1 = new VBox(20);
        layout1.getChildren().addAll(label1,button1);
        scene1= new Scene(layout1,200,200);

        //Button2
        Button button2= new Button("This Scene sucks.");
        button2.setOnAction(e-> window.setScene(scene1));

        //Layout 2
        StackPane layout2=new StackPane();
        layout2.getChildren().add(button2);
        scene2=new Scene(layout2,600,300);

        window.setScene(scene1);
        window.setTitle("Title here");
        window.show();
    }
}
