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
 * Vue de nouvelle partie
 */
public class NouvellePartieVue {
    private Scene scene;
    private AppManager appManager;
    
    public NouvellePartieVue(AppManager appManager) {
        this.appManager = appManager;
        creerInterface();
    }
    
    private void creerInterface() {
        VBox root = new VBox();
        root.setSpacing(20);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f0f0f0;");
        
        // Titre
        Label titre = new Label("Nouvelle partie");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        titre.setTextFill(Color.DARKGRAY);
        
        // Boutons de difficulté (seulement ceux débloqués)
        VBox difficultesContainer = new VBox();
        difficultesContainer.setSpacing(10);
        difficultesContainer.setAlignment(Pos.CENTER);
        
        // Vérifier quelles difficultés sont débloquées
        if (appManager.getJoueurActuel() != null) {
            if (appManager.getJoueurActuel().estDifficulteDebloquee(Difficulte.FACILE)) {
                Button facileButton = creerBoutonDifficulte("Facile", 200, 50);
                facileButton.setOnAction(e -> creerNouvellePartie(Difficulte.FACILE));
                difficultesContainer.getChildren().add(facileButton);
            }
            
            if (appManager.getJoueurActuel().estDifficulteDebloquee(Difficulte.MOYEN)) {
                Button moyenButton = creerBoutonDifficulte("Moyen", 200, 50);
                moyenButton.setOnAction(e -> creerNouvellePartie(Difficulte.MOYEN));
                difficultesContainer.getChildren().add(moyenButton);
            }
            
            if (appManager.getJoueurActuel().estDifficulteDebloquee(Difficulte.DIFFICILE)) {
                Button difficileButton = creerBoutonDifficulte("Difficile", 200, 50);
                difficileButton.setOnAction(e -> creerNouvellePartie(Difficulte.DIFFICILE));
                difficultesContainer.getChildren().add(difficileButton);
            }
        } else {
            // Si pas de joueur connecté, afficher seulement facile
            Button facileButton = creerBoutonDifficulte("Facile", 200, 50);
            facileButton.setOnAction(e -> creerNouvellePartie(Difficulte.FACILE));
            difficultesContainer.getChildren().add(facileButton);
        }
        
        // Bouton retour
        Button quitterButton = creerBouton("Quitter", 150, 40);
        quitterButton.setOnAction(e -> appManager.afficherModeProgression());
        
        root.getChildren().addAll(titre, difficultesContainer, quitterButton);
        
        this.scene = new Scene(root, appManager.getWindowWidth(), appManager.getWindowHeight());
    }
    
    /**
     * Crée une nouvelle partie avec la difficulté spécifiée
     */
    private void creerNouvellePartie(Difficulte difficulte) {
        // Créer un labyrinthe selon la difficulté
        int taille;
        int coupsMax;
        
        switch (difficulte) {
            case FACILE:
                taille = 8;
                coupsMax = 30;
                break;
            case MOYEN:
                taille = 12;
                coupsMax = 25;
                break;
            case DIFFICILE:
                taille = 16;
                coupsMax = 20;
                break;
            default:
                taille = 10;
                coupsMax = 25;
        }
        
        LabyrintheModele labyrinthe = new LabyrintheModele(taille, taille, coupsMax);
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
