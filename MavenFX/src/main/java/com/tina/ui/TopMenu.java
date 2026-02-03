package MavenFX.src.main.java.com.tina.ui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class TopMenu extends Application {

    Stage window;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception{
        window=stage;
        window.setTitle("Java programming");

        HBox topmenu=new HBox(20);
        Button buttonA=new Button("File");
        Button buttonB=new Button("Edit");
        Button buttonC=new Button("View");
        topmenu.getChildren().addAll(buttonA, buttonB, buttonC);

        VBox leftmenu=new VBox(10);
        Button buttonD=new Button("D");
        Button buttonE=new Button("E");
        Button buttonF=new Button("F");
        leftmenu.getChildren().addAll(buttonD, buttonE, buttonF);

        BorderPane bp=new BorderPane();
        bp.setTop(topmenu);
        bp.setLeft(leftmenu);

        Scene scene=new Scene(bp,300,250);
        window.setScene(scene);
        window.show();
    }
}
