package fr.univlille.iut.SAE.labyrinthe.modele;
import fr.univlille.iut.SAE.labyrinthe.modele.JeuObservateur;

import java.io.Serializable;
import java.util.*;

public class LabyrintheModele implements Labyrinthe, Serializable {
    private boolean[][] grille;
    private int largeur;
    private int hauteur;
    private int pourcentageMur;
    private boolean[][] murVerticaux;
    private boolean[][] murHorizontaux;
    private Coordonnee entree;
    private Coordonnee sortie;
    private Coordonnee positionJoueur;
    transient Random rand = new Random();
    private transient List<JeuObservateur> observables;
    private boolean reussi;
    public static final Random RAND = new Random();
    public int etapeActuelle;
    public int niveauDefi;
    /**
     * Constructeur principal pour créer un labyrinthe vide avec dimensions et densité de murs.
     *
     * @param largeur       largeur de la grille
     * @param hauteur       hauteur de la grille
     * @param pourcentageMur pourcentage de murs à ajouter
     */
    public LabyrintheModele(int largeur, int hauteur, int pourcentageMur) {
        this.largeur = largeur;
        this.hauteur = hauteur;
        this.pourcentageMur = pourcentageMur;
        this.entree = new Coordonnee(0, 0);
        this.sortie = new Coordonnee(hauteur - 1, largeur - 1); // ligne = hauteur-1, colonne = largeur-1
        this.positionJoueur = new Coordonnee(0, 0);
        this.grille = new boolean[largeur][hauteur];
        this.observables = new ArrayList<>();
        this.reussi = false;
        this.murVerticaux = new boolean[largeur - 1][hauteur];
        this.murHorizontaux = new boolean[hauteur - 1][largeur];

        initialiserMurs(largeur, hauteur);
        genererLaby();
    }

    public LabyrintheModele(int largeur, int hauteur, int pourcentageMur, int etapeActuelle, int niveauDefi) {
        this.largeur = largeur;
        this.hauteur = hauteur;
        this.pourcentageMur = pourcentageMur;
        this.entree = new Coordonnee(0, 0);
        this.sortie = new Coordonnee(hauteur - 1, largeur - 1); // ligne = hauteur-1, colonne = largeur-1
        this.positionJoueur = new Coordonnee(0, 0);
        this.grille = new boolean[largeur][hauteur];
        this.observables = new ArrayList<>();
        this.reussi = false;
        this.murVerticaux = new boolean[largeur - 1][hauteur];
        this.murHorizontaux = new boolean[hauteur - 1][largeur];
        this.etapeActuelle = etapeActuelle;
        this.niveauDefi = niveauDefi;
        initialiserMurs(largeur, hauteur);
        genererLaby();
    }

    public int getEtapeActuelle() {
        return etapeActuelle;
    }

    /**
     * Constructeur pour créer un labyrinthe existant à partir d'une grille donnée.
     *
     * @param laby    la grille de labyrinthe
     * @param largeur largeur de la grille
     * @param hauteur hauteur de la grille
     */
    public LabyrintheModele(boolean[][] laby, int largeur, int hauteur) {
        this.grille = laby;
        this.largeur=largeur;
        this.hauteur=hauteur;
        this.observables = new ArrayList<>();
        this.rand = new Random();
        this.murVerticaux = new boolean[largeur - 1][hauteur];
        this.murHorizontaux = new boolean[hauteur - 1][largeur];

        initialiserMurs(largeur, hauteur);
    }

    //Initialiser tout les murs a false
    public void initialiserMurs(int largeur, int longueur){
        for (int i = 0; i < largeur - 1; i++) {
            for (int j = 0; j < hauteur; j++) {
                murVerticaux[i][j] = true;
            }
        }
        for (int i = 0; i < hauteur - 1; i++) {
            for (int j = 0; j < largeur; j++) {
                murHorizontaux[i][j] = true;
            }
        }

    }

    public void setEtapeActuelle(int etapeActuelle) {
        this.etapeActuelle = etapeActuelle;
    }

    public int getNiveauDefi() {
        return niveauDefi;
    }

    public void setNiveauDefi(int niveauDefi) {
        this.niveauDefi = niveauDefi;
    }


    public boolean[][] getMurVerticaux() {
        return murVerticaux;
    }

    public void setMurVerticaux(boolean[][] murVerticaux) {
        this.murVerticaux = murVerticaux;
    }

    public boolean[][] getMurHorizontaux() {
        return murHorizontaux;
    }

    public void setMurHorizontaux(boolean[][] murHorizontaux) {
        this.murHorizontaux = murHorizontaux;
    }

    public Random getRand() {
        return rand;
    }

    public void setRand(Random rand) {
        this.rand = rand;
    }

    public void setObservables(List<JeuObservateur> observables) {
        this.observables = observables;
    }

    public boolean isReussi() {
        return reussi;
    }

