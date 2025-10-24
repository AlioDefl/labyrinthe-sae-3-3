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

/**
 * Classe représentant la vue affichée lorsque le joueur réussit un labyrinthe.
 * Affiche un message de félicitations et un bouton pour revenir au menu approprié
 * selon le mode de jeu (Mode Libre ou Mode Progression).
 */
public class ReussisVue {
    /** La scène JavaFX contenant l'interface */
    private Scene scene;

    /** Gestionnaire principal de l'application */
    private AppManager appManager;

    /**
     * Constructeur qui initialise la vue.
     *
     * @param appManager le gestionnaire principal de l'application
     */
    public ReussisVue(AppManager appManager) {
        this.appManager = appManager;
        creerInterface();
    }

    /**
     * Crée l'interface utilisateur avec le message de félicitations
     * et le bouton permettant de revenir au menu correspondant.
     */
    private void creerInterface() {
        StackPane root = new StackPane();

        VBox container = new VBox(30);
        container.setAlignment(Pos.CENTER);
        container.setPadding(new Insets(50));

        Label titre = new Label("Félicitations ! Vous avez réussi le labyrinthe dans un mode " + appManager.getModeDeJeu().getClass().getSimpleName());

        Button revenir;
        if(appManager.getModeDeJeu() instanceof ModeLibre) {
            revenir = new Button("Revenir au menu principal");
            revenir.setOnAction(e -> {appManager.afficherMenuPrincipalConnecte();});
        } else {
            revenir = new Button("Revenir au menu du mode progression");
            revenir.setOnAction(e -> {
                EtapeVue etapeVue = new EtapeVue(appManager);
                appManager.changerScene(etapeVue.getScene());
            });
        }

        container.getChildren().addAll(titre, revenir);

        root.getChildren().add(container);

        scene = new Scene(root, 800, 600);
    }

    /**
     * Retourne la scène de la vue.
     *
     * @return la scène JavaFX
     */
    public Scene getScene() {
        return scene;
    }
}
