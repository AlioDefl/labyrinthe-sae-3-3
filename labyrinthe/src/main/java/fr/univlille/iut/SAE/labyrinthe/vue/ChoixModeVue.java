package fr.univlille.iut.SAE.labyrinthe.vue;

import fr.univlille.iut.SAE.labyrinthe.modele.Partie;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * fenetre de choix du mode de jeu pour une partie
 * permet au joueur de choisir entre le mode libre et le mode progression
 */
public class ChoixModeVue extends Stage {

    private Partie partie;

    /**
     * constructeur qui initialise la fenetre avec les boutons de selection de mode
     * @param partie la partie en cours
     */
    public ChoixModeVue(Partie partie) {
        this.partie = partie;

        VBox root = new VBox();
        root.setSpacing(10);
        root.setAlignment(Pos.CENTER);

        Button modeLibreButton = new Button("Mode Libre");
        Button modeProgressionButton = new Button("Mode Progression");

        modeLibreButton.setOnAction(e -> { ChoixModeLibre(); });
        modeProgressionButton.setOnAction(e -> {
            System.out.println("Mode Progression");
        });

        root.getChildren().addAll(modeLibreButton, modeProgressionButton);
        Scene scene = new Scene(root, 400, 400);
        this.setScene(scene);
        this.show();
    }

    /**
     * ouvre la vue du mode libre et ferme la fenetre actuelle
     */
    public void ChoixModeLibre() {
        this.close();
        VueModeLibre c = new VueModeLibre(partie);
    }
}
