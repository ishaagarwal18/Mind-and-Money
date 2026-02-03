package MavenFX.src.main.java.com.tina.ui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeView;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class tree_view extends Application {
    Stage window;
    TreeView<String > tree;
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        window=stage;
        window.setTitle("TREEVIEW");

        TreeItem<String> root, left,right;
        //Root
        root=new TreeItem<>();
        root.setExpanded(true);

        //Left
        left=makeBranch("Left",root);
        makeBranch("x",left);
        makeBranch("y",left);

        //Right
        right=makeBranch("Right",root);
        makeBranch("A",right);
        makeBranch("B",right);

        //Create tree
        tree=new TreeView<>(root);
        tree.setShowRoot(false);
        tree.getSelectionModel().selectedItemProperty()
                .addListener((v,oldValue,newValue)-> {
                    if(newValue!=null)
                        System.out.println(newValue.getValue());
                });

        //Layout
        StackPane layout=new StackPane();
        layout.getChildren().add(tree);
        Scene scene=new Scene(layout,300,200);
        window.setScene(scene);
        window.show();
    }

    public TreeItem<String> makeBranch(String y, TreeItem<String> parent) {
        TreeItem<String> item=new TreeItem<>(y);
        item.setExpanded(true);
        parent.getChildren().add(item);
        return item;
    }
}
