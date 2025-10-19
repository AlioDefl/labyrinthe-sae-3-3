package fr.univlille.iut.SAE.labyrinthe.vue;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/**
 * Vue de sélection du mode de jeu
 */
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
        root.setStyle("-fx-background-color: #f0f0f0;");
        
        // Titre
        Label titre = new Label("Choisissez votre mode de jeu");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        titre.setTextFill(Color.DARKGRAY);
        
        // Container pour les deux modes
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
        
        // Bouton retour
        Button retourButton = creerBouton("Retour", 150, 40);
        retourButton.setOnAction(e -> {
            if (appManager.getJoueurActuel() != null) {
                appManager.afficherMenuPrincipalConnecte();
            } else {
                appManager.afficherMenuPrincipal();
            }
        });
        
        root.getChildren().addAll(titre, modesContainer, retourButton);
        
        this.scene = new Scene(root, appManager.getWindowWidth(), appManager.getWindowHeight());
    }
    
    /**
     * Crée un container pour un mode de jeu
     */
    private VBox creerModeContainer(String titre, String description) {
        VBox container = new VBox();
        container.setSpacing(15);
        container.setAlignment(Pos.CENTER);
        
        Label titreLabel = new Label(titre);
        titreLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        titreLabel.setTextFill(Color.DARKGRAY);
        
        Label descLabel = new Label(description);
        descLabel.setFont(Font.font("Arial", 12));
        descLabel.setTextFill(Color.GRAY);
        descLabel.setWrapText(true);
        descLabel.setMaxWidth(200);
        
        container.getChildren().addAll(titreLabel, descLabel);
        
        return container;
    }
    
    /**
     * Crée un bouton stylisé selon les maquettes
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
