package fr.univlille.iut.SAE.labyrinthe.modele;

import java.io.Serializable;

/**
 * Interface pour les observateurs du jeu.
 * <p>
 * Tout objet implémentant cette interface peut être notifié lorsqu'un labyrinthe change d'état.
 * </p>
 */
public interface JeuObservateur {
    /**
     * Méthode appelée lorsqu'une modification se produit dans le labyrinthe.
     *
     * @param modele le labyrinthe qui a été modifié
     */
    void update(LabyrintheModele modele);
}
