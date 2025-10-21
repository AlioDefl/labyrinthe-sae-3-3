package fr.univlille.iut.SAE.labyrinthe.vue;

import fr.univlille.iut.SAE.labyrinthe.modele.Joueur;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/**
 * Vue de création d'un nouveau profil
 */
public class NouveauProfilVue {
    private Scene scene;
    private AppManager appManager;
    private TextField nomField;
    private Label erreurLabel;
    
    public NouveauProfilVue(AppManager appManager) {
        this.appManager = appManager;
        creerInterface();
    }
    
    private void creerInterface() {
        VBox root = new VBox();
        root.setSpacing(20);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f0f0f0;");
        
        // Titre
        Label titre = new Label("Nouveau Profil");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        titre.setTextFill(Color.DARKGRAY);
        
        // Champ de saisie
        VBox saisieContainer = new VBox();
        saisieContainer.setSpacing(10);
        saisieContainer.setAlignment(Pos.CENTER);
        
        Label nomLabel = new Label("Nom du joueur :");
        nomLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        nomLabel.setTextFill(Color.DARKGRAY);
        
        nomField = new TextField();
        nomField.setPromptText("Entrez votre nom");
        nomField.setPrefSize(200, 35);
        nomField.setStyle(
            "-fx-font-size: 14px; " +
            "-fx-border-radius: 5px; " +
            "-fx-background-radius: 5px; " +
            "-fx-border-color: #cccccc; " +
            "-fx-border-width: 1px; " +
            "-fx-padding: 5px;"
        );
        
        erreurLabel = new Label();
        erreurLabel.setFont(Font.font("Arial", 14));
        erreurLabel.setTextFill(Color.RED);
        
        saisieContainer.getChildren().addAll(nomLabel, nomField, erreurLabel);
        
        // Boutons
        Button creerButton = creerBouton("Créer le profil", 200, 50);
        Button retourButton = creerBouton("Retour", 200, 50);
        
        // Actions des boutons
        creerButton.setOnAction(e -> creerProfil());
        retourButton.setOnAction(e -> appManager.afficherSelectionProfils());
        
        root.getChildren().addAll(titre, saisieContainer, creerButton, retourButton);
        
        this.scene = new Scene(root, appManager.getWindowWidth(), appManager.getWindowHeight());
    }
    
    /**
     * Crée un nouveau profil
     */
    private void creerProfil() {
        String nom = nomField.getText().trim();
        
        if (nom.isEmpty()) {
            erreurLabel.setText("Veuillez entrer un nom");
            return;
        }
        
        // Vérifier si le nom existe déjà
        for (Joueur joueur : appManager.getJoueurs()) {
            if (joueur.getNom().equalsIgnoreCase(nom)) {
                erreurLabel.setText("Ce nom existe déjà");
                return;
            }
        }
        
        // Créer le nouveau joueur
        Joueur nouveauJoueur = new Joueur(nom, 0, 0);
        appManager.ajouterJoueur(nouveauJoueur);
        
        // Connecter le joueur
        appManager.connecterJoueur(nouveauJoueur);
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