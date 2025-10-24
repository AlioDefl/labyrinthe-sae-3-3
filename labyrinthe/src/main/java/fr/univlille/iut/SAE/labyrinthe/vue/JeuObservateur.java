package fr.univlille.iut.SAE.labyrinthe.vue;

import fr.univlille.iut.SAE.labyrinthe.modele.LabyrintheModele;

/**
 * interface pour les observateurs d'un labyrinthe
 * permet de recevoir des notifications lorsque l'etat du labyrinthe change
 */
public interface JeuObservateur {

    /**
     * methode appelee lorsqu'il y a une mise a jour du labyrinthe
     * @param modele le labyrinthe modifie
     */
    void update(LabyrintheModele modele);
}
