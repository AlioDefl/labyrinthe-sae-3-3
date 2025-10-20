package fr.univlille.iut.SAE.labyrinthe.vue;

import fr.univlille.iut.SAE.labyrinthe.modele.LabyrintheModele;
import fr.univlille.iut.SAE.labyrinthe.modele.Difficulte;
import fr.univlille.iut.SAE.labyrinthe.modele.SauvegardePartie;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.util.List;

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
        
        // Vérifier si un joueur est connecté
        if (appManager.getJoueurActuel() == null) {
            // Pas de joueur connecté
            Label messageLabel = new Label("Vous devez être connecté pour charger une partie");
            messageLabel.setFont(Font.font("Arial", 16));
            messageLabel.setTextFill(Color.RED);
            
            Button retourButton = creerBouton("Retour", 150, 40);
            retourButton.setOnAction(e -> appManager.afficherSelectionMode());
            
            root.getChildren().addAll(titre, messageLabel, retourButton);
        } else {
            // Joueur connecté - afficher les sauvegardes disponibles
            String nomJoueur = appManager.getJoueurActuel().getNom();
            List<SauvegardePartie> sauvegardes = SauvegardePartie.listerSauvegardes(nomJoueur);
            
            if (sauvegardes.isEmpty()) {
                // Aucune sauvegarde
                Label messageLabel = new Label("Aucune partie sauvegardée pour " + nomJoueur);
                messageLabel.setFont(Font.font("Arial", 16));
                messageLabel.setTextFill(Color.DARKGRAY);
                
                Button retourButton = creerBouton("Retour", 150, 40);
                retourButton.setOnAction(e -> {
                    if (appManager.getJoueurActuel() != null) {
                        appManager.afficherModeProgression();
                    } else {
                        appManager.afficherModeLibre();
                    }
                });
                
                root.getChildren().addAll(titre, messageLabel, retourButton);
            } else {
                // Afficher les sauvegardes disponibles
                VBox sauvegardesContainer = new VBox();
                sauvegardesContainer.setSpacing(10);
                sauvegardesContainer.setAlignment(Pos.CENTER);
                
                for (SauvegardePartie sauvegarde : sauvegardes) {
                    // Vérifier si la difficulté est débloquée
                    if (appManager.getJoueurActuel().estDifficulteDebloquee(sauvegarde.getDifficulte())) {
                        Button sauvegardeButton = creerBoutonSauvegarde(sauvegarde);
                        sauvegardesContainer.getChildren().add(sauvegardeButton);
                    }
                }
                
                if (sauvegardesContainer.getChildren().isEmpty()) {
                    Label messageLabel = new Label("Aucune partie débloquée pour " + nomJoueur);
                    messageLabel.setFont(Font.font("Arial", 16));
                    messageLabel.setTextFill(Color.DARKGRAY);
                    sauvegardesContainer.getChildren().add(messageLabel);
                }
                
                // Bouton retour
                Button retourButton = creerBouton("Retour", 150, 40);
                retourButton.setOnAction(e -> {
                    if (appManager.getJoueurActuel() != null) {
                        appManager.afficherModeProgression();
                    } else {
                        appManager.afficherModeLibre();
                    }
                });
                
                root.getChildren().addAll(titre, sauvegardesContainer, retourButton);
            }
        }
        
        this.scene = new Scene(root, appManager.getWindowWidth(), appManager.getWindowHeight());
    }
    
    /**
     * Charge une partie depuis une sauvegarde
     */
    private void chargerPartie(SauvegardePartie sauvegarde) {
        // Restaurer le joueur avec ses données de sauvegarde
        appManager.connecterJoueur(sauvegarde.restaurerJoueur());
        
        // Réinitialiser les observateurs du labyrinthe
        sauvegarde.getLabyrinthe().reinitialiserObservateurs();
        
        // Charger le labyrinthe sauvegardé
        appManager.afficherJeu(sauvegarde.getLabyrinthe(), sauvegarde.getDifficulte());
    }
    
    /**
     * Crée un bouton pour une sauvegarde
     */
    private Button creerBoutonSauvegarde(SauvegardePartie sauvegarde) {
        String texte = "Partie " + sauvegarde.getDifficulte().name().toLowerCase() + 
                      " - Score: " + sauvegarde.getScore();
        Button bouton = new Button(texte);
        bouton.setPrefSize(300, 50);
        bouton.setStyle(
            "-fx-background-color: #e0e0e0; " +
            "-fx-text-fill: #333333; " +
            "-fx-font-size: 14px; " +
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
                "-fx-font-size: 14px; " +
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
                "-fx-font-size: 14px; " +
                "-fx-font-weight: bold; " +
                "-fx-border-radius: 5px; " +
                "-fx-background-radius: 5px; " +
                "-fx-border-color: #cccccc; " +
                "-fx-border-width: 1px;"
            )
        );
        
        // Action du bouton
        bouton.setOnAction(e -> chargerPartie(sauvegarde));
        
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
