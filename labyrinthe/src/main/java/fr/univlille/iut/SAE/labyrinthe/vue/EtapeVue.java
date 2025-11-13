package fr.univlille.iut.SAE.labyrinthe.vue;

import fr.univlille.iut.SAE.labyrinthe.modele.ModeProgression;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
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

        // affichage du joueur actuel
        Label joueurLabel = new Label("Joueur : " + appManager.getJoueurActuel().getNom());
        joueurLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        joueurLabel.setTextFill(Color.BLUE);
        root.getChildren().addAll(joueurLabel);

        // titre de la vue
        Label titre = new Label("Choisissez une étape");
        titre.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        root.getChildren().add(titre);

        // boutons pour chaque étape
        Button etape1Button = new Button("Étape 1");
        Button etape2Button = new Button("Étape 2");
        Button etape3Button = new Button("Étape 3");

        // taille des boutons
        etape1Button.setPrefWidth(200);
        etape1Button.setPrefHeight(60);
        etape2Button.setPrefWidth(200);
        etape2Button.setPrefHeight(60);
        etape3Button.setPrefWidth(200);
        etape3Button.setPrefHeight(60);

        // actions au clic sur chaque bouton
        etape1Button.setOnAction(e -> { appManager.afficherDefi(1); });
        etape2Button.setOnAction(e -> { appManager.afficherDefi(2); });
        etape3Button.setOnAction(e -> { appManager.afficherDefi(3); });

        // bouton pour revenir au menu précédent
        Button backButton = new Button("Retour au menu précédent");
        backButton.setPrefWidth(200);
        backButton.setOnAction(e -> {
            appManager.afficherModeProgression();
            if (!appManager.getJoueurActuel().getNom().equals("invité") && appManager.getModeDeJeu() instanceof ModeProgression) {
                appManager.saveGame();
            }
        });

        backButton.setStyle("-fx-background-color: #3498db;");

        // ajout des boutons au conteneur
        root.getChildren().addAll(etape1Button, etape2Button, etape3Button, backButton);
        root.setSpacing(10);
        root.setAlignment(Pos.CENTER);

        // création de la scène avec les dimensions de l'application
        scene = new Scene(root, appManager.getWindowWidth(), appManager.getWindowHeight());
    }

    public Scene getScene() {
        return scene;
    }
}
