package fr.univlille.iut.SAE.labyrinthe.vue;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class EtapeVue {

    private Scene scene;
    private AppManager appManager;

    public EtapeVue(AppManager appManager) {
        this.appManager = appManager;
        creerInterface();
    }

    private void creerInterface() {
        //Liste des étapes
        VBox root = new VBox();

        //Joueur actuel
        Label joueurLabel = new Label("Joueur : " + appManager.getJoueurActuel().getNom());
        joueurLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        joueurLabel.setTextFill(Color.BLUE);
        root.getChildren().addAll(joueurLabel);


        Label titre = new Label("Choisissez une étape");
        titre.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        root.getChildren().add(titre);

        Button etape1Button = new Button("Étape 1");
        Button etape2Button = new Button("Étape 2 ");
        Button etape3Button = new Button("Étape 3");

        //Taille des boutons
        etape1Button.setPrefWidth(200);
        etape2Button.setPrefWidth(200);
        etape3Button.setPrefWidth(200);

        etape1Button.setOnAction(e -> { appManager.afficherDefi(1); });
        etape2Button.setOnAction(e -> { appManager.afficherDefi(2); });
        etape3Button.setOnAction(e -> { appManager.afficherDefi(3); });
        etape1Button.setPrefWidth(200);
        etape1Button.setPrefHeight(60);
        etape2Button.setPrefWidth(200);
        etape2Button.setPrefHeight(60);
        etape3Button.setPrefWidth(200);
        etape3Button.setPrefHeight(60);


        Button backButton = new Button("Retour au menu précédent");
        backButton.setPrefWidth(200);
        backButton.setOnAction(e -> { appManager.afficherModeProgression(); });
        backButton.setStyle("-fx-background-color: #3498db;");


        root.getChildren().addAll(etape1Button, etape2Button, etape3Button, backButton);
        root.setSpacing(10);
        root.setAlignment(Pos.CENTER);
        scene = new Scene(root, appManager.getWindowWidth(), appManager.getWindowHeight());

    }

    public Scene getScene() {
        return scene;
    }
}
