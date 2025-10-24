package fr.univlille.iut.SAE.labyrinthe.modele;

import java.io.Serializable;

/**
 * Interface pour les observateurs du jeu
 */
public interface JeuObservateur  {
    void update(LabyrintheModele modele);
}
