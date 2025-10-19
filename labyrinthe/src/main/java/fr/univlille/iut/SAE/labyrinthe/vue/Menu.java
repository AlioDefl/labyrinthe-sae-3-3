package fr.univlille.iut.SAE.labyrinthe.vue;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import javafx.scene.layout.VBox;
import javafx.scene.control.Button;

/**
 * Classe représentant le menu principal du jeu Labyrinthe.
 * Affiche les options pour créer un nouveau joueur ou charger une partie existante.
 */
public class Menu extends Stage {

    /**
     * Constructeur qui initialise et affiche le menu principal.
     */
    public Menu() {
        VBox root = new VBox();
        Label label = new Label("Labyrinthe");
        root.getChildren().add(label);

        Label bienvenue = new Label("Bienvenue :");
        Button nouveauJoueur = new Button("Nouveau Joueur");
        nouveauJoueur.setOnAction(e -> { nouveauJoueur(); });
        Button chargerPartie = new Button("Charger Partie");
        chargerPartie.setOnAction(e -> { chargerPartie(); });

        root.getChildren().addAll(bienvenue, nouveauJoueur, chargerPartie);
        root.setSpacing(10);
        root.setAlignment(Pos.CENTER);

        this.setScene(new Scene(root, 300, 300));
        this.setTitle("Labyrinthe");
        this.show();
    }

    /**
     * Méthode appelée pour créer un nouveau joueur.
     * Ferme le menu et ouvre la fenêtre de création de joueur.
     */
    public void nouveauJoueur() {
        this.close();
        NouveauJoueurVue nouv = new NouveauJoueurVue();
    }

    /**
     * Méthode appelée pour charger une partie existante.
     * Actuellement, affiche un message dans la console.
     */
    public void chargerPartie() {
        System.out.println("charger partie");
    }
}
