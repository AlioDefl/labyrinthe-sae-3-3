package fr.univlille.iut.SAE.labyrinthe.modele;

public class Defi {
    public Difficulte difficulte;
    public LabyrintheModele labyrinthe;
    public boolean reussi;
    public int nbEssais;
    
    public Defi(Difficulte difficulte, LabyrintheModele labyrinthe, boolean reussi, int nbEssais) {
        this.difficulte = difficulte;
        this.labyrinthe = labyrinthe;
        this.reussi = reussi;
        this.nbEssais = nbEssais;
    }

    //TODO
    //public int calculerScore() {
    
   // }
    
}
