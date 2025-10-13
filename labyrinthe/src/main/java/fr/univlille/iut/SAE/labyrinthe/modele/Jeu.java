package fr.univlille.iut.SAE.labyrinthe.modele;



public class Jeu {
    private Partie partie;

    public Jeu(Partie partie) {
        this.partie = partie;
    }

    public Partie getPartie() {
        return partie;
    }

    public void setPartie(Partie partie) {
        this.partie = partie;
    }
}