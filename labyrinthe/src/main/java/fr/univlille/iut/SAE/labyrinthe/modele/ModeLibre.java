package fr.univlille.iut.SAE.labyrinthe.modele;


public class ModeLibre extends ModeDeJeu {
    private int largeur;
    private int hauteur;
    private double pourcentage;


    public ModeLibre(int largeur, int hauteur,  double pourcentage) {
        this.largeur = largeur;
        this.hauteur = hauteur;
        this.pourcentage = pourcentage;
    }
}