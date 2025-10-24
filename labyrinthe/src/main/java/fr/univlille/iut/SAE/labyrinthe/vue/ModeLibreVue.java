package fr.univlille.iut.SAE.labyrinthe.vue;

import fr.univlille.iut.SAE.labyrinthe.modele.LabyrintheModele;
import fr.univlille.iut.SAE.labyrinthe.modele.ModeLibre;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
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

    /**
     * Constructeur.
     * @param appManager gestionnaire principal
     */
    public ModeLibreVue(AppManager appManager) {
        this.appManager = appManager;
        creerInterface();
    }

    /**
     * Crée l'interface graphique du mode libre.
     */
    private void creerInterface() {
        VBox root = new VBox();
        root.setSpacing(20);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f0f0f0;");

        // Titre
        Label titre = new Label("Mode libre");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        titre.setTextFill(Color.DARKGRAY);

        // Container des paramètres
        VBox parametresContainer = new VBox();
        parametresContainer.setSpacing(15);
        parametresContainer.setAlignment(Pos.CENTER);

        // --- Paramètre : longueur ---
        VBox longueurContainer = new VBox();
        longueurContainer.setSpacing(5);
        longueurContainer.setAlignment(Pos.CENTER);
        Label longueurLabel = new Label("Longueur :");
        longueurLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        longueurLabel.setTextFill(Color.DARKGRAY);
        longueurField = new TextField();
        longueurField.setPromptText("XXX");
        longueurField.setPrefSize(150, 35);
        longueurField.setStyle(
                "-fx-font-size: 14px; " +
                        "-fx-border-radius: 5px; " +
                        "-fx-background-radius: 5px; " +
                        "-fx-border-color: #cccccc; " +
                        "-fx-border-width: 1px; " +
                        "-fx-padding: 5px;"
        );
        longueurContainer.getChildren().addAll(longueurLabel, longueurField);

        // --- Paramètre : largeur ---
        VBox largeurContainer = new VBox();
        largeurContainer.setSpacing(5);
        largeurContainer.setAlignment(Pos.CENTER);
        Label largeurLabel = new Label("Largeur :");
        largeurLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        largeurLabel.setTextFill(Color.DARKGRAY);
        largeurField = new TextField();
        largeurField.setPromptText("XXX");
        largeurField.setPrefSize(150, 35);
        largeurField.setStyle(
                "-fx-font-size: 14px; " +
                        "-fx-border-radius: 5px; " +
                        "-fx-background-radius: 5px; " +
                        "-fx-border-color: #cccccc; " +
                        "-fx-border-width: 1px; " +
                        "-fx-padding: 5px;"
        );
        largeurContainer.getChildren().addAll(largeurLabel, largeurField);

        // --- Paramètre : pourcentage de murs ---
        VBox pourcentageContainer = new VBox();
        pourcentageContainer.setSpacing(5);
        pourcentageContainer.setAlignment(Pos.CENTER);
        Label pourcentageTitreLabel = new Label("Pourcentage de murs :");
        pourcentageTitreLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        pourcentageTitreLabel.setTextFill(Color.DARKGRAY);
        pourcentageSlider = new Slider(50, 100, 20); // min 50%, max 100%, valeur initiale 20%
        pourcentageSlider.setShowTickLabels(true);
        pourcentageSlider.setShowTickMarks(true);
        pourcentageSlider.setMajorTickUnit(10);
        pourcentageSlider.setMinorTickCount(1);
        pourcentageSlider.setPrefWidth(200);
        pourcentageLabel = new Label("20%");
        pourcentageLabel.setFont(Font.font("Arial", 14));
        pourcentageLabel.setTextFill(Color.DARKGRAY);

        // Mettre à jour le label quand le slider change
        pourcentageSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            int valeur = (int) Math.round(newVal.doubleValue());
            pourcentageLabel.setText(valeur + "%");
        });
        pourcentageContainer.getChildren().addAll(pourcentageTitreLabel, pourcentageSlider, pourcentageLabel);

        parametresContainer.getChildren().addAll(longueurContainer, largeurContainer, pourcentageContainer);

        // --- Boutons ---
        Button jouerButton = creerBouton("Jouer", 200, 50);
        Button quitterButton = creerBouton("Quitter", 200, 50);

        // Actions des boutons
        jouerButton.setOnAction(e -> lancerModeLibre(
                Integer.parseInt(longueurField.getText().trim()),
                Integer.parseInt(largeurField.getText().trim()),
                (int) Math.round(pourcentageSlider.getValue())
        ));
        quitterButton.setOnAction(e -> appManager.afficherSelectionMode());

        // Ajouter tous les éléments à la racine
        root.getChildren().addAll(titre, parametresContainer, jouerButton, quitterButton);

        this.scene = new Scene(root, appManager.getWindowWidth(), appManager.getWindowHeight());
    }

    /**
     * Lance le labyrinthe en mode libre avec les paramètres choisis.
     * @param longueur longueur du labyrinthe
     * @param largeur largeur du labyrinthe
     * @param pourcentage pourcentage de murs
     */
    public void lancerModeLibre(int longueur, int largeur, int pourcentage) {
        try {
            if (longueur < 5 || longueur > 50 || largeur < 5 || largeur > 50) {
                System.out.println("La longueur et la largeur doivent être entre 5 et 50");
                return;
            }

            // Créer le labyrinthe
            LabyrintheModele labyrinthe = new LabyrintheModele(longueur, largeur, pourcentage);

            appManager.setModeDeJeu(new ModeLibre(labyrinthe));
            appManager.afficherJeu(labyrinthe);

        } catch (NumberFormatException e) {
            System.out.println("Veuillez entrer des nombres valides");
        }
    }

    /**
     * Crée un bouton stylisé avec effet de survol.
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
