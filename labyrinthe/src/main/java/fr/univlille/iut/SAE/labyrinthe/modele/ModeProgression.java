package fr.univlille.iut.SAE.labyrinthe.modele;
import java.util.List;
import java.util.ArrayList;


public class ModeProgression extends ModeDeJeu {
        private List<Etape> etapes;
        private LabyrintheModele labyrintheActuel;

        public ModeProgression() {
            this.etapes = new ArrayList<>();
            this.labyrintheActuel = null;
        }

        public void chargerEtape(int numero){
            //TODO
        }


}