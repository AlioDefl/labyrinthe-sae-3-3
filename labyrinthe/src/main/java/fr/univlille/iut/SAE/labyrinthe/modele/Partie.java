

package fr.univlille.iut.SAE.labyrinthe.modele;

public class Partie {
    private Joueur joueur;
    private ModeDeJeu modeDeJeu;

    public Partie(Joueur joueur, ModeDeJeu modeDeJeu) {
        this.joueur = joueur;
        this.modeDeJeu = modeDeJeu;
    }
}