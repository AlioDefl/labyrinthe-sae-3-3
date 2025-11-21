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

public class SelectionModeVue {
    
    private Scene scene;

    
    private AppManager appManager;

    
    public SelectionModeVue(AppManager appManager) {
        this.appManager = appManager;
        creerInterface();
    }

    
    private void creerInterface() {
        VBox root = new VBox();
        root.setSpacing(30);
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

        // titre
        Label titre = new Label("Choisissez votre mode de jeu");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        titre.setTextFill(Color.web("#FF1493")); // Rose Patrick

        // container pour les deux modes
        HBox modesContainer = new HBox();
        modesContainer.setSpacing(50);
        modesContainer.setAlignment(Pos.CENTER);

        // Mode Libre
        VBox modeLibreContainer = creerModeContainer("Mode libre", "Jouez avec vos propres paramètres");
        Button modeLibreButton = creerBouton("Mode libre", 200, 60);
        modeLibreButton.setOnAction(e -> appManager.afficherModeLibre());
        modeLibreContainer.getChildren().add(modeLibreButton);

        // Mode Progression
        VBox modeProgressionContainer = creerModeContainer("Mode progression", "Suivez une progression structurée");
        Button modeProgressionButton = creerBouton("Mode progression", 200, 60);
        modeProgressionButton.setOnAction(e -> appManager.afficherModeProgression());
        modeProgressionContainer.getChildren().add(modeProgressionButton);

        modesContainer.getChildren().addAll(modeLibreContainer, modeProgressionContainer);

        // --- BOUTON BOUTIQUE ---
        Button boutiqueButton = creerBouton("Boutique", 200, 50);
        boutiqueButton.setOnAction(e -> appManager.afficherMenuBoutique());

        // bouton retour
        Button retourButton = creerBouton("Retour", 150, 40);
        retourButton.setOnAction(e -> {
            if (appManager.getJoueurActuel() != null) {
                appManager.afficherMenuPrincipalConnecte();
            } else {
                appManager.afficherMenuPrincipal();
            }
        });

        // Ajout de tous les éléments à la racine
        root.getChildren().addAll(titre, modesContainer, boutiqueButton, retourButton);

        this.scene = new Scene(root, appManager.getWindowWidth(), appManager.getWindowHeight());
    }

    
    private VBox creerModeContainer(String titre, String description) {
        VBox container = new VBox();
        container.setSpacing(15);
        container.setAlignment(Pos.CENTER);

        Label titreLabel = new Label(titre);
        titreLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        titreLabel.setTextFill(Color.web("#8B4513")); // Marron

        Label descLabel = new Label(description);
        descLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        descLabel.setTextFill(Color.web("#000080")); // Bleu marine
        descLabel.setWrapText(true);
        descLabel.setMaxWidth(200);

        container.getChildren().addAll(titreLabel, descLabel);

        return container;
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
                        "-fx-border-width: 3px;"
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
                                "-fx-border-width: 3px;"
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
                                "-fx-border-width: 3px;"
                )
        );

        return bouton;
    }

    
    public Scene getScene() {
        return scene;
    }
}
