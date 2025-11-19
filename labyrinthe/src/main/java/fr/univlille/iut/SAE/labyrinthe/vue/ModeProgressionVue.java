package fr.univlille.iut.SAE.labyrinthe.vue;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/**
 * Vue pour le mode progression.
 * Permet de créer une nouvelle partie ou de retourner au menu.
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

        // Charger l'image d'arrière-plan
        try {
            Image bgImage = new Image(getClass().getResourceAsStream("/images/arriere-plan1.jpg"));
            BackgroundSize bgSize = new BackgroundSize(BackgroundSize.AUTO, BackgroundSize.AUTO, false, false, false, true);
            BackgroundImage backgroundImage = new BackgroundImage(bgImage, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER, bgSize);
            root.setBackground(new Background(backgroundImage));
        } catch (Exception e) {
            root.setStyle("-fx-background-color: #87CEEB;");
            e.printStackTrace();
        }

        // Titre
        Label titre = new Label("Mode progression");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        titre.setTextFill(Color.web("#FF1493")); // Rose Patrick

        // Informations sur le joueur connecté
        Label joueurLabel = new Label("Joueur : " + appManager.getJoueurActuel().getNom());
        joueurLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        joueurLabel.setTextFill(Color.web("#8B4513")); // Marron

        // Boutons
        Button nouvellePartieButton = creerBouton("Nouvelle partie", 200, 50);
        Button continuerButton = creerBouton("Continuer la partie", 200, 50);
        Button quitterButton = creerBouton("Retour", 200, 50);

        // Actions des boutons
        nouvellePartieButton.setOnAction(e -> appManager.afficherNouvellePartie());

        //Continuer charge la sauvegarde ET reprend le défi en cours
        continuerButton.setOnAction(e -> {
            String nomJoueur = appManager.getJoueurActuel().getNom();

            // Charger la partie si elle existe
            if (appManager.hasSave(nomJoueur)) {
                appManager.chargerPartie(nomJoueur);
                // Reprendre le défi en cours avec la position sauvegardée
                appManager.continuerDefiEnCours();
            } else {
                System.out.println(" Aucune sauvegarde trouvée");
                appManager.afficherEtapes();
            }
        });


        quitterButton.setOnAction(e -> appManager.afficherSelectionMode());

        // Vérifier si le joueur a une sauvegarde pour afficher le bon bouton
        VBox boutons = new VBox();
        boutons.setSpacing(15);
        boutons.setAlignment(Pos.CENTER);

        String nomJoueur = appManager.getJoueurActuel().getNom();
        if (appManager.hasSave(nomJoueur)) {
            // Le joueur a une sauvegarde : afficher "Continuer" + "Nouvelle partie"
            boutons.getChildren().addAll(continuerButton, nouvellePartieButton);
        } else {
            // Pas de sauvegarde : seulement "Nouvelle partie"
            boutons.getChildren().add(nouvellePartieButton);
        }
        // Ajouter les composants à la racine
        root.getChildren().addAll(joueurLabel, titre, boutons, quitterButton);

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
                "-fx-background-color: #FFD700; " +
                        "-fx-text-fill: #8B4513; " +
                        "-fx-font-size: 16px; " +
                        "-fx-font-weight: bold; " +
                        "-fx-border-radius: 10px; " +
                        "-fx-background-radius: 10px; " +
                        "-fx-border-color: #FFA500; " +
                        "-fx-border-width: 2px;"
        );

        // Effet de survol
        bouton.setOnMouseEntered(e ->
                bouton.setStyle(
                        "-fx-background-color: #FFA500; " +
                                "-fx-text-fill: #8B4513; " +
                                "-fx-font-size: 16px; " +
                                "-fx-font-weight: bold; " +
                                "-fx-border-radius: 10px; " +
                                "-fx-background-radius: 10px; " +
                                "-fx-border-color: #FF8C00; " +
                                "-fx-border-width: 2px;"
                )
        );

        bouton.setOnMouseExited(e ->
                bouton.setStyle(
                        "-fx-background-color: #FFD700; " +
                                "-fx-text-fill: #8B4513; " +
                                "-fx-font-size: 16px; " +
                                "-fx-font-weight: bold; " +
                                "-fx-border-radius: 10px; " +
                                "-fx-background-radius: 10px; " +
                                "-fx-border-color: #FFA500; " +
                                "-fx-border-width: 2px;"
                )
        );

        return bouton;
    }

    public Scene getScene() {
        return scene;
    }
}
