package fr.univlille.iut.SAE.labyrinthe.vue;

import fr.univlille.iut.SAE.labyrinthe.modele.ModeLibre;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;


public class ReussisVue {
    private Scene scene;
    private AppManager appManager;

    public ReussisVue(AppManager appManager) {
        this.appManager = appManager;
        if(appManager.getModeDeJeu() instanceof ModeLibre) {
            creerInterfaceModeLibre();
        } else {
            creerInterfaceModeProgression();
        }
    }

    // Interface pour le mode progression
    private void creerInterfaceModeProgression() {
        StackPane root = new StackPane();

        VBox container = new VBox(30);
        container.setAlignment(Pos.CENTER);
        container.setPadding(new Insets(50));

        Label titre = new Label("Félicitations ! Vous avez réussi le labyrinthe dans un mode progression !");

        Button revenirMenuProgression = new Button("Revenir Menu du mode Progression");
        Button RevenirMenuButton = new Button("Revenir au menu principal");

        revenirMenuProgression.setOnAction(e -> {appManager.afficherModeProgression();});
        RevenirMenuButton.setOnAction(e -> appManager.afficherMenuPrincipalConnecte());

        container.getChildren().addAll(titre, RevenirMenuButton, revenirMenuProgression);
        root.getChildren().add(container);

        scene = new Scene(root, 800, 600);
    }

    private void creerInterfaceModeLibre() {
        StackPane root = new StackPane();

        VBox container = new VBox(30);
        container.setAlignment(Pos.CENTER);
        container.setPadding(new Insets(50));

        Label titre = new Label("Félicitations ! Vous avez réussi le labyrinthe d'un mode libre !");



        Button RevenirMenuButton = new Button("Revenir au menu principal");


        RevenirMenuButton.setOnAction(e -> appManager.afficherMenuPrincipalConnecte());

        container.getChildren().addAll(titre, RevenirMenuButton);
        root.getChildren().add(container);

        scene = new Scene(root, 800, 600);
    }

    public Scene getScene() {
        return scene;
    }
}
