package fr.univlille.iut.SAE.labyrinthe.modele;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Stack;

/**
 * Représente un labyrinthe dans le jeu.
 * <p>
 * Le labyrinthe possède une grille, des murs horizontaux et verticaux,
 * une entrée, une sortie et une position de joueur. Il peut être généré
 * aléatoirement, observé par des {@link JeuObservateur} et le joueur peut s'y déplacer.
 * </p>
 */
public class LabyrintheAleatoire extends LabyrintheModele implements Serializable {

    private int pourcentageMur;

    /**
     * Constructeur principal pour créer un labyrinthe vide avec dimensions et densité de murs.
     *
     * @param largeur       largeur de la grille
     * @param hauteur       hauteur de la grille
     * @param pourcentageMur pourcentage de murs à ajouter
     */
    public LabyrintheAleatoire(int largeur, int hauteur, int pourcentageMur) {
        super(largeur, hauteur);
        this.pourcentageMur = pourcentageMur;
    }

    /**
     * Constructeur avec étape et niveau de défi spécifiques.
     *
     * @param largeur       largeur du labyrinthe
     * @param hauteur       hauteur du labyrinthe
     * @param pourcentageMur pourcentage de murs
     * @param etapeActuelle numéro de l'étape actuelle
     * @param niveauDefi    numéro du défi
     */
    public LabyrintheAleatoire(int largeur, int hauteur, int pourcentageMur, int etapeActuelle, int niveauDefi) {
        super(largeur, hauteur, etapeActuelle, niveauDefi);
        this.pourcentageMur = pourcentageMur;
    }

    /**
     * Constructeur pour créer un labyrinthe existant à partir d'une grille donnée.
     *
     * @param laby    la grille de labyrinthe
     * @param largeur largeur de la grille
     * @param hauteur hauteur de la grille
     */
    public LabyrintheAleatoire(boolean[][] laby, int largeur, int hauteur) {
        super(laby, largeur, hauteur);
        initialiserMurs(largeur, hauteur);
    }

    @Override
    public void genererLaby() {
        initialiserMurs(largeur, hauteur);
        genererLabyrintheAleatoire(pourcentageMur);
    }

    private void genererLabyrintheAleatoire(int pourcentageMur) {
        int totalCells = largeur * hauteur;
        int wallsToAdd = (totalCells * pourcentageMur) / 100;

        Random rand = new Random();

        while (wallsToAdd > 0) {
            int x = rand.nextInt(largeur);
            int y = rand.nextInt(hauteur);

            if ((x == entree.getX() && y == entree.getY()) || (x == sortie.getX() && y == sortie.getY())) {
                continue; // Ne pas placer de mur à l'entrée ou à la sortie
            }

            if (!grille[x][y]) {
                grille[x][y] = true; // Placer un mur
                wallsToAdd--;
            }
        }
    }

    public int getPourcentageMur() { return pourcentageMur; }
    public void setPourcentageMur(int pourcentageMur) { this.pourcentageMur = pourcentageMur; }



}