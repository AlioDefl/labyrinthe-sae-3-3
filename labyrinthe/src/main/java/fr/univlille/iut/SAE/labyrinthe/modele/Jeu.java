package fr.univlille.iut.SAE.labyrinthe.modele;

/**
 * Représente une instance de jeu.
 * <p>
 * Un jeu est associé à une partie qui contient l'état actuel du labyrinthe,
 * les étapes et les défis.
 * </p>
 */
public class Jeu {
    
    /** La partie associée à ce jeu */
    private Partie partie;

    /**
     * Crée un nouveau jeu avec une partie donnée.
     *
     * @param partie la partie associée au jeu
     */
    public Jeu(Partie partie) {
        this.partie = partie;
    }

    // Getters et setters simples
    public Partie getPartie() {
        return partie;
    }

    public void setPartie(Partie partie) {
        this.partie = partie;
    }
}
