package com.tina.ui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.scene.layout.GridPane;

public class gridpane extends Application {

    Stage window;
    public static void main(String[] args) {
        launch(args);
    }

    public void start(Stage stage) throws Exception {
        window=stage;
        window.setTitle("LJ university");

        GridPane grid=new GridPane();
        grid.setPadding(new Insets(10,10,10,10));
        grid.setVgap(8);
        grid.setHgap(10);

        //name label
        Label nameLabel=new Label("Username");
        GridPane.setConstraints(nameLabel,0,0);
        nameLabel.setFont(Font.font("Arial",20));

        //name input
        TextField nameinput=new TextField("Isha");
        GridPane.setConstraints(nameinput,1,0);

        //Password label
        Label passlabel=new Label("Password:");
        GridPane.setConstraints(passlabel,0,1);
        passlabel.setFont(Font.font("Consolas",20));

        //Password input
        TextField passinput = new TextField();
        passinput.setPromptText("password");
        GridPane.setConstraints(passinput,1,1);

        Button loginButton=new Button("Log in");
        GridPane.setConstraints(loginButton,1,2);

        grid.getChildren().addAll(nameLabel,nameinput,passlabel,passinput,loginButton);

        Scene scene=new Scene(grid,300,200);
        window.setScene(scene);
        window.show();
    }
}
