package fr.univlille.iut.SAE.labyrinthe.modele;
import fr.univlille.iut.SAE.labyrinthe.vue.JeuObservateur;

import java.util.*;

public class LabyrintheModele implements Labyrinthe {
    private boolean[][] grille;
    private int largeur;
    private int hauteur;
    private int pourcentageMur;
    private Coordonnee entree;
    private Coordonnee sortie;
    private Coordonnee positionJoueur;
    Random rand = new Random();
    private List<JeuObservateur> observables;



    public LabyrintheModele(int largeur, int hauteur, int pourcentageMur){
        this.largeur = largeur;
        this.hauteur = hauteur;
        this.pourcentageMur = pourcentageMur;
        this.entree = new Coordonnee(0,0);
        this.sortie = null;
        this.positionJoueur = new Coordonnee(0,0);
        this.grille = new boolean[largeur][hauteur];
        this.observables = new ArrayList<>();

    }

    public LabyrintheModele(boolean[][]laby, int largeur, int hauteur){
        this.grille = laby;
        this.largeur=largeur;
        this.hauteur=hauteur;
    }


    @Override
    public void add(JeuObservateur observateur) {
        this.observables.add(observateur);
    }

    @Override
    public void remove(JeuObservateur observateur) {
        this.observables.remove(observateur);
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

    public void seDeplacer(String direction) {
        int x = positionJoueur.getX();
        int y = positionJoueur.getY();
        int newX = x;
        int newY = y;

        switch (direction.toLowerCase()) {
            case "haut":
                newY -= 1;
                System.out.println("haut");
                break;
            case "bas":
                newY += 1;
                System.out.println("bas");
                break;
            case "gauche":
                newX -= 1;
                System.out.println("gauche");
                break;
            case "droite":
                newX += 1;
                System.out.println("droite");
                break;
            default:
                return;
        }

        // Vérifie que les nouvelles coordonnées sont dans la grille
        if (newX < 0 || newY < 0 || newX >= largeur || newY >= hauteur) {
            return;
        }

        // Vérifie que ce n’est pas un mur
        if (grille[newX][newY]) {
            return;
        }

        // Mise à jour de la position
        positionJoueur.setX(newX);
        positionJoueur.setY(newY);
        notifyObservers();
    }

    public boolean estReussi() {
        return getPositionJoueur().equals(getSortie());
    }

    @Override
    public String toString() {
        return ", largeur=" + largeur +
                ", hauteur=" + hauteur +
                ", pourcentageMur=" + pourcentageMur +
                '}';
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

    public int getPourcentageMur() {
        return pourcentageMur;
    }


    public void setPourcentageMur(int pourcentageMur) {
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

    public List<JeuObservateur> getObservables() {
        return observables;
    }

    public void notifyObservers() {
        for (JeuObservateur observateur : observables) {
            observateur.update(this);
        }
    }
}