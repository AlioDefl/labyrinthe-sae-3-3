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
 * Vue du menu principal (état connecté avec profil sélectionné)
 */
public class MenuPrincipalConnecteVue {
    private Scene scene;
    private AppManager appManager;
    
    public MenuPrincipalConnecteVue(AppManager appManager) {
        this.appManager = appManager;
        creerInterface();
    }
    
    private void creerInterface() {
        VBox root = new VBox();
        root.setSpacing(20);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f0f0f0;");
        
        // Titre principal avec nom du joueur
        Label titre = new Label("Labyrinthe");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        titre.setTextFill(Color.DARKGRAY);
        
        // Informations du joueur connecté
        Label joueurLabel = new Label("Connecté en tant que : " + appManager.getJoueurActuel().getNom());
        joueurLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        joueurLabel.setTextFill(Color.BLUE);
        
        Label scoreLabel = new Label("Score : " + appManager.getJoueurActuel().getScore());
        scoreLabel.setFont(Font.font("Arial", 14));
        scoreLabel.setTextFill(Color.DARKGRAY);
        
        // Boutons du menu
        Button jouerButton = creerBouton("Jouer", 200, 50);
        Button reglagesButton = creerBouton("Réglages", 200, 50);
        Button profilButton = creerBouton("Profil", 200, 50);
        
        // Actions des boutons
        jouerButton.setOnAction(e -> appManager.afficherSelectionMode());
        reglagesButton.setOnAction(e -> System.out.println("Réglages - À implémenter"));
        profilButton.setOnAction(e -> {
            if (appManager.getJoueurActuel() != null) {
                appManager.afficherProfilDetaille(appManager.getJoueurActuel());
            } else {
                appManager.afficherSelectionProfils();
            }
        });
        
        // Bouton de déconnexion
        Button deconnecterButton = creerBouton("Se déconnecter", 200, 50);
        deconnecterButton.setOnAction(e -> {
            appManager.deconnecterJoueur();
            appManager.afficherMenuPrincipal();
        });
        
        root.getChildren().addAll(titre, joueurLabel, scoreLabel, jouerButton, reglagesButton, profilButton, deconnecterButton);
        
        this.scene = new Scene(root, appManager.getWindowWidth(), appManager.getWindowHeight());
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
