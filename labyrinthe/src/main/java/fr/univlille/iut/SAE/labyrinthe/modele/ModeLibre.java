package fr.univlille.iut.SAE.labyrinthe.modele;


public class ModeLibre extends ModeDeJeu {
    private int largeur;
    private int hauteur;
    private int pourcentage;
    private Labyrinthe labyrinthe;

    public ModeLibre(int largeur, int hauteur,  int pourcentage) {
        this.largeur = largeur;
        this.hauteur = hauteur;
        this.pourcentage = pourcentage;
        this.labyrinthe = new LabyrintheModele(largeur, hauteur, pourcentage); {
        }
    }

    public void Lancer(){
        labyrinthe.genererLaby(largeur, hauteur, pourcentage);
    }
}