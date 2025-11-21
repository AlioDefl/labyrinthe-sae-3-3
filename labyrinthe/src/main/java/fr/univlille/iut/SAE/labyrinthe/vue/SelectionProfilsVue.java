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

public class SelectionProfilsVue {
    private Scene scene;
    private AppManager appManager;

    
    public SelectionProfilsVue(AppManager appManager) {
        this.appManager = appManager;
        creerInterface();
    }

    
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
