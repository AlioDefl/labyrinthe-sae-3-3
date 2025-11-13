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
        super(largeur, hauteur, 0);
        this.distanceMinimale = distanceMinimale;
    }

    // Getters et setters
    public int getDistanceMinimale() {
        return distanceMinimale;
    }

    public void setDistanceMinimale(int distanceMinimale) {
        this.distanceMinimale = distanceMinimale;
    }

    /**
     * Surcharge la méthode genererLaby pour s'assurer qu'elle n'appelle que la génération parfaite.
     */
    @Override
    public void genererLaby() {
        initialiserMurs(getLargeur(), getHauteur());
        genererParfait();
    }
}