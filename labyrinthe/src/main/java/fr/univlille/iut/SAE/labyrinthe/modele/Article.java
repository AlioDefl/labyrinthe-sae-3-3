package fr.univlille.iut.SAE.labyrinthe.modele;

/**
 * Interface représentant un article achetable dans la boutique.
 * Un article possède un nom, un prix et un effet lors de son utilisation.
 */
public interface Article {


    String getNom();

    int getPrix();

    boolean utilisation(Joueur J, LabyrintheModele laby);

}
