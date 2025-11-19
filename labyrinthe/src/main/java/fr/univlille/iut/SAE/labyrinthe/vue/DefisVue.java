package fr.univlille.iut.SAE.labyrinthe.vue;

import fr.univlille.iut.SAE.labyrinthe.modele.*;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.util.List;

/**
 * Vue affichant la liste des défis pour une étape donnée.
 * Chaque défi est représenté par un bouton indiquant son nom et son état de réussite.
 * L'utilisateur peut sélectionner un défi pour commencer à jouer.
 **/
public class DefisVue {
    private Scene scene; // scène principale de la vue
    AppManager appManager; // référence au gestionnaire principal de l'application
    int etape; // numéro de l'étape sélectionnée

    /**
     * Constructeur de la vue.
     *
     * @param appManager référence au gestionnaire principal
     * @param etape      numéro de l'étape pour laquelle afficher les défis
     */
    public DefisVue(AppManager appManager, int etape) {
        this.appManager = appManager;
        this.etape = etape;
        creerInterface();
    }

    /**
     * Crée l'interface graphique de la vue avec les boutons des défis.
     */
    public void creerInterface() {
        // Vérifier que le mode de jeu est bien défini
        if (appManager.getModeDeJeu() == null) {
            System.err.println("Erreur : Le mode de jeu n'est pas défini !");
            return;
        }

        // récupération de la liste des défis pour l'étape
        List<Defi> defis = appManager.getModeDeJeu().getEtapes().get(etape - 1).getDefis();

        // conteneur principal vertical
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

        // affichage du joueur actuel
        Label joueurLabel = new Label("Joueur : " + appManager.getJoueurActuel().getNom());
        joueurLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        joueurLabel.setTextFill(Color.web("#8B4513")); // Marron

        // titre de la vue
        Label titre = new Label("Sélection du défi - Étape " + etape);
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        titre.setTextFill(Color.web("#FF1493")); // Rose Patrick

        root.getChildren().addAll(joueurLabel, titre);

        // conteneur pour les boutons de défis
        VBox boutonsDefis = new VBox();
        boutonsDefis.setSpacing(15);
        boutonsDefis.setAlignment(Pos.CENTER);

        // création d'un bouton pour chaque défi
        for (int i = 0; i < defis.size(); i++) {
            Defi defi = defis.get(i);
            String nomDefi = "Défi " + (i + 1);
            String etatDefi = defi.isReussi() ? " ✅" : "";

            Button boutonDefi = creerBouton(nomDefi + etatDefi, 300, 60);

            // 🔧 MODIFICATION IMPORTANTE : Utiliser le labyrinthe du défi (qui peut être sauvegardé)
            boutonDefi.setOnAction(e -> {
                LabyrintheModele labyrinthe = defi.getLabyrinthe();

                // Mettre à jour le labyrinthe actuel dans le mode progression
                if (appManager.getModeDeJeu() instanceof ModeProgression) {
                    ((ModeProgression) appManager.getModeDeJeu()).setLabyrintheActuel(labyrinthe);
                }

                // Afficher le jeu avec ce labyrinthe (qui peut avoir une position sauvegardée)
                System.out.println("🎮 Lancement du défi - Position : " +
                        labyrinthe.getPositionJoueur().getX() + "," +
                        labyrinthe.getPositionJoueur().getY());
                appManager.afficherJeu(labyrinthe);
            });

            boutonsDefis.getChildren().add(boutonDefi);
        }

        root.getChildren().add(boutonsDefis);

        // bouton pour revenir à la sélection des étapes
        Button retourButton = creerBouton("Retour", 250, 50);
        retourButton.setOnAction(e -> {
            EtapeVue etapeVue = new EtapeVue(appManager);
            appManager.changerScene(etapeVue.getScene());
        });

        root.getChildren().add(retourButton);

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
