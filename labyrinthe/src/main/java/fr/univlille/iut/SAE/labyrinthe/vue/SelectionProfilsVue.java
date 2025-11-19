package fr.univlille.iut.SAE.labyrinthe.vue;

import fr.univlille.iut.SAE.labyrinthe.modele.Joueur;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import fr.univlille.iut.SAE.labyrinthe.modele.SauvegardeManager;


import java.util.List;

/**
 * Vue permettant à l'utilisateur de sélectionner un profil parmi les joueurs existants.
 * <p>
 * Cette classe affiche la liste des profils disponibles sous forme de boutons,
 * ainsi que des boutons pour créer un nouveau profil ou quitter la sélection.
 * </p>
 */
public class SelectionProfilsVue {
    private Scene scene;
    private AppManager appManager;

    /**
     * Constructeur qui initialise et crée l'interface de sélection des profils.
     *
     * @param appManager le gestionnaire principal de l'application
     */
    public SelectionProfilsVue(AppManager appManager) {
        this.appManager = appManager;
        creerInterface();
    }

    /**
     * Crée l'interface graphique de la vue.
     * Affiche le titre, la liste des profils, et les boutons d'action.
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
        Label titre = new Label("Sélection du profil");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        titre.setTextFill(Color.web("#FF1493"));
        root.getChildren().add(titre);

        // Récupérer la liste des joueurs
        List<Joueur> joueurs = appManager.getJoueurs();

        // Créer un bouton pour chaque joueur
        VBox boutonsJoueurs = new VBox();
        boutonsJoueurs.setSpacing(15);
        boutonsJoueurs.setAlignment(Pos.CENTER);

        for (Joueur joueur : joueurs) {
            // NOUVEAU : Ajouter un indicateur si le joueur a une sauvegarde
            String texte = joueur.getNom();
            if (SauvegardeManager.hasSave(joueur.getNom())) {
                texte += " 💾"; // Indicateur de sauvegarde
            }

            Button boutonJoueur = creerBouton(texte, 250, 50);

            // IMPORTANT : Clic sur le joueur → connexion automatique
            boutonJoueur.setOnAction(e -> {
                // Connecter le joueur
                appManager.setJoueurActuel(joueur);

                // Si le joueur a une sauvegarde, la charger
                if (SauvegardeManager.hasSave(joueur.getNom())) {
                    appManager.chargerPartie(joueur.getNom());
                }

                // Afficher le menu principal du joueur connecté
                appManager.afficherMenuPrincipalConnecte();
            });

            boutonsJoueurs.getChildren().add(boutonJoueur);
        }

        root.getChildren().add(boutonsJoueurs);

        // Bouton "Nouveau profil"
        Button nouveauProfilButton = creerBouton("Créer un nouveau profil", 250, 50);
        nouveauProfilButton.setOnAction(e -> {
            appManager.afficherNouveauProfil();
        });

        // Bouton "Retour"
        Button retourButton = creerBouton("Retour", 250, 50);
        retourButton.setOnAction(e -> {
            appManager.afficherMenuPrincipal();
        });

        root.getChildren().addAll(nouveauProfilButton, retourButton);

        // Création de la scène
        scene = new Scene(root, appManager.getWindowWidth(), appManager.getWindowHeight());
    }

    /**
     * Crée un bouton représentant un profil.
     *
     * @param texte   le texte affiché sur le bouton (nom du joueur)
     * @param largeur la largeur préférée du bouton
     * @param hauteur la hauteur préférée du bouton
     * @return le bouton stylisé pour un profil
     */
    private Button creerBoutonProfil(String texte, double largeur, double hauteur) {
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

    /**
     * Crée un bouton stylisé générique selon les maquettes.
     *
     * @param texte   le texte affiché sur le bouton
     * @param largeur la largeur préférée du bouton
     * @param hauteur la hauteur préférée du bouton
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

    /**
     * Retourne la scène principale de cette vue.
     *
     * @return la scène contenant l'interface de sélection des profils
     */
    public Scene getScene() {
        return scene;
    }
}
