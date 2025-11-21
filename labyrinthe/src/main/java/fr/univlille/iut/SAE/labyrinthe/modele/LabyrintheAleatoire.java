package fr.univlille.iut.SAE.labyrinthe.modele;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Labyrinthe aléatoire simple :
 * - Crée un chemin garanti de l'entrée à la sortie
 * - Ajoute des murs selon un pourcentage
 */
public class LabyrintheAleatoire extends LabyrintheModele implements Serializable {

    private int pourcentageMur;

    public LabyrintheAleatoire(int largeur, int hauteur, int pourcentageMur) {
        super(largeur, hauteur);
        this.pourcentageMur = pourcentageMur;
        genererLaby();
    }

    public LabyrintheAleatoire(int largeur, int hauteur, int pourcentageMur, int etapeActuelle, int niveauDefi) {
        super(largeur, hauteur, etapeActuelle, niveauDefi);
        this.pourcentageMur = pourcentageMur;
        genererLaby();
    }


    @Override
    public void genererLaby() {
        Random r = (rand != null) ? rand : new Random();

        // 1) Tout ouvert
        for (int i = 0; i < murVerticaux.length; i++)
            for (int j = 0; j < murVerticaux[i].length; j++)
                murVerticaux[i][j] = false;

        for (int i = 0; i < murHorizontaux.length; i++)
            for (int j = 0; j < murHorizontaux[i].length; j++)
                murHorizontaux[i][j] = false;

        // 2) Générer un chemin garanti du haut-gauche à la sortie
        List<Coordonnee> chemin = new ArrayList<>();
        int x = 0, y = 0;
        chemin.add(new Coordonnee(x, y));
        while (x < hauteur - 1 || y < largeur - 1) {
            boolean peutBas = x < hauteur - 1;
            boolean peutDroite = y < largeur - 1;
            if (peutBas && peutDroite) {
                if (r.nextBoolean()) x++; else y++;
            } else if (peutBas) {
                x++;
            } else {
                y++;
            }
            chemin.add(new Coordonnee(x, y));
        }

        // 3) Ajouter des murs aléatoires hors du chemin
        for (int i = 0; i < hauteur; i++) {
            for (int j = 0; j < largeur; j++) {
                Coordonnee c = new Coordonnee(i, j);
                if (chemin.contains(c)) continue; // ne pas bloquer le chemin

                // Plus de chance d'avoir un mur : on peut créer vertical et horizontal
                if (r.nextInt(100) < pourcentageMur) {
                    if (j > 0 && r.nextBoolean()) murVerticaux[j - 1][i] = true;
                    if (i > 0 && r.nextBoolean()) murHorizontaux[i - 1][j] = true;
                }
            }
        }

        // 4) Définir entrée / sortie / joueur
        this.entree = new Coordonnee(0, 0);
        this.positionJoueur = new Coordonnee(0, 0);
        this.sortie = new Coordonnee(hauteur - 1, largeur - 1);

        notifyObservers();
    }


    public int getPourcentageMur() { return pourcentageMur; }
    public void setPourcentageMur(int pourcentageMur) { this.pourcentageMur = pourcentageMur; }
}