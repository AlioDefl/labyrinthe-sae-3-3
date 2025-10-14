package fr.univlille.iut.SAE.labyrinthe.modele;


public class ModeLibre extends ModeDeJeu {
    private int largeur;
    private int hauteur;
    private int pourcentage;
    private LabyrintheModele labyrinthe;

    public ModeLibre(int largeur, int hauteur,  int pourcentage) {
        this.largeur = largeur;
        this.hauteur = hauteur;
        this.pourcentage = pourcentage;
        this.labyrinthe = new LabyrintheModele(largeur, hauteur, pourcentage); {
        }
    }

    public void Lancer(){
        labyrinthe.genererLaby();
    }

    public int getLargeur() {
        return largeur;
    }

    public void setLargeur(int largeur) {
        this.largeur = largeur;
    }

    public int getHauteur() {
        return hauteur;
    }

    public void setHauteur(int hauteur) {
        this.hauteur = hauteur;
    }

    public int getPourcentage() {
        return pourcentage;
    }

    public void setPourcentage(int pourcentage) {
        this.pourcentage = pourcentage;
    }

    public LabyrintheModele getLabyrinthe() {
        return labyrinthe;
    }

    public void setLabyrinthe(LabyrintheModele labyrinthe) {
        this.labyrinthe = labyrinthe;
    }
}