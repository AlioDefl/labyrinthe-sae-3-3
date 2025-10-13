package fr.univlille.iut.SAE.labyrinthe.controleur;

import fr.univlille.iut.SAE.labyrinthe.modele.Labyrinthe;

public class Defi {
    public Difficulte difficulte;
    public Labyrinthe labyrinthe;
    public boolean reussi;
    public int nbEssais;
    
    public Defi(Difficulte difficulte, Labyrinthe labyrinthe, boolean reussi, int nbEssais) {
        this.difficulte = difficulte;
        this.labyrinthe = labyrinthe;
        this.reussi = reussi;
        this.nbEssais = nbEssais;
    }

    //TODO
    //public int calculerScore() {
    
   // }
    
}
