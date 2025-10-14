package fr.univlille.iut.SAE.labyrinthe.vue;

import javafx.geometry.Pos;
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
        Button nouveauJoueur = new Button("Nouveau Joueur");
        nouveauJoueur.setOnAction(e -> {nouveauJoueur();});
        Button chargerPartie = new Button("Charger Partie");
        chargerPartie.setOnAction(e -> {chargerPartie();});

        root.getChildren().addAll(bienvenue, nouveauJoueur, chargerPartie);
        root.setSpacing(10);
        root.setAlignment(Pos.CENTER);

        this.setScene(new Scene(root,300,300));
        this.setTitle("Labyrinthe");
        this.show();
    }

    public void nouveauJoueur(){
        this.close();
        NouveauJoueurVue nouv = new NouveauJoueurVue();
    }

    public void chargerPartie(){
        System.out.println("charger partie");
    }
}