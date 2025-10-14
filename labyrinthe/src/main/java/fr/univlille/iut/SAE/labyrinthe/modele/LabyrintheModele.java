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
    private boolean reussi;

    public LabyrintheModele(int largeur, int hauteur, int pourcentageMur){
        this.largeur = largeur;
        this.hauteur = hauteur;
        this.pourcentageMur = pourcentageMur;
        this.entree = new Coordonnee(0,0);
        this.sortie = new Coordonnee(largeur-1,hauteur-1);
        this.positionJoueur = new Coordonnee(0,0);
        this.grille = new boolean[largeur][hauteur];
        this.observables = new ArrayList<>();
        this.reussi = false;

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

    public void genererLaby() {
        this.grille = new boolean[largeur][hauteur]; // recrée correctement la grille

        Random rand = new Random();

        for (int i = 0; i < largeur; i++) {
            for (int j = 0; j < hauteur; j++) {
                grille[i][j] = false;
            }
        }

        int x = 0;
        int y = 0;
        while (x != largeur - 1 || y != hauteur - 1) {
            if (x == largeur - 1) {
                y++;
            } else if (y == hauteur - 1) {
                x++;
            } else if (rand.nextBoolean()) {
                x++;
            } else {
                y++;
            }
            grille[x][y] = false;
        }

        int nbCases = largeur * hauteur;
        int nbMurs = nbCases * pourcentageMur / 100;
        int mursPlaces = 0;

        while (mursPlaces < nbMurs) {
            int rx = rand.nextInt(largeur);
            int ry = rand.nextInt(hauteur);

            if ((rx == 0 && ry == 0) || (rx == largeur - 1 && ry == hauteur - 1)) continue;
            if (grille[rx][ry]) continue;

            grille[rx][ry] = true;
            mursPlaces++;
        }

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

    public Random getRand() {
        return rand;
    }

    public boolean isReussi() {
        return reussi;
    }

    public void setRand(Random rand) {
        this.rand = rand;
    }

    public void setObservables(List<JeuObservateur> observables) {
        this.observables = observables;
    }

    public void setReussi(boolean reussi) {
        this.reussi = reussi;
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