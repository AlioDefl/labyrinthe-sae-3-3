package fr.univlille.iut.SAE.labyrinthe.vue;

import fr.univlille.iut.SAE.labyrinthe.modele.Defi;
import fr.univlille.iut.SAE.labyrinthe.modele.Difficulte;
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
 * Vue affichant la liste des défis pour une étape donnée.
 * <p>
 * Chaque défi est représenté par un bouton indiquant son nom et son état de réussite.
 * L'utilisateur peut sélectionner un défi pour commencer à jouer.
 * </p>
 */
public class defisVue {
    private Scene scene; // scène principale de la vue
    AppManager appManager; // référence au gestionnaire principal de l'application
    int etape; // numéro de l'étape sélectionnée

    /**
     * Constructeur de la vue.
     *
     * @param appManager référence au gestionnaire principal
     * @param etape numéro de l'étape pour laquelle afficher les défis
     */
    public defisVue(AppManager appManager, int etape) {
        this.appManager = appManager;
        this.etape = etape;

        // boutons de défi initialisés à null (ils seront créés dans creerInterface)
        Button defi1 = null;
        Button defi2 = null;
        Button defi3 = null;
        creerInterface(defi1, defi2, defi3);
    }

    /**
     * Crée l'interface graphique de la vue avec les boutons des défis.
     *
     * @param defi1 bouton pour le premier défi
     * @param defi2 bouton pour le deuxième défi
     * @param defi3 bouton pour le troisième défi
     */
    public void creerInterface(Button defi1, Button defi2, Button defi3) {
        // récupération de la liste des défis pour l'étape
        List<Defi> defis = appManager.getModeDeJeu().getEtape(etape).getDefis();

        // conteneur principal vertical
        VBox root = new VBox();
        root.setSpacing(10);
        root.setAlignment(Pos.CENTER);

        // affichage du nom du joueur actuel
        Label joueurLabel = new Label("Joueur : " + appManager.getJoueurActuel().getNom());
        joueurLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        joueurLabel.setTextFill(Color.BLUE);
        root.getChildren().addAll(joueurLabel);

        // titre de la vue
        Label titre = new Label("Choisissez un défi");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        titre.setTextFill(Color.DARKGRAY);
        root.getChildren().add(titre);

        // création des boutons pour les trois défis
        defi1 = new Button(defis.get(0).getNomDifficulte() + "-" + defis.get(0).estReussi());
        defi2 = new Button(defis.get(1).getNomDifficulte() + "-" + defis.get(1).estReussi());
        defi3 = new Button(defis.get(2).getNomDifficulte() + "-" + defis.get(2).estReussi());
        Button[] defiButtons = {defi1, defi2, defi3};

        // configuration de chaque bouton : taille et action au clic
        for (int i = 0; i < defiButtons.length; i++) {
            Button defiButton = defiButtons[i];
            Defi defi = defis.get(i);
            defiButton.setPrefWidth(200);
            defiButton.setPrefHeight(60);
            // lance le labyrinthe du défi sélectionné
            defiButton.setOnAction(e -> {
                appManager.afficherJeu(defi.getLabyrinthe());
            });
            root.getChildren().add(defiButton);
        }

        // bouton pour revenir au menu précédent
        Button backButton = new Button("Retour au menu précédent");
        backButton.setPrefWidth(200);
        backButton.setOnAction(e -> {
            retourAuMenuPrecedent();
        });
        backButton.setStyle("-fx-background-color: #3498db;");
        root.getChildren().add(backButton);

        // création de la scène avec les dimensions de l'application
        scene = new Scene(root, appManager.getWindowWidth(), appManager.getWindowHeight());
    }

    /**
     * Retourne au menu précédent (sélection des étapes)
     */
    public void retourAuMenuPrecedent() {
        EtapeVue etapeVue = new EtapeVue(appManager);
        appManager.changerScene(etapeVue.getScene());
    }

    public Scene getScene() {
        return scene;
    }
}
