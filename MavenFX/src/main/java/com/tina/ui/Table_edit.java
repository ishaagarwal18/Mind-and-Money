package com.tina.ui;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Table_edit extends Application {
    Stage window;
    TableView<Product1> table;
    TextField nameinput,priceinput,quantityinput;

    public static void main(String[] args) {
        launch(args);
    }

    public void start(Stage stage) throws Exception {
        window=stage;
        window.setTitle("TreeView 2");

        //Name column
        TableColumn<Product1,String> namecolumn=new TableColumn<>("Name");
        namecolumn.setMinWidth(200);
        namecolumn.setCellValueFactory(new PropertyValueFactory<>("name"));

        //Price column
        TableColumn<Product1,Double> pricecolumn=new TableColumn<>("Price");
        namecolumn.setMinWidth(200);
        namecolumn.setCellValueFactory(new PropertyValueFactory<>("price"));

        //Quantity column
        TableColumn<Product1,Integer> quancolumn=new TableColumn<>("Quantity");
        namecolumn.setMinWidth(200);
        namecolumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));

        //Name Input
        nameinput=new TextField();
        nameinput.setPromptText("Name");
        nameinput.setMinWidth(100);

        //Price Input
        priceinput=new TextField();
        priceinput.setPromptText("Price");

        //Quantity Input
        quantityinput=new TextField();
        quantityinput.setPromptText("Quantity");

        //Button
        Button addButton=new Button("Add");
        addButton.setOnAction(e-> addButtonClicked());
        Button deleteButton=new Button("Delete");
        deleteButton.setOnAction(e-> deleteButtonClicked());

        HBox hbox=new HBox();
        hbox.setPadding(new Insets(10,10,10,10));
        hbox.setSpacing(10);
        hbox.getChildren().addAll(nameinput,priceinput,quantityinput,addButton,deleteButton);

        table=new TableView<>();
        table.setItems(getProduct());
        table.getColumns().addAll(namecolumn,pricecolumn,quancolumn);

        VBox layout=new VBox(10);
        layout.getChildren().addAll(table);

        Scene scene=new Scene(layout,300,200);
        window.setScene(scene);
        window.show();
    }

    private void deleteButtonClicked() {
        ObservableList<Product1> select,allproducts;
        allproducts= table.getItems();
        select=table.getSelectionModel().getSelectedItems();

        select.forEach(allproducts::remove);
    }

    private void addButtonClicked() {
        Product1 pro=new Product1();
        pro.setName(nameinput.getText());
        pro.setPrice(Double.parseDouble(priceinput.getText()));
        pro.setQuantity(Integer.parseInt(quantityinput.getText()));
        table.getItems().add(pro);

    }

    ObservableList<Product1> getProduct() {
        ObservableList<Product1> products= FXCollections.observableArrayList();
        products.add(new Product1("Laptop",35000,20));
        products.add(new Product1("Laptop1",45000,96));
        products.add(new Product1("Laptop2",55000,52));
        products.add(new Product1("Laptop3",66000,75));
        products.add(new Product1("Laptop4",75000,25));
        products.add(new Product1("Laptop5",98000,34));
        return products;
    }
}

class Product1{
    String name;
    double price;
    int quantity;

    public Product1() {
        this.name = "";
        this.price = 0;
        this.quantity =0;
    }

    public Product1(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}