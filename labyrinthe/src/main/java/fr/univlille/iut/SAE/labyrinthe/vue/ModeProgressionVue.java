package fr.univlille.iut.SAE.labyrinthe.vue;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/**
 * Vue pour le mode progression.
 * Permet de charger une partie existante ou d'en créer une nouvelle.
 */
public class ModeProgressionVue {
    private Scene scene;
    private AppManager appManager;

    /**
     * Constructeur.
     * @param appManager gestionnaire principal
     */
    public ModeProgressionVue(AppManager appManager) {
        this.appManager = appManager;
        creerInterface();
    }

    /**
     * Crée l'interface graphique du mode progression.
     */
    private void creerInterface() {
        VBox root = new VBox();
        root.setSpacing(20);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f0f0f0;");

        // Titre
        Label titre = new Label("Mode progression");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        titre.setTextFill(Color.DARKGRAY);

        // Informations sur le joueur connecté
        Label joueurLabel = new Label("Joueur : " + appManager.getJoueurActuel().getNom());
        joueurLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        joueurLabel.setTextFill(Color.BLUE);

        // Boutons
        Button chargerPartieButton = creerBouton("Charger une partie", 200, 50);
        Button nouvellePartieButton = creerBouton("Nouvelle partie", 200, 50);
        Button quitterButton = creerBouton("Retour", 200, 50);

        // Actions des boutons
        chargerPartieButton.setOnAction(e -> appManager.afficherChargerPartie());
        nouvellePartieButton.setOnAction(e -> appManager.afficherNouvellePartie());
        quitterButton.setOnAction(e -> appManager.afficherSelectionMode());

        // Ajouter les composants à la racine
        root.getChildren().addAll(joueurLabel, titre, chargerPartieButton, nouvellePartieButton, quitterButton);

        this.scene = new Scene(root, appManager.getWindowWidth(), appManager.getWindowHeight());
    }

    /**
     * Crée un bouton stylisé avec effet de survol.
     * @param texte texte du bouton
     * @param largeur largeur du bouton
     * @param hauteur hauteur du bouton
     * @return le bouton stylisé
     */
    private Button creerBouton(String texte, double largeur, double hauteur) {
        Button bouton = new Button(texte);
        bouton.setPrefSize(largeur, hauteur);
        bouton.setStyle(
                "-fx-background-color: #e0e0e0; " +
                        "-fx-text-fill: #333333; " +
                        "-fx-font-size: 16px; " +
                        "-fx-font-weight: bold; " +
                        "-fx-border-radius: 5px; " +
                        "-fx-background-radius: 5px; " +
                        "-fx-border-color: #cccccc; " +
                        "-fx-border-width: 1px;"
        );

        // Effet de survol
        bouton.setOnMouseEntered(e ->
                bouton.setStyle(
                        "-fx-background-color: #d0d0d0; " +
                                "-fx-text-fill: #333333; " +
                                "-fx-font-size: 16px; " +
                                "-fx-font-weight: bold; " +
                                "-fx-border-radius: 5px; " +
                                "-fx-background-radius: 5px; " +
                                "-fx-border-color: #bbbbbb; " +
                                "-fx-border-width: 1px;"
                )
        );

        bouton.setOnMouseExited(e ->
                bouton.setStyle(
                        "-fx-background-color: #e0e0e0; " +
                                "-fx-text-fill: #333333; " +
                                "-fx-font-size: 16px; " +
                                "-fx-font-weight: bold; " +
                                "-fx-border-radius: 5px; " +
                                "-fx-background-radius: 5px; " +
                                "-fx-border-color: #cccccc; " +
                                "-fx-border-width: 1px;"
                )
        );

        return bouton;
    }

    public Scene getScene() {
        return scene;
    }
}
