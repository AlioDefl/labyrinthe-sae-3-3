package fr.univlille.iut.SAE.labyrinthe;

import fr.univlille.iut.SAE.labyrinthe.modele.LabyrintheModele;
import fr.univlille.iut.SAE.labyrinthe.vue.VueLab;
import javafx.application.Application;
import javafx.stage.Stage;

/**
 * Classe principale de l'application.
 * Lance le jeu du labyrinthe en JavaFX.
 */
public class App extends Application {

    /**
     * Point d'entrée JavaFX de l'application.
     * Crée et affiche une instance de VueLab avec un labyrinthe par défaut.
     *
     * @param stage Le stage principal fourni par JavaFX (non utilisé directement ici)
     */
    @Override
    public void start(Stage stage) {
        // Crée un labyrinthe de 30x30 avec 30% de murs et lance la vue correspondante
        VueLab v = new VueLab(new LabyrintheModele(30, 30, 30));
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
