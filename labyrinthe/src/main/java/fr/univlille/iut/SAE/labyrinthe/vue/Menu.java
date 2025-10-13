package fr.univlille.iut.SAE.labyrinthe.vue;

import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import javafx.scene.layout.VBox;

public class Menu extends Stage {
    public Menu(){
        VBox root = new VBox();
        Label label = new Label("Labyrinthe");
        root.getChildren().add(label);

        this.setScene(new Scene(root,300,300));
        this.setTitle("Labyrinthe");
        this.show();
    }
}