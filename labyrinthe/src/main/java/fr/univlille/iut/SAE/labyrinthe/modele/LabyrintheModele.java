package fr.univlille.iut.SAE.labyrinthe.modele;

import fr.univlille.iut.SAE.labyrinthe.modele.JeuObservateur;

import java.io.Serializable;
import java.util.*;

/**
 * Représente un labyrinthe dans le jeu.
 * <p>
 * Le labyrinthe possède une grille, des murs horizontaux et verticaux,
 * une entrée, une sortie et une position de joueur. Il peut être généré
 * aléatoirement, observé par des {@link JeuObservateur} et le joueur peut s'y déplacer.
 * </p>
 */
public abstract class LabyrintheModele implements  Serializable {


    protected int largeur;
    protected int hauteur;
    protected boolean[][] murVerticaux;
    protected boolean[][] murHorizontaux;
    protected Coordonnee entree;
    protected Coordonnee sortie;
    protected Coordonnee positionJoueur;
    transient Random rand = new Random();
    protected transient List<JeuObservateur> observables;
    protected boolean reussi;
    public static final Random RAND = new Random();
    public int etapeActuelle;
    public int niveauDefi;
    protected int coupsRestants = 0;

    public int getCoupsJoues() {
        return coupsJoues;
    }

    public void setCoupsJoues(int coupsJoues) {
        this.coupsJoues = coupsJoues;
    }

    protected int coupsJoues = 0; // Nombre de coups déjà joués



    public int getCoupsRestants() {
        return coupsRestants;
    }

    public void setCoupsRestants(int coupsRestants) {
        this.coupsRestants = coupsRestants;
    }

    public void ajouterCoupsRestants(int nb) {
        this.coupsRestants += nb;
    }



    /**
     * Constructeur principal pour créer un labyrinthe vide avec dimensions et densité de murs.
     *
     * @param largeur       largeur de la grille
     * @param hauteur       hauteur de la grille
     */
    public LabyrintheModele(int largeur, int hauteur) {
        this.largeur = largeur;
        this.hauteur = hauteur;this.entree = new Coordonnee(0, 0);
        this.sortie = new Coordonnee(hauteur - 1, largeur - 1);
        this.positionJoueur = new Coordonnee(0, 0);
        this.observables = new ArrayList<>();
        this.reussi = false;
        this.murVerticaux = new boolean[largeur - 1][hauteur];
        this.murHorizontaux = new boolean[hauteur - 1][largeur];
        this.coupsRestants = largeur * hauteur / 2;

    }

