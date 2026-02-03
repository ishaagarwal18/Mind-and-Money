package MavenFX.src.main.java.com.tina.ui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class DropDownMenu extends Application {

    Stage window;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        window=stage;
        window.setTitle("Drop Down Menu");

        Button button=new Button("Option");

        ChoiceBox<String> choicebox=new ChoiceBox<>();
        //getItems returns the observableList object which you can add items to
        choicebox.getItems().add("Apples");
        choicebox.getItems().add("Banana");
        choicebox.getItems().add("Mango");
        choicebox.getItems().add("Watermelon");
        choicebox.getItems().addAll("Guava","Watermelon");
        choicebox.setValue("Mango");//default value

        button.setOnAction(e-> getChoice(choicebox));

        VBox layout=new VBox(10);
        layout.setPadding(new Insets(10,10,10,10));
        layout.getChildren().add(button);

        Scene scene=new Scene(layout,300,200);
        window.setScene(scene);
        window.show();
    }

    private void getChoice(ChoiceBox<String> choicebox) {
        String food=choicebox.getValue();//extract selected value
        System.out.println(food);
    }
}
