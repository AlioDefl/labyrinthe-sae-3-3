package fr.univlille.iut.SAE.labyrinthe.modele;

import java.io.Serializable;
import java.util.Random;

/**
 * Classe représentant un Teleporteur, qui permet de téléporter un joueur à une position aléatoire dans le labyrinthe.
 */
public class Teleporteur implements Article, Serializable {
    private String nom;
    private int prix;
    private Random rand = new Random();

    /**
     * Constructeur par défaut pour initialiser un Teleporteur avec un nom et un prix prédéfinis.
     */
    public Teleporteur() {
        this.nom = "Teleporteur";
        this.prix = 50;
    }

    /**
     * Retourne le nom du Teleporteur.
     * 
     * @return le nom du Teleporteur.
     */
    @Override
    public String getNom() {
        return nom;
    }

    /**
     * Retourne le prix du Teleporteur.
     * 
     * @return le prix du Teleporteur.
     */
    @Override
    public int getPrix() {
        return prix;
    }

    /**
     * Utilise le Teleporteur pour déplacer le joueur à une position aléatoire dans le labyrinthe.
     * 
     * @param J le joueur qui utilise le Teleporteur.
     * @param laby le modèle du labyrinthe dans lequel le joueur est téléporté.
     * @return true si l'utilisation du Teleporteur a réussi, sinon false.
     */
    @Override
    public boolean utilisation(Joueur J, LabyrintheModele laby) {
        int ligneAleatoire = rand.nextInt(laby.getHauteur());
        int colonneAleatoire = rand.nextInt(laby.getLargeur());
        Coordonnee coordonnee = new Coordonnee(ligneAleatoire, colonneAleatoire);
        laby.setPositionJoueur(coordonnee);

        // Jouer le son de téléportation
        SoundManager.getInstance().jouerEffet("teleport");

        J.retirerArticle(this);
        laby.notifyObservers();
        return true;
    }
}
