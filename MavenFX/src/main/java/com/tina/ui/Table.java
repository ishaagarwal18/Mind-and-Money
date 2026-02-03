package com.tina.ui;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Table extends Application {
    Stage window;
    TableView<Product> table;

    public static void main(String[] args) {
        launch(args);
    }
    //dual excel solar tracker
    @Override
    public void start(Stage stage) throws Exception {
        window=stage;
        window.setTitle("TreeView 2");

        //Name column
        TableColumn<Product,String> namecolumn=new TableColumn<>("Name");
        namecolumn.setMinWidth(200);
        namecolumn.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Product,Double> pricecolumn=new TableColumn<>("Price");
        namecolumn.setMinWidth(200);
        namecolumn.setCellValueFactory(new PropertyValueFactory<>("price"));

        TableColumn<Product,Integer> quancolumn=new TableColumn<>("Quantity");
        namecolumn.setMinWidth(200);
        namecolumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));

        table=new TableView<>();
        table.setItems(getProduct());
        table.getColumns().addAll(namecolumn,pricecolumn,quancolumn);

        VBox layout=new VBox(10);
        layout.getChildren().addAll(table);

        Scene scene=new Scene(layout,400,300);
        window.setScene(scene);
        window.show();
    }
    ObservableList<Product> getProduct() {
        ObservableList<Product> products= FXCollections.observableArrayList();
        products.add(new Product("Laptop",35000,20));
        products.add(new Product("Laptop1",45000,96));
        products.add(new Product("Laptop2",55000,52));
        products.add(new Product("Laptop3",66000,75));
        products.add(new Product("Laptop4",75000,25));
        products.add(new Product("Laptop5",98000,34));

        return products;
    }
}

class Product{
    String name;
    double price;
    int quantity;

    public Product() {
        this.name = "";
        this.price = 0;
        this.quantity =0;
    }

    public Product(String name, double price, int quantity) {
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