package fr.univlille.iut.SAE.labyrinthe;

import fr.univlille.iut.SAE.labyrinthe.modele.Joueur;
import fr.univlille.iut.SAE.labyrinthe.modele.LabyrintheModele;
import fr.univlille.iut.SAE.labyrinthe.modele.ModeLibre;
import fr.univlille.iut.SAE.labyrinthe.modele.Partie;
import fr.univlille.iut.SAE.labyrinthe.vue.Menu;
import fr.univlille.iut.SAE.labyrinthe.vue.NouveauJoueurVue;
import fr.univlille.iut.SAE.labyrinthe.vue.VueLab;
import fr.univlille.iut.SAE.labyrinthe.vue.VueModeLibre;
import javafx.application.Application;
import javafx.stage.Stage;

public class App extends Application{
    @Override
    public void start(Stage stage){
        VueLab v = new VueLab(new LabyrintheModele(30, 30, 30));
    }
}