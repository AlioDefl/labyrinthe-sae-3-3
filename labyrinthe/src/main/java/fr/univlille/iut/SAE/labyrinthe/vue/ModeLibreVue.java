package fr.univlille.iut.SAE.labyrinthe.vue;

import fr.univlille.iut.SAE.labyrinthe.modele.LabyrintheModele;
import fr.univlille.iut.SAE.labyrinthe.modele.ModeLibre;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
// --- DEBUT MODIF ---
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/**
 * Vue pour le mode libre avec paramètres personnalisables :
 * longueur, largeur, pourcentage de murs.
 */
public class ModeLibreVue {
    private Scene scene;
    private AppManager appManager;
    private TextField longueurField;
    private TextField largeurField;
    private Slider pourcentageSlider;
    private Label pourcentageLabel;
    private Button typeAleatoireButton;
    private Button typeParfaitButton;
    private VBox aleatoireSettings;
    private VBox parfaitSettings;
    private TextField distanceMinField;
    private String typeLabyrinthe = "aleatoire";

    /**
     * Constructeur.
     * @param appManager gestionnaire principal
     */
    public ModeLibreVue(AppManager appManager) {
        this.appManager = appManager;
        creerInterface();
        setTypeLabyrinthe("aleatoire");
    }

    /**
     * Crée l'interface graphique du mode libre.
     */
    private void creerInterface() {
        VBox root = new VBox();
        root.setSpacing(20);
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

        // Titre
        Label titre = new Label("Mode libre");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        titre.setTextFill(Color.web("#FF1493")); // Rose Patrick

        Label typeTitre = new Label("Choisissez le type de labyrinthe");
        typeTitre.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        typeTitre.setTextFill(Color.web("#8B4513")); // Marron

        HBox typeContainer = new HBox(10);
        typeContainer.setAlignment(Pos.CENTER);
        typeAleatoireButton = creerBoutonType("Aléatoire", 150);
        typeParfaitButton = creerBoutonType("Parfait", 150);
        typeContainer.getChildren().addAll(typeAleatoireButton, typeParfaitButton);

        typeAleatoireButton.setOnAction(e -> { setTypeLabyrinthe("aleatoire"); });
        typeParfaitButton.setOnAction(e -> { setTypeLabyrinthe("parfait"); });


        VBox tailleContainer = new VBox();
        tailleContainer.setSpacing(15);
        tailleContainer.setAlignment(Pos.CENTER);


        // --- Paramètre : longueur ---
        VBox longueurContainer = new VBox();
        longueurContainer.setSpacing(5);
        longueurContainer.setAlignment(Pos.CENTER);
        Label longueurLabel = new Label("Longueur :");
        longueurLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        longueurLabel.setTextFill(Color.web("#8B4513")); // Marron
        longueurField = new TextField();
        longueurField.setPromptText("XXX");
        longueurField.setPrefSize(180, 40);
        longueurField.setStyle(
                "-fx-font-size: 16px; " +
                        "-fx-border-radius: 8px; " +
                        "-fx-background-radius: 8px; " +
                        "-fx-border-color: #FFA500; " +
                        "-fx-border-width: 2px; " +
                        "-fx-padding: 8px; " +
                        "-fx-background-color: white;"
        );
        longueurContainer.getChildren().addAll(longueurLabel, longueurField);

        // --- Paramètre : largeur ---
        VBox largeurContainer = new VBox();
        largeurContainer.setSpacing(5);
        largeurContainer.setAlignment(Pos.CENTER);
        Label largeurLabel = new Label("Largeur :");
        largeurLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        largeurLabel.setTextFill(Color.web("#8B4513")); // Marron
        largeurField = new TextField();
        largeurField.setPromptText("XXX");
        largeurField.setPrefSize(180, 40);
        largeurField.setStyle(
                "-fx-font-size: 16px; " +
                        "-fx-border-radius: 8px; " +
                        "-fx-background-radius: 8px; " +
                        "-fx-border-color: #FFA500; " +
                        "-fx-border-width: 2px; " +
                        "-fx-padding: 8px; " +
                        "-fx-background-color: white;"
        );
        largeurContainer.getChildren().addAll(largeurLabel, largeurField);


        tailleContainer.getChildren().addAll(longueurContainer, largeurContainer);

        aleatoireSettings = new VBox(15);
        aleatoireSettings.setAlignment(Pos.CENTER);

        // Paramètre : pourcentage de murs (Transféré dans aleatoireSettings)
        VBox pourcentageContainer = new VBox();
        pourcentageContainer.setSpacing(5);
        pourcentageContainer.setAlignment(Pos.CENTER);
        Label pourcentageTitreLabel = new Label("Pourcentage de murs (Aléatoire) :");
        pourcentageTitreLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        pourcentageTitreLabel.setTextFill(Color.web("#8B4513")); // Marron
        pourcentageSlider = new Slider(50, 100, 75); // Valeur initiale modifiée à 75%
        pourcentageSlider.setShowTickLabels(true);
        pourcentageSlider.setShowTickMarks(true);
        pourcentageSlider.setMajorTickUnit(10);
        pourcentageSlider.setMinorTickCount(1);
        pourcentageSlider.setPrefWidth(200);
        pourcentageLabel = new Label("75%"); // Valeur initiale modifiée à 75%
        pourcentageLabel.setFont(Font.font("Arial", 14));
        pourcentageLabel.setTextFill(Color.DARKGRAY);

        // Mettre à jour le label quand le slider change
        pourcentageSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            int valeur = (int) Math.round(newVal.doubleValue());
            pourcentageLabel.setText(valeur + "%");
        });
        pourcentageContainer.getChildren().addAll(pourcentageTitreLabel, pourcentageSlider, pourcentageLabel);
        aleatoireSettings.getChildren().add(pourcentageContainer);


        parfaitSettings = new VBox(15);
        parfaitSettings.setAlignment(Pos.CENTER);

        VBox distanceContainer = new VBox(5);
        distanceContainer.setAlignment(Pos.CENTER);
        Label distanceLabel = new Label("Distance min Entrée/Sortie (Parfait) :");
        distanceLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        distanceLabel.setTextFill(Color.web("#8B4513")); // Marron
        distanceMinField = new TextField();
        distanceMinField.setPromptText("distance min");
        distanceMinField.setPrefSize(180, 40);
        distanceMinField.setStyle(
                "-fx-font-size: 16px; " +
                        "-fx-border-radius: 8px; " +
                        "-fx-background-radius: 8px; " +
                        "-fx-border-color: #FFA500; " +
                        "-fx-border-width: 2px; " +
                        "-fx-padding: 8px; " +
                        "-fx-background-color: white;"
        );
        parfaitSettings.getChildren().add(distanceContainer);
        distanceContainer.getChildren().addAll(distanceLabel, distanceMinField);


        // --- Boutons ---
        Button jouerButton = creerBouton("Jouer", 200, 50);
        Button quitterButton = creerBouton("Quitter", 200, 50);

        // Actions des boutons
        jouerButton.setOnAction(e -> {
            try {
                int longueur = Integer.parseInt(longueurField.getText().trim());
                int largeur = Integer.parseInt(largeurField.getText().trim());
                int pourcentage = (int) Math.round(pourcentageSlider.getValue());
                int distanceMin = "parfait".equals(typeLabyrinthe) ? Integer.parseInt(distanceMinField.getText().trim()) : 0;

                lancerModeLibre(longueur, largeur, pourcentage, typeLabyrinthe, distanceMin);

            } catch (NumberFormatException ex) {
                System.out.println("Veuillez entrer des nombres valides pour la taille et les paramètres spécifiques.");
            }
        });
        quitterButton.setOnAction(e -> appManager.afficherSelectionMode());

        root.getChildren().addAll(titre, typeTitre, typeContainer, tailleContainer, aleatoireSettings, parfaitSettings, jouerButton, quitterButton);

        this.scene = new Scene(root, appManager.getWindowWidth(), appManager.getWindowHeight());
    }

    /**
     * Lance le labyrinthe en mode libre avec les paramètres choisis.
     * @param longueur longueur du labyrinthe
     * @param largeur largeur du labyrinthe
     * @param pourcentage pourcentage de murs
     */
    // --- DEBUT MODIF : Mise à jour de la signature de lancerModeLibre ---
    public void lancerModeLibre(int longueur, int largeur, int pourcentage, String type, int distanceMin) {
        try {
            if (longueur < 5 || longueur > 50 || largeur < 5 || largeur > 50) {
                System.out.println("La longueur et la largeur doivent être entre 5 et 50");
                return;
            }

            // Créer le labyrinthe
            // Ligne supprimée : LabyrintheModele labyrinthe = new LabyrintheModele(longueur, largeur, pourcentage);

            // Créer le ModeLibre avec les paramètres spécifiques et lancer le labyrinthe via le ModeDeJeu
            ModeLibre modeLibre = new ModeLibre(longueur, largeur, pourcentage, type, distanceMin);
            LabyrintheModele labyrinthe = modeLibre.lancerLabyrinthe(); // Le ModeLibre crée et retourne le bon type de labyrinthe

            appManager.setModeDeJeu(modeLibre);
            appManager.afficherJeu(labyrinthe);

        } catch (NumberFormatException e) {
            System.out.println("Veuillez entrer des nombres valides");
        }
    }
    /**
     * Crée un bouton stylisé pour le choix du type.
     */
    private Button creerBoutonType(String texte, double largeur) {
        Button bouton = new Button(texte);
        bouton.setPrefSize(largeur, 45);
        bouton.setStyle(
                "-fx-background-color: #FFD700; " +
                        "-fx-text-fill: #8B4513; " +
                        "-fx-font-size: 16px; " +
                        "-fx-font-weight: bold; " +
                        "-fx-border-radius: 8px; " +
                        "-fx-background-radius: 8px; " +
                        "-fx-border-color: #FFA500; " +
                        "-fx-border-width: 2px;"
        );
        return bouton;
    }

    /**
     * Gère l'affichage des paramètres spécifiques en fonction du type de labyrinthe choisi.
     * @param type le type de labyrinthe ("aleatoire" ou "parfait")
     */
    private void setTypeLabyrinthe(String type) {
        this.typeLabyrinthe = type;
        if ("aleatoire".equals(type)) {
            aleatoireSettings.setVisible(true);
            aleatoireSettings.setManaged(true);
            parfaitSettings.setVisible(false);
            parfaitSettings.setManaged(false);
            typeAleatoireButton.setStyle("-fx-background-color: #FFA500; -fx-text-fill: #8B4513; -fx-font-weight: bold; -fx-border-color: #FF8C00; -fx-border-width: 2px; -fx-border-radius: 8px; -fx-background-radius: 8px;");
            typeParfaitButton.setStyle("-fx-background-color: #FFD700; -fx-text-fill: #8B4513; -fx-font-weight: bold; -fx-border-color: #FFA500; -fx-border-width: 2px; -fx-border-radius: 8px; -fx-background-radius: 8px;");
        } else {
            aleatoireSettings.setVisible(false);
            aleatoireSettings.setManaged(false);
            parfaitSettings.setVisible(true);
            parfaitSettings.setManaged(true);
            typeAleatoireButton.setStyle("-fx-background-color: #FFD700; -fx-text-fill: #8B4513; -fx-font-weight: bold; -fx-border-color: #FFA500; -fx-border-width: 2px; -fx-border-radius: 8px; -fx-background-radius: 8px;");
            typeParfaitButton.setStyle("-fx-background-color: #FFA500; -fx-text-fill: #8B4513; -fx-font-weight: bold; -fx-border-color: #FF8C00; -fx-border-width: 2px; -fx-border-radius: 8px; -fx-background-radius: 8px;");
        }
    }
    // --- FIN MODIF ---


    /**
     * Crée un bouton stylisé avec effet de survol.
     */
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
                        "-fx-border-width: 2px;"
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
                                "-fx-border-width: 2px;"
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
                                "-fx-border-width: 2px;"
                )
        );

        return bouton;
    }

    public Scene getScene() {
        return scene;
    }
}