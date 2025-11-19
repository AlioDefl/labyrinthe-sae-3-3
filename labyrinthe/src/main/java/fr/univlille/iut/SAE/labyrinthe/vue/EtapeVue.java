package fr.univlille.iut.SAE.labyrinthe.vue;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/**
 * Vue affichant la sélection des étapes pour le joueur.
 * <p>
 * Chaque étape est représentée par un bouton. Le joueur peut choisir une étape
 * pour accéder aux défis correspondants. Un bouton permet également de revenir au menu précédent.
 * </p>
 */
public class EtapeVue {

    private Scene scene; // scène principale de la vue
    private AppManager appManager; // référence au gestionnaire principal de l'application

    /**
     * Constructeur de la vue.
     *
     * @param appManager référence au gestionnaire principal
     */
    public EtapeVue(AppManager appManager) {
        this.appManager = appManager;
        creerInterface();
    }

    /**
     * Crée l'interface graphique pour la sélection des étapes.
     */
    private void creerInterface() {
        // conteneur principal vertical
        VBox root = new VBox();
        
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

        // affichage du joueur actuel
        Label joueurLabel = new Label("Joueur : " + appManager.getJoueurActuel().getNom());
        joueurLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        joueurLabel.setTextFill(Color.web("#8B4513")); // Marron
        root.getChildren().addAll(joueurLabel);

        // titre de la vue
        Label titre = new Label("Choisissez une étape");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        titre.setTextFill(Color.web("#FF1493")); // Rose Patrick
        root.getChildren().add(titre);

        // boutons pour chaque étape
        Button etape1Button = creerBouton("Étape 1", 250, 60);
        Button etape2Button = creerBouton("Étape 2", 250, 60);
        Button etape3Button = creerBouton("Étape 3", 250, 60);
        Button etape4Button = creerBouton("Étape 4", 250, 60);
        Button etape5Button = creerBouton("Étape 5", 250, 60);
        Button etape6Button = creerBouton("Étape 6", 250, 60);

        // actions au clic sur chaque bouton
        etape1Button.setOnAction(e -> { appManager.afficherDefi(1); });
        etape2Button.setOnAction(e -> { appManager.afficherDefi(2); });
        etape3Button.setOnAction(e -> { appManager.afficherDefi(3); });
        etape4Button.setOnAction(e -> { appManager.afficherDefi(4); });
        etape5Button.setOnAction(e -> { appManager.afficherDefi(5); });
        etape6Button.setOnAction(e -> { appManager.afficherDefi(6); });

        // bouton pour revenir au menu précédent
        Button backButton = creerBouton("Retour au menu précédent", 250, 50);
        backButton.setOnAction(e -> { appManager.afficherModeProgression(); });

        // ajout des boutons au conteneur
        root.getChildren().addAll(etape1Button, etape2Button, etape3Button, etape4Button, etape5Button, etape6Button, backButton);
        root.setSpacing(20);
        root.setAlignment(Pos.CENTER);

        // création de la scène avec les dimensions de l'application
        scene = new Scene(root, appManager.getWindowWidth(), appManager.getWindowHeight());
    }

    /**
     * Crée un bouton stylisé Bob l'Éponge.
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
                        "-fx-border-width: 3px;"
        );

        bouton.setOnMouseEntered(e -> bouton.setStyle(
                "-fx-background-color: #FFA500; " +
                        "-fx-text-fill: #8B4513; " +
                        "-fx-font-size: 16px; " +
                        "-fx-font-weight: bold; " +
                        "-fx-border-radius: 10px; " +
                        "-fx-background-radius: 10px; " +
                        "-fx-border-color: #FF8C00; " +
                        "-fx-border-width: 3px;"
        ));

        bouton.setOnMouseExited(e -> bouton.setStyle(
                "-fx-background-color: #FFD700; " +
                        "-fx-text-fill: #8B4513; " +
                        "-fx-font-size: 16px; " +
                        "-fx-font-weight: bold; " +
                        "-fx-border-radius: 10px; " +
                        "-fx-background-radius: 10px; " +
                        "-fx-border-color: #FFA500; " +
                        "-fx-border-width: 3px;"
        ));

        return bouton;
    }

    public Scene getScene() {
        return scene;
    }
}
