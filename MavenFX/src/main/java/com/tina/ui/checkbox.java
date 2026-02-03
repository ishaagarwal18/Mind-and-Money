package MavenFX.src.main.java.com.tina.ui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class checkbox extends Application {

    Stage window;

    public static void main(String[] args) {
        launch(args);
    }
    @Override
    public void start(Stage stage) throws Exception {
        window=stage;
        window.setTitle("--Welcome--");

        //CheckBox
        CheckBox box1=new CheckBox("Burger");
        CheckBox box2=new CheckBox("Pizza");
        box2.setSelected(true);//the box will be selected automatically

        //Button
        Button button=new Button("Order now");
        button.setOnAction(e-> handleOperation(box1,box2));

        //Layout
        VBox layout=new VBox(20);
        layout.setPadding(new Insets(10,10,10,10));
        layout.getChildren().add(button);
    }

    private void handleOperation(CheckBox box1, CheckBox box2) {
        String message="Users Order \n";
        if(box1.isSelected())
        {
            message+="Burger\n";
        }
        if(box2.isSelected())
        {
            message+="pizza\n";
        }
        System.out.println(message);
    }
}
