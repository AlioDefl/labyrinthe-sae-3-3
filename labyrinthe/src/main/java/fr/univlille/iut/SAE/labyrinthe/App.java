package fr.univlille.iut.SAE.labyrinthe;

import fr.univlille.iut.SAE.labyrinthe.vue.AppManager;
import fr.univlille.iut.SAE.labyrinthe.vue.ModeLibreVue;
import javafx.application.Application;
import javafx.stage.Stage;

/**
 * Classe principale de l'application Labyrinthe avec interface JavaFX
 */
public class App extends Application {
    @Override
    public void start(Stage primaryStage) {
        AppManager appManager = new AppManager();
        appManager.start(primaryStage);


    }

    /**
     * Méthode principale standard pour lancer l'application JavaFX.
     *
     * @param args arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        launch(args);
    }
}