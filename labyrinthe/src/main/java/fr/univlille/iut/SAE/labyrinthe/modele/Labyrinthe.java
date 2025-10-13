package fr.univlille.iut.SAE.labyrinthe.modele;
import java.util.Random;
import java.util.Scanner;

public class Labyrinthe{
    private boolean[][] grille;
    private int largeur;
    private int hauteur;
    private double pourcentageMur;
    private Coordonnee entree;
    private Coordonnee sortie;
    private Coordonnee positionJoueur;
    Random rand = new Random();


    public Labyrinthe(int largeur, int hauteur, double pourcentageMur){
        this.largeur = largeur;
        this.hauteur = hauteur;
        this.pourcentageMur = pourcentageMur;
        this.entree = new Coordonnee(0,0);
        this.sortie = null;
        this.positionJoueur = new Coordonnee(0,0);
        this.grille = new boolean[largeur][hauteur];
    }

    public Labyrinthe(boolean[][]laby, int largeur, int hauteur){
        this.grille = laby;
        this.largeur=largeur;
        this.hauteur=hauteur;
    }


    public String afficheLaby(){
        String lab="";
        for (int i = 0;i<this.largeur;i++){
            for (int j = 0; j<this.hauteur;j++){
                if (i == positionJoueur.getX() && j == positionJoueur.getY()){
                    lab=lab+("P");
                }
                else if(this.grille[i][j]==true){
                    lab=lab+"□";
                }else{
                    lab=lab+"■";

                }
            }
            lab=lab+"\n";
        }
        return lab;
    }

    public void genererLaby(int pourcentageMurs, int largeur, int hauteur) {
        this.largeur = largeur;
        this.hauteur = hauteur;
        this.grille = new boolean[largeur][hauteur];

        int nbCases = largeur * hauteur;
        int nbMurs = nbCases * pourcentageMurs / 100;

        // Remplir toute la grille en chemin (false)
        for (int i = 0; i < largeur; i++) {
            for (int j = 0; j < hauteur; j++) {
                grille[i][j] = false;
            }
        }

        // Placer les murs aléatoirement
        Random rand = new Random();
        int mursPlaces = 0;
        while (mursPlaces < nbMurs) {
            int x = rand.nextInt(largeur);
            int y = rand.nextInt(hauteur);

            // On évite de bloquer complètement le départ (0,0) et l’arrivée (largeur-1, hauteur-1)
            if ((x == 0 && y == 0) || (x == largeur - 1 && y == hauteur - 1)) {
                continue;
            }

            if (!grille[x][y]) {
                grille[x][y] = true;
                mursPlaces++;
            }
        }

        // Sécurité minimale : on s’assure que départ et arrivée sont vides
        grille[0][0] = false;
        grille[largeur - 1][hauteur - 1] = false;
    }


    //Getter et Setter


    public boolean[][] getGrille() {
        return grille;
    }

    public void setGrille(boolean[][] grille) {
        this.grille = grille;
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

    public double getPourcentageMur() {
        return pourcentageMur;
    }

    public void setPourcentageMur(double pourcentageMur) {
        this.pourcentageMur = pourcentageMur;
    }

    public Coordonnee getEntree() {
        return entree;
    }

    public void setEntree(Coordonnee entree) {
        this.entree = entree;
    }

    public Coordonnee getSortie() {
        return sortie;
    }

    public void setSortie(Coordonnee sortie) {
        this.sortie = sortie;
    }

    public Coordonnee getPositionJoueur() {
        return positionJoueur;
    }

    public void setPositionJoueur(Coordonnee positionJoueur) {
        this.positionJoueur = positionJoueur;
    }
}