    /**
     * Constructeur avec étape et niveau de défi spécifiques.
     *
     * @param largeur       largeur du labyrinthe
     * @param hauteur       hauteur du labyrinthe
     * @param etapeActuelle numéro de l'étape actuelle
     * @param niveauDefi    numéro du défi
     */
    public LabyrintheModele(int largeur, int hauteur, int etapeActuelle, int niveauDefi) {
        this(largeur, hauteur);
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
    public LabyrintheModele(boolean[][] laby, int largeur, int hauteur) {
        this.largeur = largeur;
        this.hauteur = hauteur;
        this.observables = new ArrayList<>();
        this.rand = new Random();
        this.murVerticaux = new boolean[largeur - 1][hauteur];
        this.murHorizontaux = new boolean[hauteur - 1][largeur];
    }

    /**
     * Initialise tous les murs verticaux et horizontaux du labyrinthe.
     *
     * @param largeur largeur de la grille
     * @param longueur hauteur de la grille
     */
    protected void initialiserMurs(int largeur, int longueur){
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

    /**
     * Retourne la liste des coordonnées voisines valides d'une case donnée.
     *
     * @param ligne   la ligne de la case
     * @param colonne la colonne de la case
     * @return une liste de {@link Coordonnee} représentant les voisins (haut, bas, gauche, droite)
     */
    public List<Coordonnee> voisins(int ligne, int colonne){
        List<Coordonnee> listeVoisins = new ArrayList<>();
        if(ligne > 0) listeVoisins.add(new Coordonnee(ligne -1, colonne));
        if(ligne < hauteur -1) listeVoisins.add(new Coordonnee(ligne +1, colonne));
        if(colonne > 0) listeVoisins.add(new Coordonnee(ligne, colonne -1));
        if(colonne < largeur -1) listeVoisins.add(new Coordonnee(ligne, colonne +1));
        return listeVoisins;

    }

    /**
     * Méthode de génération de labyrinthe à implémenter par les sous-classes.
     * Le comportement exact dépend de l'algorithme choisi (ex : parfait, prim, kruskal, etc.).
     */
    public void genererLaby(){
        // Méthode abstraite à implémenter dans les sous-classes
    }

    // Getters et setters pour étapes et niveaux
    public int getEtapeActuelle() { return etapeActuelle; }
    public void setEtapeActuelle(int etapeActuelle) { this.etapeActuelle = etapeActuelle; }
    public int getNiveauDefi() { return niveauDefi; }
    public void setNiveauDefi(int niveauDefi) { this.niveauDefi = niveauDefi; }

    public boolean[][] getMurVerticaux() { return murVerticaux; }
    public void setMurVerticaux(boolean[][] murVerticaux) { this.murVerticaux = murVerticaux; }
    public boolean[][] getMurHorizontaux() { return murHorizontaux; }
    public void setMurHorizontaux(boolean[][] murHorizontaux) { this.murHorizontaux = murHorizontaux; }

    public Random getRand() { return rand; }
    public void setRand(Random rand) { this.rand = rand; }
    public void setObservables(List<JeuObservateur> observables) { this.observables = observables; }

    public boolean isReussi() { return reussi; }

    /**
     * Définit l'état "réussi" du labyrinthe.
     * Remet également la position du joueur à l'entrée.
     *
     * @param reussi nouvel état de réussite
     */
    public void setReussi(boolean reussi) {
        this.reussi = reussi;
        this.positionJoueur = new Coordonnee(0, 0);
    }


    /**
     * Enregistre un observateur pour être notifié des changements du modèle.
     *
     * @param observateur l'observateur à ajouter
     */
    public void add(JeuObservateur observateur) { this.observables.add(observateur); }


    /**
     * Retire un observateur de la liste des observateurs.
     *
     * @param observateur l'observateur à retirer
     */
    public void remove(JeuObservateur observateur) { this.observables.remove(observateur); }

    /**
     * Vérifie si un mur existe entre deux cases adjacentes.
     *
     * @param ligne  ligne de la première case
     * @param colonne colonne de la première case
     * @param ligne1  ligne de la deuxième case
     * @param colonne1 colonne de la deuxième case
     * @return true s'il y a un mur, false sinon
     */
    public boolean estMur(int ligne, int colonne, int ligne1, int colonne1) {
        if (!adjacent(ligne, colonne, ligne1, colonne1))
            throw new RuntimeException();

        if (!positionCorrecte(ligne, colonne) || !positionCorrecte(ligne1, colonne1)) {
            return true;
        }

        if (colonne == colonne1) return murHorizontaux[Math.min(ligne, ligne1)][colonne];
        if (ligne == ligne1) return murVerticaux[Math.min(colonne, colonne1)][ligne];
        return true;
    }

    //Algorithme de génération de labyrinthe Parfait
    /**
     * Supprime le mur entre deux cases adjacentes si celui-ci existe.
     *
     * @param ligne1  ligne de la première case
     * @param colonne1 colonne de la première case
     * @param ligne2  ligne de la deuxième case
     * @param colonne2 colonne de la deuxième case
     */
    public void enleverMurs(int ligne1, int colonne1, int ligne2, int colonne2){
        if(estMur(ligne1, colonne1, ligne2, colonne2)){
            if(ligne1 == ligne2){
                murVerticaux[Math.min(colonne1,colonne2)][ligne1] = false;
            } else if (colonne1 == colonne2) {
                murHorizontaux[Math.min(ligne1,ligne2)][colonne1] = false;
            }
        }

    }

    /**
     * Vérifie qu'une position (ligne, colonne) est dans les limites du labyrinthe.
     *
     * @param ligne   la ligne à tester
     * @param colonne la colonne à tester
     * @return true si la position est valide, false sinon
     */
    private boolean positionCorrecte(int ligne, int colonne) {
        return ligne >= 0 && ligne < hauteur && colonne >= 0 && colonne < largeur;
    }

    /**
     * Indique si deux cases sont adjacentes (voisines orthogonales).
     *
     * @param ligne  ligne de la première case
     * @param colonne colonne de la première case
     * @param ligne1  ligne de la deuxième case
     * @param colonne1 colonne de la deuxième case
     * @return true si les cases sont adjacentes, false sinon
     */
    private boolean adjacent(int ligne, int colonne, int ligne1, int colonne1) {
        return (ligne == ligne1 && Math.abs(colonne - colonne1) == 1)
                || (colonne == colonne1 && Math.abs(ligne - ligne1) == 1);
    }

    /**
     * Déplace le joueur dans la direction spécifiée si possible.
     *
     * @param direction direction du déplacement ("haut", "bas", "gauche", "droite")
     */
    public void seDeplacer(String direction) {
        int ligne = positionJoueur.getX();
        int colonne = positionJoueur.getY();

        switch (direction.toLowerCase()) {
            case "haut":
                if (ligne > 0 && !estMur(ligne, colonne, ligne - 1, colonne))
                    positionJoueur.setX(ligne - 1);
                break;
            case "bas":
                if (ligne < hauteur - 1 && !estMur(ligne, colonne, ligne + 1, colonne))
                    positionJoueur.setX(ligne + 1);
                break;
            case "gauche":
                if (colonne > 0 && !estMur(ligne, colonne, ligne, colonne - 1))
                    positionJoueur.setY(colonne - 1);
                break;
            case "droite":
                if (colonne < largeur - 1 && !estMur(ligne, colonne, ligne, colonne + 1))
                    positionJoueur.setY(colonne + 1);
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
    public boolean estReussi() { return getPositionJoueur().equals(getSortie()); }

    /**
     * Notifie tous les observateurs d'un changement dans le labyrinthe.
     */
    public void notifyObservers() {
        List<JeuObservateur> copie = new ArrayList<>(observables);
        for (JeuObservateur obs : copie) obs.update(this);
    }

    // Getters et setters pour les attributs restants

    public int getLargeur() { return largeur; }
    public void setLargeur(int largeur) { this.largeur = largeur; }
    public int getHauteur() { return hauteur; }
    public void setHauteur(int hauteur) { this.hauteur = hauteur; }

    public Coordonnee getEntree() { return entree; }
    public void setEntree(Coordonnee entree) { this.entree = entree; }
    public Coordonnee getSortie() { return sortie; }
    public void setSortie(Coordonnee sortie) { this.sortie = sortie; }
    public Coordonnee getPositionJoueur() { return positionJoueur; }
    public void setPositionJoueur(Coordonnee positionJoueur) { this.positionJoueur = positionJoueur; }
    public List<JeuObservateur> getObservables() { return observables; }

    /**
     * Réinitialise les observateurs et le générateur de nombres aléatoires après le chargement.
     */
    public void reinitialiserObservateurs() {
        if (observables == null) observables = new ArrayList<>();
        if (rand == null) rand = new Random();
    }
    public void enelverCoupsRestants(int nb) {
        this.coupsRestants -= nb;
    }

    /**
     * Réinitialise le labyrinthe : remet le joueur à l'entrée et restaure les coups.
     */
    public void reinitialiser() {
        // Remettre le joueur à l'entrée
        this.positionJoueur = new Coordonnee(entree.getX(), entree.getY());

        // Réinitialiser les coups restants (calculer à partir du pourcentage)
        this.coupsRestants = calculerCoupsInitiaux();

        System.out.println("🔄 Labyrinthe réinitialisé - Position : " +
                positionJoueur.getX() + "," + positionJoueur.getY() +
                " - Coups : " + coupsRestants);

        // Notifier les observateurs
        notifyObservers();
    }
    /**
     * Calcule le nombre de coups initiaux basé sur la taille du labyrinthe.
     *
     * @return nombre de coups initiaux
     */
    private int calculerCoupsInitiaux() {
        // Formule : (largeur + hauteur) * facteur
        // Tu peux ajuster le facteur selon la difficulté
        return (largeur + hauteur) * 2;
    }

    /**
     * Retourne le nombre de coups initiaux du labyrinthe.
     *
     * @return nombre de coups au début
     */
    public int getCoupsInitiaux() {
        return calculerCoupsInitiaux();
    }

}