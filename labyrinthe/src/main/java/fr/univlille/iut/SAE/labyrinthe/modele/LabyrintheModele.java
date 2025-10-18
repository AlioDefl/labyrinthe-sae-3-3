package fr.univlille.iut.SAE.labyrinthe.modele;

import fr.univlille.iut.SAE.labyrinthe.vue.JeuObservateur;

import java.util.*;

/**
 * Implémentation d'un labyrinthe modélisé avec une grille de murs et de cases vides.
 * <p>
 * Permet de générer un labyrinthe aléatoire, de déplacer un joueur et de notifier
 * des observateurs de l'état du labyrinthe.
 * </p>
 */
public class LabyrintheModele implements Labyrinthe {

    private boolean[][] grille;
    private int largeur;
    private int hauteur;
    private int pourcentageMur;
    private Coordonnee entree;
    private Coordonnee sortie;
    private Coordonnee positionJoueur;
    private Random rand = new Random();
    private List<JeuObservateur> observables;
    private boolean reussi;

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
        this.sortie = new Coordonnee(largeur - 1, hauteur - 1);
        this.positionJoueur = new Coordonnee(0, 0);
        this.grille = new boolean[largeur][hauteur];
        this.observables = new ArrayList<>();
        this.reussi = false;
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
        this.largeur = largeur;
        this.hauteur = hauteur;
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
    public void genererLaby() {
        // Code de génération du labyrinthe
    }

    /**
     * Déplace le joueur dans la direction spécifiée.
     *
     * @param direction direction du déplacement ("haut", "bas", "gauche", "droite")
     */
    public void seDeplacer(String direction) {
        // Code de déplacement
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
        for (JeuObservateur observateur : observables) {
            observateur.update(this);
        }
    }

    // =======================
    // Getters et Setters
    // =======================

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

    public void setObservables(List<JeuObservateur> observables) {
        this.observables = observables;
    }

    public boolean isReussi() {
        return reussi;
    }

    public void setReussi(boolean reussi) {
        this.reussi = reussi;
    }

    public Random getRand() {
        return rand;
    }

    public void setRand(Random rand) {
        this.rand = rand;
    }
}
