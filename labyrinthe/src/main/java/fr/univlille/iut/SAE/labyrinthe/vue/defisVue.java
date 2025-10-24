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

public class defisVue {
    private Scene scene;
    AppManager  appManager;
    int etape;

    public defisVue(AppManager appManager, int etape) {
        this.appManager = appManager;
        this.etape = etape;

        Button defi1 = null;
        Button defi2 = null;
        Button defi3 = null;
        creerInterface(defi1,defi2,defi3);
    }

    public void creerInterface(Button defi1,Button defi2,Button defi3) {
        //liste des defis
        List<Defi> defis = appManager.getModeDeJeu().getEtape(etape).getDefis();
        VBox root = new VBox();
        root.setSpacing(10);
        root.setAlignment(Pos.CENTER);

        //joueur actuel
        Label joueurLabel = new Label("Joueur : " + appManager.getJoueurActuel().getNom());
        joueurLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        joueurLabel.setTextFill(Color.BLUE);
        root.getChildren().addAll(joueurLabel);

        //titre
        Label titre = new Label("Choisissez un défi");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        titre.setTextFill(Color.DARKGRAY);
        root.getChildren().add(titre);


        //bouton
        defi1 = new Button(defis.get(0).getNomDifficulte() + "-" + defis.get(0).estReussi());
        defi2 = new Button(defis.get(1).getNomDifficulte() + "-" + defis.get(1).estReussi());
        defi3 = new Button(defis.get(2).getNomDifficulte() + "-" + defis.get(2).estReussi());
        Button[] defiButtons = {defi1, defi2, defi3};
        for (int i = 0; i < defiButtons.length; i++) {
            Button defiButton = defiButtons[i];
            Defi defi = defis.get(i);
            defiButton.setPrefWidth(200);
            defiButton.setPrefHeight(60);
            defiButton.setOnAction(e -> {
                appManager.afficherJeu(defi.getLabyrinthe());
            });
            root.getChildren().add(defiButton);
        }


        Button backButton = new Button("Retour au menu précédent");
        backButton.setPrefWidth(200);
        backButton.setOnAction(e -> {
            retourAuMenuPrecedent();
        });
        backButton.setStyle("-fx-background-color: #3498db;");

        root.getChildren().add(backButton);



        scene = new Scene(root, appManager.getWindowWidth(), appManager.getWindowHeight());

    }

    public void retourAuMenuPrecedent() {
        EtapeVue etapeVue = new EtapeVue(appManager);
        appManager.changerScene(etapeVue.getScene());
    }

    public Scene getScene() {
        return scene;
    }


}
