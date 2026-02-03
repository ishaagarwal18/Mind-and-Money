package MavenFX.src.main.java.com.tina.ui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class combo_box extends Application {

    Stage window;
    ComboBox<String> comboBox;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        window=stage;
        window.setTitle("Combo-Box");

        Button button=new Button("Submit");

        comboBox=new ComboBox<>();
        comboBox.getItems().addAll(
                "DDLJ","YJHD","Rab ne banadi jodi","Hum apke hai kon"
        );
        comboBox.setPromptText("What is your favorite movie");
        comboBox.setEditable(true);
        button.setOnAction(e-> printMovie());
        comboBox.setOnAction(e-> System.out.println(comboBox.getValue()));

        VBox layout=new VBox(10);
        layout.setPadding(new Insets(20,20,20,20));
        layout.getChildren().addAll(comboBox,button);

        Scene scene=new Scene(layout,300,200);
        window.setScene(scene);
        window.show();
    }

    private void printMovie() {
        System.out.println(comboBox.getValue());
    }
}
