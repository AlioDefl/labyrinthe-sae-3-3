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
 * Classe représentant la vue de création d'un nouveau profil joueur.
 * Permet à l'utilisateur de saisir un nom, vérifier sa validité et créer un nouveau joueur.
 * Affiche également des messages d'erreur si le nom est vide ou déjà existant.
 */
public class NouveauProfilVue {
    /** La scène JavaFX contenant l'interface */
    private Scene scene;

    /** Gestionnaire principal de l'application */
    private AppManager appManager;

    /** Champ de saisie pour le nom du joueur */
    private TextField nomField;

    /** Label affichant les messages d'erreur */
    private Label erreurLabel;

    /**
     * Constructeur qui initialise la vue et crée l'interface.
     *
     * @param appManager le gestionnaire principal de l'application
     */
    public NouveauProfilVue(AppManager appManager) {
        this.appManager = appManager;
        creerInterface();
    }

    /**
     * Crée l'interface utilisateur avec les champs de saisie, labels et boutons.
     */
    private void creerInterface() {
        VBox root = new VBox();
        root.setSpacing(20);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f0f0f0;");

        // titre
        Label titre = new Label("Nouveau Profil");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        titre.setTextFill(Color.DARKGRAY);

        // champ de saisie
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

        // boutons
        Button creerButton = creerBouton("Créer le profil", 200, 50);
        Button retourButton = creerBouton("Retour", 200, 50);

        // actions des boutons
        creerButton.setOnAction(e -> creerProfil());
        retourButton.setOnAction(e -> appManager.afficherSelectionProfils());

        root.getChildren().addAll(titre, saisieContainer, creerButton, retourButton);

        this.scene = new Scene(root, appManager.getWindowWidth(), appManager.getWindowHeight());
    }

    /**
     * Crée un nouveau profil joueur si le nom saisi est valide.
     * Vérifie que le champ n'est pas vide et que le nom n'existe pas déjà.
     * Ajoute le joueur au gestionnaire et le connecte.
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
     * Crée un bouton stylisé selon les maquettes.
     *
     * @param texte le texte du bouton
     * @param largeur la largeur du bouton
     * @param hauteur la hauteur du bouton
     * @return le bouton stylisé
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

    /**
     * Retourne la scène de la vue.
     *
     * @return la scène JavaFX
     */
    public Scene getScene() {
        return scene;
    }
}
