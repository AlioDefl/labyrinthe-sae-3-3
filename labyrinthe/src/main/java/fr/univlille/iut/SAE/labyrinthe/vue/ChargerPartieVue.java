package fr.univlille.iut.SAE.labyrinthe.vue;

import fr.univlille.iut.SAE.labyrinthe.modele.LabyrintheModele;
import fr.univlille.iut.SAE.labyrinthe.modele.Difficulte;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/**
 * Vue de chargement d'une partie
 */
public class ChargerPartieVue {
    private Scene scene;
    private AppManager appManager;
    
    public ChargerPartieVue(AppManager appManager) {
        this.appManager = appManager;
        creerInterface();
    }
    
    private void creerInterface() {
        VBox root = new VBox();
        root.setSpacing(20);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f0f0f0;");
        
        // Titre
        Label titre = new Label("Charger une partie");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        titre.setTextFill(Color.DARKGRAY);
        
        // Boutons de difficulté
        VBox difficultesContainer = new VBox();
        difficultesContainer.setSpacing(10);
        difficultesContainer.setAlignment(Pos.CENTER);
        
        Button facileButton = creerBoutonDifficulte("Partie facile", 200, 50);
        Button moyenButton = creerBoutonDifficulte("Partie moyen", 200, 50);
        Button difficileButton = creerBoutonDifficulte("Partie difficile", 200, 50);
        
        // Actions des boutons
        facileButton.setOnAction(e -> chargerPartie(Difficulte.FACILE));
        moyenButton.setOnAction(e -> chargerPartie(Difficulte.MOYEN));
        difficileButton.setOnAction(e -> chargerPartie(Difficulte.DIFFICILE));
        
        difficultesContainer.getChildren().addAll(facileButton, moyenButton, difficileButton);
        
        // Bouton retour
        Button quitterButton = creerBouton("Quitter", 150, 40);
        quitterButton.setOnAction(e -> {
            // Retourner au mode précédent
            if (appManager.getJoueurActuel() != null) {
                appManager.afficherModeProgression();
            } else {
                appManager.afficherModeLibre();
            }
        });
        
        root.getChildren().addAll(titre, difficultesContainer, quitterButton);
        
        this.scene = new Scene(root, appManager.getWindowWidth(), appManager.getWindowHeight());
    }
    
    /**
     * Charge une partie avec la difficulté spécifiée
     */
    private void chargerPartie(Difficulte difficulte) {
        // Pour l'instant, on crée un labyrinthe par défaut
        // Dans une vraie implémentation, on chargerait depuis un fichier
        LabyrintheModele labyrinthe = new LabyrintheModele(10, 10, 20);
        appManager.afficherJeu(labyrinthe, difficulte);
    }
    
    /**
     * Crée un bouton de difficulté
     */
    private Button creerBoutonDifficulte(String texte, double largeur, double hauteur) {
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
