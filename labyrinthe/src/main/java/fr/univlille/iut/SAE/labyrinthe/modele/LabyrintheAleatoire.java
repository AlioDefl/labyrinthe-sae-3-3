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
        genererLaby();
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
        genererLaby();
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
        genererLaby();
    }

    @Override
    public void genererLaby() {
        LabyrintheParfait labyParfait = new LabyrintheParfait(largeur, hauteur, 0);
        boolean[][] murVerticaux = labyParfait.getMurVerticaux();
        boolean[][] murHorizontaux = labyParfait.getMurHorizontaux();


        // --- Densité de murs ---
        int totalMursVert = (largeur - 1) * hauteur;
        int totalMursHori = (hauteur - 1) * largeur;
        int totalMurs = totalMursVert + totalMursHori;

        int mursCibles = (int) (totalMurs * (pourcentageMur / 100.0));

        List<int[]> mursRetires = new ArrayList<>();

        for (int c = 0; c < largeur - 1; c++) {
            for (int l = 0; l < hauteur; l++) {
                if (!murVerticaux[c][l]) mursRetires.add(new int[]{0, c, l});
            }
        }

        for (int l = 0; l < hauteur - 1; l++) {
            for (int c = 0; c < largeur; c++) {
                if (!murHorizontaux[l][c]) mursRetires.add(new int[]{1, l, c});
            }
        }

        while (mursRetires.size() > mursCibles) {
            int idx = RAND.nextInt(mursRetires.size());
            int[] m = mursRetires.remove(idx);

            if (m[0] == 0) murVerticaux[m[1]][m[2]] = true;
            else murHorizontaux[m[1]][m[2]] = true;
        }
    }








    public int getPourcentageMur() { return pourcentageMur; }
    public void setPourcentageMur(int pourcentageMur) { this.pourcentageMur = pourcentageMur; }



}