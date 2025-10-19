package fr.univlille.iut.SAE.labyrinthe.vue;

import fr.univlille.iut.SAE.labyrinthe.modele.LabyrintheModele;

/**
 * Interface pour les observateurs d'un labyrinthe.
 * Permet de recevoir des notifications lorsque l'état du labyrinthe change.
 */
public interface JeuObservateur {

    /**
     * Méthode appelée lorsqu'il y a une mise à jour du labyrinthe.
     * @param modele le labyrinthe modifié
     */
    void update(LabyrintheModele modele);
}
