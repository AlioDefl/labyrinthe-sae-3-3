package fr.univlille.iut.SAE.labyrinthe.modele;

import java.io.Serializable;
import java.util.*;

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

        viderMurs();
        placerEntreeSortie();

        int nbCases = hauteur * largeur;
        int nbMursCibles = (nbCases * pourcentageMur) / 100;

        ajouterMursAleatoiresSansCouperConnexite(nbMursCibles);

        notifyObservers();
    }

    private void viderMurs() {
        for (boolean[] l : murVerticaux) Arrays.fill(l, false);
        for (boolean[] l : murHorizontaux) Arrays.fill(l, false);
    }

    private void placerEntreeSortie() {
        this.entree = new Coordonnee(0, 0);
        this.positionJoueur = new Coordonnee(0, 0);
        this.sortie = new Coordonnee(hauteur - 1, largeur - 1);
    }

    private void ajouterMursAleatoiresSansCouperConnexite(int nbMursCibles) {

        Random r = (rand != null) ? rand : new Random();
        int mursAjoutes = 0;

        List<int[]> mursCandidats = genererListeMursCandidats();
        Collections.shuffle(mursCandidats, r);

        for (int[] m : mursCandidats) {
            if (mursAjoutes >= nbMursCibles) break;

            int type = m[0]; // 0 = horizontal, 1 = vertical
            int i = m[1];
            int j = m[2];

            // Déjà mur → ignore
            if (type == 0 && murHorizontaux[i][j]) continue;
            if (type == 1 && murVerticaux[j][i]) continue;

            placerMur(type, i, j, true);

            // Vérification : toute la grille reste accessible ?
            if (toutAccessibleDepuisEntree()) {
                mursAjoutes++;
            } else {
                // Sinon on annule
                placerMur(type, i, j, false);
            }
        }
    }

    private void placerMur(int type, int i, int j, boolean valeur) {
        if (type == 0) murHorizontaux[i][j] = valeur;
        else murVerticaux[j][i] = valeur;
    }

    private List<int[]> genererListeMursCandidats() {
        List<int[]> liste = new ArrayList<>();

        for (int i = 0; i < murHorizontaux.length; i++) {
            for (int j = 0; j < murHorizontaux[i].length; j++) {
                liste.add(new int[]{0, i, j});
            }
        }
        for (int j = 0; j < murVerticaux.length; j++) {
            for (int i = 0; i < murVerticaux[j].length; i++) {
                liste.add(new int[]{1, i, j});
            }
        }
        return liste;
    }


    private boolean toutAccessibleDepuisEntree() {

        boolean[][] visite = new boolean[hauteur][largeur];
        Queue<Coordonnee> q = new LinkedList<>();

        q.add(new Coordonnee(0, 0));
        visite[0][0] = true;

        while (!q.isEmpty()) {
            Coordonnee c = q.poll();
            int i = c.getX();
            int j = c.getY();

            if (i > 0 && !murHorizontaux[i - 1][j] && !visite[i - 1][j]) {
                visite[i - 1][j] = true;
                q.add(new Coordonnee(i - 1, j));
            }
            if (i < hauteur - 1 && !murHorizontaux[i][j] && !visite[i + 1][j]) {
                visite[i + 1][j] = true;
                q.add(new Coordonnee(i + 1, j));
            }
            if (j > 0 && !murVerticaux[j - 1][i] && !visite[i][j - 1]) {
                visite[i][j - 1] = true;
                q.add(new Coordonnee(i, j - 1));
            }
            if (j < largeur - 1 && !murVerticaux[j][i] && !visite[i][j + 1]) {
                visite[i][j + 1] = true;
                q.add(new Coordonnee(i, j + 1));
            }
        }

        for (int a = 0; a < hauteur; a++)
            for (int b = 0; b < largeur; b++)
                if (!visite[a][b])
                    return false;

        return true;
    }


    public int getPourcentageMur() { return pourcentageMur; }
    public void setPourcentageMur(int pourcentageMur) { this.pourcentageMur = pourcentageMur; }
}
