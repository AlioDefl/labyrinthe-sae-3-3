package fr.univlille.iut.SAE.labyrinthe.modele;

public class Defi {
    public Difficulte difficulte;
    public LabyrintheModele labyrinthe;
    public boolean reussi;
    public int nbEssais;
    
    public Defi(Difficulte difficulte, LabyrintheModele labyrinthe) {
        this.difficulte = difficulte;
        this.labyrinthe = labyrinthe;
        this.reussi = false;
        this.nbEssais = 0;
    }

    //TODO
    //public int calculerScore() {
    
   // }

    public void validerDefi(){
        this.reussi = true;
    }


    public Difficulte getDifficulte() {
        return difficulte;
    }

    public void setDifficulte(Difficulte difficulte) {
        this.difficulte = difficulte;
    }

    public LabyrintheModele getLabyrinthe() {
        return labyrinthe;
    }

    public void setLabyrinthe(LabyrintheModele labyrinthe) {
        this.labyrinthe = labyrinthe;
    }

    public boolean isReussi() {
        return reussi;
    }

    public void setReussi(boolean reussi) {
        this.reussi = reussi;
    }

    public int getNbEssais() {
        return nbEssais;
    }

    public void setNbEssais(int nbEssais) {
        this.nbEssais = nbEssais;
    }

    public String toString() {
        return difficulte.toString() + " " + labyrinthe.toString();
    }
}
