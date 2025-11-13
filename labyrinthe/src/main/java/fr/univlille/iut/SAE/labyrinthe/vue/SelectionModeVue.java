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
 * Classe représentant la vue de sélection du mode de jeu.
 * Permet à l'utilisateur de choisir entre le Mode Libre et le Mode Progression.
 * Affiche également un bouton de retour vers le menu principal ou le menu connecté selon l'état du joueur.
 */
public class SelectionModeVue {
    /** La scène JavaFX contenant l'interface */
    private Scene scene;

    /** Gestionnaire principal de l'application */
    private AppManager appManager;

    /**
     * Constructeur qui initialise la vue.
     *
     * @param appManager le gestionnaire principal de l'application
     */
    public SelectionModeVue(AppManager appManager) {
        this.appManager = appManager;
        creerInterface();
    }

    /**
     * Crée l'interface utilisateur avec les options de mode de jeu
     * et le bouton de retour.
     */
    private void creerInterface() {
        VBox root = new VBox();
        root.setSpacing(30);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f0f0f0;");

        // titre
        Label titre = new Label("Choisissez votre mode de jeu");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        titre.setTextFill(Color.DARKGRAY);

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

    /**
     * Crée un conteneur pour un mode de jeu contenant un titre et une description.
     *
     * @param titre le titre du mode de jeu
     * @param description la description du mode de jeu
     * @return le VBox contenant le titre et la description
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
     * Crée un bouton stylisé selon les maquettes avec effet de survol.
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
