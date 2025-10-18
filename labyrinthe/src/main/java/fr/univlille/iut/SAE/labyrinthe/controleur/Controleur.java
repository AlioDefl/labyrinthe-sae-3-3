package fr.univlille.iut.SAE.labyrinthe.controleur;

import fr.univlille.iut.SAE.labyrinthe.modele.LabyrintheModele;

/**
 * Le contrôleur du jeu de labyrinthe.
 * <p>
 * Cette classe fait le lien entre la vue (interface utilisateur)
 * et le modèle ({@link LabyrintheModele}). 
 * Elle reçoit les actions de l'utilisateur (comme les déplacements)
 * et les transmet au modèle pour mise à jour.
 * </p>
 */
public class Controleur {

    /** 
     * Référence vers le modèle du labyrinthe. 
     */
    private LabyrintheModele modele;

    /**
     * Construit un contrôleur associé à un modèle de labyrinthe.
     *
     * @param modele le modèle du labyrinthe que ce contrôleur doit manipuler
     */
    public Controleur(LabyrintheModele modele) {
        this.modele = modele;
    }

    /**
     * Déplace le joueur dans la direction donnée.
     * <p>
     * Cette méthode délègue l'action de déplacement au modèle.
     * </p>
     *
     * @param direction la direction du déplacement 
     */
    public void seDeplacer(String direction) {
        modele.seDeplacer(direction);
    }
}
