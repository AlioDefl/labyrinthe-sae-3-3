package fr.univlille.iut.SAE.labyrinthe.vue;

import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import javafx.scene.layout.VBox;

import javafx.scene.control.Button;
import javafx.scene.control.Label;


public class Menu extends Stage {
    public Menu(){
        VBox root = new VBox();
        Label label = new Label("Labyrinthe");
        root.getChildren().add(label);



        Label bienvenue = new Label("Bienvenue :");
        Button button = new Button("Nouveau Joueur");
        Button button2 = new Button("Charger Joueur");

        root.getChildren().addAll(bienvenue, button, button2);

        this.setScene(new Scene(root,300,300));
        this.setTitle("Labyrinthe");
        this.show();
    }
}