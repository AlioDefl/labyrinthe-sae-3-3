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
 * Vue du menu principal lorsqu'un joueur est connecté et qu'un profil est
 * sélectionné.
 * <p>
 * Affiche le nom et le score du joueur, ainsi que les boutons pour accéder au
 * jeu, au profil ou se déconnecter.
 * </p>
 */
public class MenuPrincipalConnecteVue {
    private Scene scene; // scène principale de la vue
    private AppManager appManager; // référence au gestionnaire principal

    /**
     * Constructeur.
     * 
     * @param appManager gestionnaire principal
     */
    public MenuPrincipalConnecteVue(AppManager appManager) {
        this.appManager = appManager;
        creerInterface();
    }

    /**
     * Crée l'interface graphique du menu principal connecté.
     */
    private void creerInterface() {
        VBox root = new VBox(); // container vertical
        root.setSpacing(20); // espacement entre les éléments
        root.setAlignment(Pos.CENTER); // centrer les éléments

        // Charger l'image d'arrière-plan
        try {
            Image bgImage = new Image(getClass().getResourceAsStream("/images/arriere-plan1.jpg"));
            BackgroundSize bgSize = new BackgroundSize(BackgroundSize.AUTO, BackgroundSize.AUTO, false, false, false,
                    true);
            BackgroundImage backgroundImage = new BackgroundImage(bgImage, BackgroundRepeat.NO_REPEAT,
                    BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER, bgSize);
            root.setBackground(new Background(backgroundImage));
        } catch (Exception e) {
            root.setStyle("-fx-background-color: #87CEEB;");
            e.printStackTrace();
        }

        // Titre principal - Style Bob l'Éponge
        Label titre = new Label("Labyrinthe");
        titre.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, 80)); // Police amusante et plus grande
        titre.setTextFill(Color.web("#FFD700")); // Jaune vif de Bob l'Éponge
        titre.setStyle("-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 10, 0, 0, 2);"); // Ombre pour plus de
                                                                                                 // relief

        // Informations du joueur connecté
        Label joueurLabel = new Label("Connecté en tant que : " + appManager.getJoueurActuel().getNom());
        joueurLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        joueurLabel.setTextFill(Color.web("#8B4513")); // Marron

        Label scoreLabel = new Label("Score : " + appManager.getJoueurActuel().getScore());
        scoreLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        scoreLabel.setTextFill(Color.web("#000080")); // Bleu marine

        // Boutons du menu
        Button jouerButton = creerBouton("Jouer", 200, 50);
        Button profilButton = creerBouton("Profil", 200, 50);

        // Actions des boutons
        jouerButton.setOnAction(e -> appManager.afficherSelectionMode());

        profilButton.setOnAction(e -> {
            if (appManager.getJoueurActuel() != null) {
                // Affiche le profil détaillé du joueur
                appManager.afficherProfilDetaille(appManager.getJoueurActuel());
            } else {
                // Si pas de joueur sélectionné, affiche la sélection de profils
                appManager.afficherSelectionProfils();
            }
        });

        // Bouton Paramètres Audio
        Button parametresButton = creerBouton("⚙ Paramètres Audio", 200, 50);
        parametresButton.setOnAction(e -> new ParametresAudioVue());

        // Bouton de déconnexion
        Button deconnecterButton = creerBouton("Se déconnecter", 200, 50);
        deconnecterButton.setOnAction(e -> {
            appManager.deconnecterJoueur();
            appManager.afficherMenuPrincipal();
        });

        // Ajouter tous les éléments à la VBox principale
        root.getChildren().addAll(titre, joueurLabel, scoreLabel, jouerButton, profilButton, parametresButton, deconnecterButton);

        // Créer la scène principale avec les dimensions de la fenêtre
        this.scene = new Scene(root, appManager.getWindowWidth(), appManager.getWindowHeight());
    }

    /**
     * Crée un bouton stylisé avec effet de survol.
     * 
     * @param texte   texte affiché sur le bouton
     * @param largeur largeur du bouton
     * @param hauteur hauteur du bouton
     * @return bouton stylisé
     */
    private Button creerBouton(String texte, double largeur, double hauteur) {
        Button bouton = new Button(texte);
        bouton.setPrefSize(largeur, hauteur);
        bouton.setStyle(
                "-fx-background-color: #FFD700; " +
                        "-fx-text-fill: #8B4513; " +
                        "-fx-font-size: 18px; " +
                        "-fx-font-weight: bold; " +
                        "-fx-border-radius: 10px; " +
                        "-fx-background-radius: 10px; " +
                        "-fx-border-color: #FFA500; " +
                        "-fx-border-width: 3px;");

        // Effet survol : couleur orange
        bouton.setOnMouseEntered(e -> bouton.setStyle(
                "-fx-background-color: #FFA500; " +
                        "-fx-text-fill: #8B4513; " +
                        "-fx-font-size: 18px; " +
                        "-fx-font-weight: bold; " +
                        "-fx-border-radius: 10px; " +
                        "-fx-background-radius: 10px; " +
                        "-fx-border-color: #FF8C00; " +
                        "-fx-border-width: 3px;"));

        bouton.setOnMouseExited(e -> bouton.setStyle(
                "-fx-background-color: #FFD700; " +
                        "-fx-text-fill: #8B4513; " +
                        "-fx-font-size: 18px; " +
                        "-fx-font-weight: bold; " +
                        "-fx-border-radius: 10px; " +
                        "-fx-background-radius: 10px; " +
                        "-fx-border-color: #FFA500; " +
                        "-fx-border-width: 3px;"));

        return bouton;
    }

    public Scene getScene() {
        return scene;
    }
}
