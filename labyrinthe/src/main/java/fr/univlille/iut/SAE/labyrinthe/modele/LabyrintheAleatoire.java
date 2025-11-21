package fr.univlille.iut.SAE.labyrinthe.modele;

import java.io.Serializable;
import java.util.*;

/**
 * Génère et représente un labyrinthe aléatoire basé sur une grille de dimensions
 * hauteur x largeur. Le labyrinthe est représenté par deux tableaux de murs
 * (horizontaux et verticaux) et veille à conserver la connexité de la grille
 * (toutes les cases doivent rester accessibles depuis l'entrée).
 *
 * Le pourcentage de murs correspond à la proportion approximative de murs à
 * ajouter dans la grille (en pourcentage du nombre total de cases). La
 * génération respecte l'entrée en (0,0) et la sortie en (hauteur-1, largeur-1).
 *
 * Note : la génération utilise un champ Random optionnel (rand) s'il est défini,
 * sinon crée un nouveau Random local pour mélanger la liste des murs candidats.
 */
public class LabyrintheAleatoire extends LabyrintheModele implements Serializable {

    private int pourcentageMur;

    /**
     * Crée un labyrinthe aléatoire et déclenche immédiatement la génération.
     *
     * @param largeur largeur (nombre de colonnes) de la grille
     * @param hauteur hauteur (nombre de lignes) de la grille
     * @param pourcentageMur pourcentage (0-100) visé de murs à ajouter par rapport au
     *                        nombre total de cases
     */
    public LabyrintheAleatoire(int largeur, int hauteur, int pourcentageMur) {
        super(largeur, hauteur);
        this.pourcentageMur = pourcentageMur;
        genererLaby();
    }

    /**
     * Crée un labyrinthe aléatoire en initialisant également l'état lié au défi
     * (étape actuelle et niveau) puis déclenche la génération.
     *
     * @param largeur largeur (nombre de colonnes) de la grille
     * @param hauteur hauteur (nombre de lignes) de la grille
     * @param pourcentageMur pourcentage (0-100) visé de murs à ajouter par rapport au
     *                        nombre total de cases
     * @param etapeActuelle étape actuelle du défi (utilisée par la logique de jeu)
     * @param niveauDefi niveau du défi (utilisé par la logique de jeu)
     */
    public LabyrintheAleatoire(int largeur, int hauteur, int pourcentageMur, int etapeActuelle, int niveauDefi) {
        super(largeur, hauteur, etapeActuelle, niveauDefi);
        this.pourcentageMur = pourcentageMur;
        genererLaby();
    }

    /**
     * Initialise ou régénère entièrement le labyrinthe :
     * - vide toutes les structures de murs,
     * - place l'entrée et la sortie,
     * - calcule le nombre cible de murs en fonction du pourcentage demandé,
     * - ajoute des murs aléatoires tout en garantissant que la grille reste
     *   totalement connective (toutes les cases accessibles depuis l'entrée),
     * - notifie les observateurs du modèle après génération.
     */
    @Override
    public void genererLaby() {

        viderMurs();
        placerEntreeSortie();

        int nbCases = hauteur * largeur;
        int nbMursCibles = (nbCases * pourcentageMur) / 100;

        ajouterMursAleatoiresSansCouperConnexite(nbMursCibles);

        notifyObservers();
    }

    /**
     * Vide (désactive) tous les murs horizontaux et verticaux du labyrinthe.
     * Utilisé comme étape initiale lors de la génération pour repartir d'une grille
     * sans murs.
     */
    private void viderMurs() {
        for (boolean[] l : murVerticaux) Arrays.fill(l, false);
        for (boolean[] l : murHorizontaux) Arrays.fill(l, false);
    }

    /**
     * Place l'entrée, la position du joueur et la sortie aux emplacements par défaut :
     * - entrée et positionJoueur : (0, 0)
     * - sortie : (hauteur - 1, largeur - 1)
     *
     * Remarque : les coordonnées sont fournies sous la forme (x, y) où x correspond
     * à l'indice de ligne (hauteur) et y à l'indice de colonne (largeur).
     */
    private void placerEntreeSortie() {
        this.entree = new Coordonnee(0, 0);
        this.positionJoueur = new Coordonnee(0, 0);
        this.sortie = new Coordonnee(hauteur - 1, largeur - 1);
    }

    /**
     * Ajoute aléatoirement des murs jusqu'à atteindre le nombre cible spécifié
     * sans séparer la composante connexe de la grille.
     *
     * Algorithme :
     * - construit la liste des murs candidats (chaque candidat = int[]{type, i, j})
     * - mélange la liste de façon aléatoire
     * - parcourt chaque candidat et tente d'y placer un mur (type 0 = horizontal, 1 = vertical)
     * - après placement, vérifie si toutes les cases restent accessibles depuis l'entrée ;
     *   si oui, le mur est conservé, sinon il est retiré (annulé)
     *
     * Utilise le Random stocké dans le champ rand si présent, sinon un Random local.
     *
     * @param nbMursCibles nombre de murs (approx.) à ajouter sans rompre la connexité
     */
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

    /**
     * Positionne ou supprime un mur selon la valeur fournie.
     *
     * Le paramètre type indique l'orientation :
     * - 0 : mur horizontal -> mis à jour dans murHorizontaux[i][j]
     * - 1 : mur vertical   -> mis à jour dans murVerticaux[j][i]
     *
     * L'inversion d'indices pour les murs verticaux (j, i) reflète la structure
     * interne des tableaux utilisés pour stocker les murs.
     *
     * @param type 0 pour horizontal, 1 pour vertical
     * @param i indice de ligne (ou colonne selon le type) du mur
     * @param j indice de colonne (ou ligne selon le type) du mur
     * @param valeur true pour poser le mur, false pour l'enlever
     */
    private void placerMur(int type, int i, int j, boolean valeur) {
        if (type == 0) murHorizontaux[i][j] = valeur;
        else murVerticaux[j][i] = valeur;
    }

    /**
     * Construit et renvoie la liste de tous les murs candidats sous forme d'entiers
     * compressés : chaque élément est un tableau int[]{type, i, j}.
     *
     * - Les candidats de murs horizontaux sont ajoutés avec type = 0, indices (i, j)
     *   correspondant à la structure murHorizontaux[i][j].
     * - Les candidats de murs verticaux sont ajoutés avec type = 1, indices (i, j)
     *   correspondant à la structure murVerticaux[j][i] (conforme à l'usage dans placerMur).
     *
     * @return liste des murs candidats sous forme de triplets int[]{type, i, j}
     */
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

    /**
     * Vérifie que toutes les cases de la grille sont accessibles depuis l'entrée (0,0).
     *
     * Méthode :
     * - effectue une recherche en largeur (BFS) à partir de la case d'entrée,
     * - considère qu'un déplacement entre deux cases adjacentes est possible seulement si
     *   il n'existe pas de mur entre elles (vérification via murHorizontaux et murVerticaux),
     * - marque les cases visitées et, à la fin, retourne true si toutes les cases ont été visitées.
     *
     * Attention sur les tests de murs :
     * - déplacement vers le haut : interdit si murHorizontaux[i-1][j] est true
     * - déplacement vers le bas  : interdit si murHorizontaux[i][j]   est true
     * - déplacement vers la gauche: interdit si murVerticaux[j-1][i] is true
     * - déplacement vers la droite: interdit si murVerticaux[j][i]   is true
     *
     * @return true si toutes les cases sont atteignables depuis l'entrée, false sinon
     */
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
