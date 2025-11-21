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

public class MenuPrincipalVue {
    private Scene scene;
    private AppManager appManager;

    public MenuPrincipalVue(AppManager appManager) {
        this.appManager = appManager;
        creerInterface();
    }

    private void creerInterface() {
        VBox root = new VBox();
        root.setSpacing(20);
        root.setAlignment(Pos.CENTER);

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

        Label connectedAsLabel = new Label("Connecté en tant que : " + appManager.getJoueurActuel().getNom());
        connectedAsLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        connectedAsLabel.setTextFill(Color.web("#8B4513"));
        Image Timage = new Image(getClass().getResourceAsStream("/images/textemenu.png"));
        ImageView view = new ImageView(Timage);
        view.setFitWidth(500);
        view.setPreserveRatio(true);

        Button jouerButton = creerBouton("Jouer", 400, 50);
        Button seConnecterButton = creerBouton("Se connecter / Créer nouveau profil", 400, 50);
        Button quitterButton = creerBouton("Quitter", 400, 50);

        jouerButton.setOnAction(e -> appManager.afficherSelectionMode());
        seConnecterButton.setOnAction(e -> appManager.afficherSelectionProfils());
        quitterButton.setOnAction(e -> appManager.quitterApplication());

        root.getChildren().addAll(view, jouerButton, seConnecterButton, quitterButton, connectedAsLabel);

        this.scene = new Scene(root, appManager.getWindowWidth(), appManager.getWindowHeight());
    }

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
                        "-fx-border-width: 3px;");

        bouton.setOnMouseEntered(e -> bouton.setStyle(
                "-fx-background-color: #f8ec62; " +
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
