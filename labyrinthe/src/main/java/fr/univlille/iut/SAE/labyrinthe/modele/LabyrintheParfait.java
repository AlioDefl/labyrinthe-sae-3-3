package fr.univlille.iut.SAE.labyrinthe.modele;

import java.io.Serializable;
import java.util.*;


public class LabyrintheParfait extends LabyrintheModele implements Serializable {

    private int distanceMinimale;

    /**
     * Constructeur pour créer un labyrinthe parfait avec dimensions et distance minimale.
     *
     * @param largeur largeur de la grille
     * @param hauteur hauteur de la grille
     * @param distanceMinimale distance minimale entre l'entrée et la sortie
     */
    public LabyrintheParfait(int largeur, int hauteur, int distanceMinimale) {
        super(largeur, hauteur);
        this.distanceMinimale = distanceMinimale;

        //Initialisation des murs
        initialiserMurs(largeur, hauteur);
        genererLaby();
        //Positionner entrée et sortie random
        this.entree = new Coordonnee(RAND.nextInt(hauteur), RAND.nextInt(largeur));
        //Positionner le joueur à l'entrée
        this.positionJoueur = new Coordonnee(entree.getX(), entree.getY());
        Coordonnee tempSortie = new Coordonnee(RAND.nextInt(hauteur), RAND.nextInt(largeur));
        while(entree.distance(tempSortie) < distanceMinimale){
            tempSortie = new Coordonnee(RAND.nextInt(hauteur), RAND.nextInt(largeur));
        }
        this.sortie = tempSortie;
    }

    public LabyrintheParfait(int largeur, int hauteur,int distanceMinimale,  int etapeActuelle, int niveauDefi) {
        this(largeur, hauteur, distanceMinimale);
        this.etapeActuelle = etapeActuelle;
        this.niveauDefi = niveauDefi;

    }


    /**
     * Constructeur pour créer un labyrinthe existant à partir d'une grille donnée.
     *
     * @param laby    la grille de labyrinthe
     * @param largeur largeur de la grille
     * @param hauteur hauteur de la grille
     */
    public LabyrintheParfait(boolean[][] laby, int largeur, int hauteur, int distanceMinimale, int etapeActuelle, int niveauDefi) {
        super(laby, largeur, hauteur);
        this.distanceMinimale = distanceMinimale;
        this.etapeActuelle = etapeActuelle;
        this.niveauDefi = niveauDefi;
        initialiserMurs(largeur, hauteur);
        genererLaby();
        //Positionner entrée et sortie random
        this.entree = new Coordonnee(RAND.nextInt(hauteur), RAND.nextInt(largeur));
        Coordonnee tempSortie = new Coordonnee(RAND.nextInt(hauteur), RAND.nextInt(largeur));
        while(entree.distance(tempSortie) < distanceMinimale){
            tempSortie = new Coordonnee(RAND.nextInt(hauteur), RAND.nextInt(largeur));
        }
        this.sortie = tempSortie;
    }


    // Getters et setters
    public int getDistanceMinimale() {
        return distanceMinimale;
    }

    public void setDistanceMinimale(int distanceMinimale) {
        this.distanceMinimale = distanceMinimale;
    }




    /**
     *
     * @param ligne
     * @param colonne
     * @param ligne1
     * @param colonne1
     * @return true s'il y a un mur entre la cellule située entre la cellule à la
     *         position (ligne,colonne) et la cellule à la position
     *         (ligne1,colonne1), false sinon
     * @throws 'exception RuntimeException si les positions indiquées
     *                     ne sont pas adjacentes
     */
    public boolean estMur(int ligne, int colonne, int ligne1, int colonne1) {

        if (!adjacent(ligne, colonne, ligne1, colonne1))
            throw new RuntimeException();

        if (!positionCorrecte(ligne, colonne) || !positionCorrecte(ligne1, colonne1)) {
            return true;
        }

        if (colonne == colonne1) {
            return murHorizontaux[Math.min(ligne,ligne1)][colonne];
        }
        if (ligne == ligne1) {
            return murVerticaux[Math.min(colonne,colonne1)][ligne];
        }
        return true;
    }

    private boolean positionCorrecte(int ligne, int colonne) {
        return ligne >= 0 && ligne < hauteur && colonne >= 0 && colonne < largeur;
    }

    private boolean adjacent(int ligne, int colonne, int ligne1, int colonne1) {
        return (ligne == ligne1 && (colonne == colonne1 - 1 || colonne == colonne1 + 1))
                || (colonne == colonne1 && (ligne == ligne1 - 1 || ligne == ligne1 + 1));
    }




    public void genererLaby() {
        boolean[][] visite = new boolean[hauteur][largeur];
        Stack<Coordonnee> pile = new Stack<>();

        Coordonnee start = new Coordonnee(RAND.nextInt(hauteur), RAND.nextInt(largeur));
        pile.push(start);
        visite[start.getX()][start.getY()] = true;

        while (!pile.isEmpty()) {
            Coordonnee current = pile.peek();
            List<Coordonnee> voisinsNonVisites = voisins(current.getX(), current.getY()).stream()
                    .filter(c -> !visite[c.getX()][c.getY()])
                    .toList();

            if (!voisinsNonVisites.isEmpty()) {
                Coordonnee next = voisinsNonVisites.get(RAND.nextInt(voisinsNonVisites.size()));
                enleverMurs(current.getX(), current.getY(), next.getX(), next.getY());
                visite[next.getX()][next.getY()] = true;
                pile.push(next);
            } else {
                pile.pop();
            }
        }
    }





}