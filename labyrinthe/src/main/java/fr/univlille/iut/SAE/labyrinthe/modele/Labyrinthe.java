package fr.univlille.iut.SAE.labyrinthe.modele;

import fr.univlille.iut.SAE.labyrinthe.modele.JeuObservateur;

import java.util.List;

/**
 * Interface représentant un labyrinthe.
 * <p>
 * Un labyrinthe peut être généré, parcouru par un joueur et observé par des observateurs
 * pour suivre l'état du jeu.
 * </p>
 */
public interface Labyrinthe {

    /**
     * Ajoute un observateur pour suivre les changements dans le labyrinthe.
     *
     * @param observateur l'observateur à ajouter
     */
    void add(JeuObservateur observateur);

    /**
     * Supprime un observateur du labyrinthe.
     *
     * @param observateur l'observateur à supprimer
     */
    void remove(JeuObservateur observateur);

    /**
     * Génère le labyrinthe avec sa configuration initiale
     * (chemins, murs, entrée et sortie).
     */
    void genererLaby();

    /**
     * Déplace le joueur dans une direction donnée.
     *
     * @param direction la direction du déplacement ("haut", "bas", "gauche", "droite", etc.)
     */
    void seDeplacer(String direction);

    // Getters et setters

    boolean[][] getGrille();
    void setGrille(boolean[][] grille);

    int getLargeur();
    void setLargeur(int largeur);

    int getHauteur();
    void setHauteur(int hauteur);

    int getPourcentageMur();
    void setPourcentageMur(int pourcentageMur);

    Coordonnee getEntree();
    void setEntree(Coordonnee entree);

    Coordonnee getSortie();
    void setSortie(Coordonnee sortie);

    Coordonnee getPositionJoueur();
    void setPositionJoueur(Coordonnee positionJoueur);

    List<JeuObservateur> getObservables();
}
