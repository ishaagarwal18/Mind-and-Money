package MavenFX.src.main.java.com.tina.ui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.SeparatorMenuItem;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class menu_Bar extends Application {
    Stage window;
    BorderPane layout;

    public static void main(String[] args) {
        launch(args);
    }
    public void start(Stage stage)
    {
        window=stage;
        window.setTitle("Menu Bar");

        //File Menu
        Menu filemenu=new Menu("File");

        //Menu items
        MenuItem newFile=new MenuItem("New ...");
        newFile.setOnAction(e-> System.out.println("Create a new file..."));
        filemenu.getItems().add(newFile);

        filemenu.getItems().add(new MenuItem("Open..."));
        filemenu.getItems().add(new MenuItem("Save..."));
        filemenu.getItems().add(new SeparatorMenuItem());
        filemenu.getItems().add(new MenuItem("Settings..."));
        filemenu.getItems().add(new SeparatorMenuItem());
        filemenu.getItems().add(new MenuItem("Exit..."));

        //Edit menu
        Menu editmenu=new Menu("_Edit");
        editmenu.getItems().add(new MenuItem("Cut"));
        editmenu.getItems().add(new MenuItem("Copy"));
        editmenu.getItems().add(new MenuItem("Paste"));

        //Main menu bar
        MenuBar menubar=new MenuBar();
        menubar.getMenus().addAll(filemenu);

        layout=new BorderPane();
        layout.setTop(menubar);
        Scene scene=new Scene(layout,300,200);
        window.setScene(scene);
        window.show();
    }
}
