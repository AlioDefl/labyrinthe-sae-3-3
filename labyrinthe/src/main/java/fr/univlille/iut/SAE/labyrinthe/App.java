package fr.univlille.iut.SAE.labyrinthe;

import javafx.application.Application;
import javafx.stage.Stage;
import fr.univlille.iut.SAE.labyrinthe.vue.Menu;

public class App extends Application{
    @Override
    public void start(Stage stage){
        Menu menu = new Menu();
    }
}