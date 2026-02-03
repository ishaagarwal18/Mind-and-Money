package MavenFX.src.main.java.com.tina.ui;

import javafx.application.Application;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class listview extends Application {

    Stage window;
    Scene scene;
    Button button;
    ListView<String> listView;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        window=stage;
        window.setTitle("ListView");

        Button button=new Button("Submit");

        listView=new ListView<>();
        listView.getItems().addAll("Iron Man","Titanic","Spiderman","tmkoc");
        listView.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);

        button.setOnAction(e-> buttonClicked());

        VBox layout=new VBox(10);
        layout.setPadding(new Insets(10,10,10,10));
        layout.getChildren().add(button);

        Scene scene=new Scene(layout,300,200);
        window.setScene(scene);
        window.show();
    }

    private void buttonClicked() {
        String message="";
        ObservableList<String> movies;
        movies=listView.getSelectionModel().getSelectedItems();
        for(String movie : movies){
            message+=movie+"\n";
        }
        System.out.println(message);
    }
}
