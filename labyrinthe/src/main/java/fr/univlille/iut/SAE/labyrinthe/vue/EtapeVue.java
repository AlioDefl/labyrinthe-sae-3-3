package fr.univlille.iut.SAE.labyrinthe.vue;

import fr.univlille.iut.SAE.labyrinthe.modele.Etape;
import fr.univlille.iut.SAE.labyrinthe.modele.ModeProgression;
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

        // Récupérer l'étape maximale atteinte par le joueur
        int etapeMax = appManager.getJoueurActuel().getEtapeMax();
        System.out.println("Etape maximale atteinte par le joueur " + appManager.getJoueurActuel().getNom() + " : " + etapeMax);

        // boutons pour chaque étape avec indicateurs
        Button etape1Button = creerBoutonEtape(1, etapeMax);
        Button etape2Button = creerBoutonEtape(2, etapeMax);
        Button etape3Button = creerBoutonEtape(3, etapeMax);
        Button etape4Button = creerBoutonEtape(4, etapeMax);
        Button etape5Button = creerBoutonEtape(5, etapeMax);
        Button etape6Button = creerBoutonEtape(6, etapeMax);

        // actions au clic sur chaque bouton
        etape1Button.setOnAction(e -> appManager.afficherDefi(1));
        etape2Button.setOnAction(e -> appManager.afficherDefi(2));
        etape3Button.setOnAction(e -> appManager.afficherDefi(3));
        etape4Button.setOnAction(e -> appManager.afficherDefi(4));
        etape5Button.setOnAction(e -> appManager.afficherDefi(5));
        etape6Button.setOnAction(e -> appManager.afficherDefi(6));

        // Création de la grille 2x3 pour les étapes
        GridPane gridPane = new GridPane();
        gridPane.setAlignment(Pos.CENTER);
        gridPane.setHgap(20); // espacement horizontal entre les colonnes
        gridPane.setVgap(20); // espacement vertical entre les lignes

        // Ajout des boutons dans la grille (colonne, ligne)
        gridPane.add(etape1Button, 0, 0); // colonne 0, ligne 0
        gridPane.add(etape2Button, 1, 0); // colonne 1, ligne 0
        gridPane.add(etape3Button, 0, 1); // colonne 0, ligne 1
        gridPane.add(etape4Button, 1, 1); // colonne 1, ligne 1
        gridPane.add(etape5Button, 0, 2); // colonne 0, ligne 2
        gridPane.add(etape6Button, 1, 2); // colonne 1, ligne 2

        // bouton pour revenir au menu précédent
        Button backButton = creerBouton("Retour au menu précédent", 250, 50);
        backButton.setOnAction(e -> {
            appManager.afficherModeProgression();
        });

        // ajout de la grille et du bouton retour au conteneur principal
        root.getChildren().addAll(gridPane, backButton);
        root.setSpacing(30);
        root.setAlignment(Pos.CENTER);

        // création de la scène avec les dimensions de l'application
        scene = new Scene(root, appManager.getWindowWidth(), appManager.getWindowHeight());
    }


    /**
     * Crée un bouton d'étape avec indicateur de progression.
     *
     * @param numeroEtape numéro de l'étape
     * @param etapeMax étape maximale atteinte par le joueur
     * @return bouton stylisé avec indicateur
     */
    private Button creerBoutonEtape(int numeroEtape, int etapeMax) {
        String texte = "Étape " + numeroEtape;
        String indicateur = "";
        boolean estDebloquee = numeroEtape <= etapeMax;
        boolean estTerminee = numeroEtape < etapeMax;

        // Récupérer l'étape pour afficher la progression
        Etape etape = null;
        if (appManager.getModeDeJeu() instanceof ModeProgression) {
            for (Etape e : appManager.getModeDeJeu().getEtapes()) {
                if (e.getNumero() == numeroEtape) {
                    etape = e;
                    break;
                }
            }
        }

        // Ajouter un indicateur visuel avec progression
        if (estTerminee) {
            indicateur = " ✅"; // Étape complétée
        } else if (estDebloquee && etape != null) {
            int defisReussis = etape.getNombreDefisReussis();
            int defisTotal = etape.getNombreTotalDefis();
            indicateur = " ▶️ (" + defisReussis + "/" + defisTotal + ")"; // Étape en cours avec progression
        } else {
            indicateur = " 🔒"; // Étape verrouillée
            System.out.println("🔒 Étape " + numeroEtape + " verrouillée pour le joueur " + appManager.getJoueurActuel().getNom());
        }

        Button bouton = creerBouton(texte + indicateur, 250, 60);

        // Désactiver les étapes verrouillées
        if (!estDebloquee) {
            bouton.setDisable(true);
            bouton.setStyle(
                    "-fx-background-color: #CCCCCC; " +
                            "-fx-text-fill: #666666; " +
                            "-fx-font-size: 16px; " +
                            "-fx-font-weight: bold; " +
                            "-fx-border-radius: 10px; " +
                            "-fx-background-radius: 10px; " +
                            "-fx-border-color: #999999; " +
                            "-fx-border-width: 3px; " +
                            "-fx-opacity: 0.6;"
            );
        }

        return bouton;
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
