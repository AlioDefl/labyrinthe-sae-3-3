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

    /**
     * Constructeur pour créer un labyrinthe parfait avec dimensions, distance minimale, étape et niveau de défi.
     *
     * @param largeur largeur de la grille
     * @param hauteur hauteur de la grille
     * @param distanceMinimale distance minimale entre l'entrée et la sortie
     * @param etapeActuelle l'étape actuelle du labyrinthe
     * @param niveauDefi le niveau de défi du labyrinthe
     */
    public LabyrintheParfait(int largeur, int hauteur,int distanceMinimale,  int etapeActuelle, int niveauDefi) {
        this(largeur, hauteur, distanceMinimale);
        this.etapeActuelle = etapeActuelle;
        this.niveauDefi = niveauDefi;

    }


    /**
     * Constructeur pour créer un labyrinthe existant à partir d'une grille donnée.
     *
     * @param laby la grille de labyrinthe
     * @param largeur largeur de la grille
     * @param hauteur hauteur de la grille
     * @param distanceMinimale distance minimale entre l'entrée et la sortie
     * @param etapeActuelle l'étape actuelle du labyrinthe
     * @param niveauDefi le niveau de défi du labyrinthe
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


    public int getDistanceMinimale() {
        return distanceMinimale;
    }

    public void setDistanceMinimale(int distanceMinimale) {
        this.distanceMinimale = distanceMinimale;
    }


    /**
     * Vérifie s'il y a un mur entre deux cellules adjacentes.
     *
     * @param ligne ligne de la première cellule
     * @param colonne colonne de la première cellule
     * @param ligne1 ligne de la deuxième cellule
     * @param colonne1 colonne de la deuxième cellule
     * @return true s'il y a un mur entre les deux cellules, false sinon
     * @throws RuntimeException si les positions indiquées ne sont pas adjacentes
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

    /**
     * Vérifie si une position est correcte dans la grille.
     *
     * @param ligne ligne de la position
     * @param colonne colonne de la position
     * @return true si la position est valide, false sinon
     */
    private boolean positionCorrecte(int ligne, int colonne) {
        return ligne >= 0 && ligne < hauteur && colonne >= 0 && colonne < largeur;
    }

    /**
     * Vérifie si deux cellules sont adjacentes.
     *
     * @param ligne ligne de la première cellule
     * @param colonne colonne de la première cellule
     * @param ligne1 ligne de la deuxième cellule
     * @param colonne1 colonne de la deuxième cellule
     * @return true si les cellules sont adjacentes, false sinon
     */
    private boolean adjacent(int ligne, int colonne, int ligne1, int colonne1) {
        return (ligne == ligne1 && (colonne == colonne1 - 1 || colonne == colonne1 + 1))
                || (colonne == colonne1 && (ligne == ligne1 - 1 || ligne == ligne1 + 1));
    }


    /**
     * Génère le labyrinthe parfait en utilisant l'algorithme de parcours en profondeur (DFS).
     * Crée un arbre couvrant en supprimant les murs entre les cellules visitées.
     */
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