package fr.univlille.iut.SAE.labyrinthe.vue;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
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

        // Label affichant le joueur actuel (même si c'est un invité)
        Label connectedAsLabel = new Label("Connecté en tant que : " + appManager.getJoueurActuel().getNom());
        connectedAsLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        connectedAsLabel.setTextFill(Color.web("#8B4513")); // Marron

        // Titre principal - Style Bob l'Éponge

        //ON met une image pour le titre
        Image Timage = new Image(getClass().getResourceAsStream("/images/textemenu.png"));
        ImageView view = new ImageView(Timage) ;
        view.setFitWidth(500);
        view.setPreserveRatio(true);


        /*Label titre = new Label("Labyrinthe");
        titre.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, 80)); // Police amusante et plus grande
        titre.setTextFill(Color.web("#FFD700")); // Jaune vif de Bob l'Éponge
        titre.setStyle("-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 10, 0, 0, 2);"); // Ombre pour plus de relief
        */
        // Boutons du menu
        Button jouerButton = creerBouton("Jouer", 400, 50);
        Button seConnecterButton = creerBouton("Se connecter / Créer nouveau profil", 400, 50);
        Button quitterButton = creerBouton("Quitter", 400, 50);

        // Actions des boutons
        jouerButton.setOnAction(e -> appManager.afficherSelectionMode());
        seConnecterButton.setOnAction(e -> appManager.afficherSelectionProfils());
        quitterButton.setOnAction(e -> appManager.quitterApplication());

        // Ajouter tous les éléments au VBox
        root.getChildren().addAll(view, jouerButton, seConnecterButton, quitterButton, connectedAsLabel);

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
                "-fx-background-color: #f8ec62; " +
                        "-fx-text-fill: #8B4513; " +
                        "-fx-font-size: 18px; " +
                        "-fx-font-weight: bold; " +
                        "-fx-border-radius: 10px; " +
                        "-fx-background-radius: 10px; " +
                        "-fx-border-color: #FFA500; " +
                        "-fx-border-width: 3px;"
        );

        // Effet de survol : couleur orange vif
        bouton.setOnMouseEntered(e ->
                bouton.setStyle(
                        "-fx-background-color: #f8ec62; " +
                                "-fx-text-fill: #8B4513; " +
                                "-fx-font-size: 18px; " +
                                "-fx-font-weight: bold; " +
                                "-fx-border-radius: 10px; " +
                                "-fx-background-radius: 10px; " +
                                "-fx-border-color: #FF8C00; " +
                                "-fx-border-width: 3px;"
                )
        );

        bouton.setOnMouseExited(e ->
                bouton.setStyle(
                        "-fx-background-color: #FFD700; " +
                                "-fx-text-fill: #8B4513; " +
                                "-fx-font-size: 18px; " +
                                "-fx-font-weight: bold; " +
                                "-fx-border-radius: 10px; " +
                                "-fx-background-radius: 10px; " +
                                "-fx-border-color: #FFA500; " +
                                "-fx-border-width: 3px;"
                )
        );

        return bouton;
    }

    public Scene getScene() {
        return scene;
    }
}
