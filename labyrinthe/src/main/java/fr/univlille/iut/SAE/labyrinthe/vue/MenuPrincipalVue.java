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
 * Vue du menu principal lorsqu'aucun joueur n'est connecté.
 * <p>
 * Affiche le titre du jeu et propose les options : jouer, se connecter / créer un profil, quitter.
 * </p>
 */
public class MenuPrincipalVue {
    private Scene scene; // Scène principale
    private AppManager appManager; // Gestionnaire principal

    /**
     * Constructeur.
     * @param appManager gestionnaire principal
     */
    public MenuPrincipalVue(AppManager appManager) {
        this.appManager = appManager;
        creerInterface();
    }

    /**
     * Crée l'interface graphique.
     */
    private void creerInterface() {
        VBox root = new VBox(); // Container vertical
        root.setSpacing(20); // espacement entre les éléments
        root.setAlignment(Pos.CENTER); // centrer les éléments

        // Label affichant le joueur actuel (même si c'est un invité)
        Label connectedAsLabel = new Label("Connecté en tant que : " + appManager.getJoueurActuel().getNom());

        // Titre principal
        Label titre = new Label("Labyrinthe");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        titre.setTextFill(Color.DARKGRAY);

        // Boutons du menu
        Button jouerButton = creerBouton("Jouer", 400, 50);
        Button seConnecterButton = creerBouton("Se connecter / Créer nouveau profil", 400, 50);
        Button quitterButton = creerBouton("Quitter", 400, 50);

        // Actions des boutons
        jouerButton.setOnAction(e -> appManager.afficherSelectionMode());
        seConnecterButton.setOnAction(e -> appManager.afficherSelectionProfils());
        quitterButton.setOnAction(e -> appManager.quitterApplication());

        // Ajouter tous les éléments au VBox
        root.getChildren().addAll(titre, jouerButton, seConnecterButton, quitterButton, connectedAsLabel);

        // Créer la scène principale avec les dimensions de la fenêtre
        this.scene = new Scene(root, appManager.getWindowWidth(), appManager.getWindowHeight());
    }

    /**
     * Crée un bouton stylisé avec effet de survol.
     * @param texte texte du bouton
     * @param largeur largeur
     * @param hauteur hauteur
     * @return bouton stylisé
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

        // Effet de survol : couleur légèrement modifiée et bordure ajustée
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
