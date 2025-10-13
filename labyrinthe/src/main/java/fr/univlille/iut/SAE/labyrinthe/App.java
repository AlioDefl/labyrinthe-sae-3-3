package fr.univlille.iut.SAE.labyrinthe;

import fr.univlille.iut.SAE.labyrinthe.vue.VueJeu;
import javafx.application.Application;
import javafx.stage.Stage;

public class App extends Application{
    @Override
    public void start(Stage stage){
        VueJeu menu = new VueJeu();
    }
}