    public void setReussi(boolean reussi) {
        System.out.println("LabyrintheModele: changement de reussi de " + this.reussi + " à " + reussi);
        this.reussi = reussi;
        System.out.println("LabyrintheModele: reussi est maintenant " + this.reussi);
        this.positionJoueur = new Coordonnee(0, 0);
    }

    @Override
    public void add(JeuObservateur observateur) {
        this.observables.add(observateur);
    }

    @Override
    public void remove(JeuObservateur observateur) {
        this.observables.remove(observateur);
    }



    /**
     * Génère un labyrinthe aléatoire en creusant des chemins et ajoutant des murs.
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


    //Algorithme de génération de labyrinthe Parfait
    public void enleverMurs(int ligne1, int colonne1, int ligne2, int colonne2){
        if(estMur(ligne1, colonne1, ligne2, colonne2)){
            if(ligne1 == ligne2){
                murVerticaux[Math.min(colonne1,colonne2)][ligne1] = false;
            } else if (colonne1 == colonne2) {
                murHorizontaux[Math.min(ligne1,ligne2)][colonne1] = false;
            }
        }

    }

    public List<Coordonnee> voisins(int ligne, int colonne){
        List<Coordonnee> listeVoisins = new ArrayList<>();
        if(ligne > 0) listeVoisins.add(new Coordonnee(ligne -1, colonne));
        if(ligne < hauteur -1) listeVoisins.add(new Coordonnee(ligne +1, colonne));
        if(colonne > 0) listeVoisins.add(new Coordonnee(ligne, colonne -1));
        if(colonne < largeur -1) listeVoisins.add(new Coordonnee(ligne, colonne +1));
        return listeVoisins;

    }

    @Override
    public void genererLaby() {

        int totalMurs = compterMurs(); // total murs restants après génération
        int mursASupprimer = (int)(totalMurs * ((100 - pourcentageMur) / 100.0));
        for (int i = 0; i < mursASupprimer; i++) {
            retirerMurAleatoire();
        }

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

    private int compterMurs() {
        int count = 0;
        for (int i = 0; i < largeur - 1; i++) {
            for (int j = 0; j < hauteur; j++) {
                if (murVerticaux[i][j]) count++;
            }
        }
        for (int i = 0; i < hauteur - 1; i++) {
            for (int j = 0; j < largeur; j++) {
                if (murHorizontaux[i][j]) count++;
            }
        }
        return count;
    }



    private void retirerMurAleatoire() {
        boolean murRetire = false;
        while (!murRetire) {
            int x = RAND.nextInt(largeur);
            int y = RAND.nextInt(hauteur);
            if (RAND.nextBoolean()) {
                if (x < largeur - 1 && murVerticaux[x][y]) {
                    murVerticaux[x][y] = false;
                    murRetire = true;
                }
            } else {
                if (y < hauteur - 1 && murHorizontaux[y][x]) {
                    murHorizontaux[y][x] = false;
                    murRetire = true;
                }
            }
        }


    }








    /**
     * Déplace le joueur dans la direction spécifiée.
     *
     * @param direction direction du déplacement ("haut", "bas", "gauche", "droite")
     */
    public void seDeplacer(String direction) {
        System.out.println("Déplacement vers: " + direction);

        int ligne = positionJoueur.getX();
        int colonne = positionJoueur.getY();

        switch (direction.toLowerCase()) {
            case "haut":
                if (ligne > 0 && !estMur(ligne, colonne, ligne - 1, colonne)) {
                    positionJoueur.setX(ligne - 1);
                }
                break;

            case "bas":
                System.out.println("Position avant déplacement: (" + ligne + ", " + colonne + ")");
                if (ligne < hauteur - 1 && !estMur(ligne, colonne, ligne + 1, colonne)) {
                    positionJoueur.setX(ligne + 1);
                }
                break;

            case "gauche":
                if (colonne > 0 && !estMur(ligne, colonne, ligne, colonne - 1)) {
                    positionJoueur.setY(colonne - 1);
                }
                break;

            case "droite":
                if (colonne < largeur - 1 && !estMur(ligne, colonne, ligne, colonne + 1)) {
                    positionJoueur.setY(colonne + 1);
                }
                break;

            default:
                throw new IllegalArgumentException("Direction invalide: " + direction);
        }

        notifyObservers();
    }


    /**
     * Vérifie si le joueur a atteint la sortie.
     *
     * @return true si le joueur est arrivé à la sortie
     */
    public boolean estReussi() {
        return getPositionJoueur().equals(getSortie());
    }

    /**
     * Notifie tous les observateurs que le labyrinthe a changé.
     */
    public void notifyObservers() {
        List<JeuObservateur> copie = new ArrayList<>(observables);
        for (JeuObservateur obs : copie) {
            obs.update(this);
        }
    }


    // Getters et setters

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

    
    /**
     * Réinitialise les observateurs après le chargement
     */
    public void reinitialiserObservateurs() {
        if (observables == null) {
            observables = new ArrayList<>();
        }
        if (rand == null) {
            rand = new Random();
        }
    }
}