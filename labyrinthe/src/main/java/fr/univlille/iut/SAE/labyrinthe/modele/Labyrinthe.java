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
        this.entree = new Coordonne(0,0);
        this.sortie = null;
        this.positionJoueur = new Coordonne(0,0);
    }

    public Labyrinthe(boolean[][]laby, int largeur, int hauteur){
        this.laby = laby;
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
                else if(this.laby[i][j]==true){
                    lab=lab+"□";
                }else{
                    lab=lab+"■";

                }
            }
            lab=lab+"\n";
        }
        return lab;
    }

    public boolean[][] genererLaby(double pourcentageMur, int largeur, int hauteur) {
        boolean[][] lab = new boolean[largeur][hauteur];
        Random rand = new Random();

        int l = 0;
        int w = 0;
        lab[l][w] = true;

        while (l != largeur - 1 || w != hauteur - 1) {
            int direction = rand.nextInt(2);
            if (direction == 0 && l < largeur - 1) {
                l++;
            } else if (direction == 1 && w < hauteur - 1) {
                w++;
            }
            lab[l][w] = true;
        }
        for (int i = 0; i < largeur; i++) {
            for (int j = 0; j < hauteur; j++) {
                if (!lab[i][j]) {
                    double randomValue = rand.nextDouble();
                    lab[i][j] = randomValue > pourcentageMur;
                }
            }
        }

        return lab;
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