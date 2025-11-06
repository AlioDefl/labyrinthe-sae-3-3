package fr.univlille.iut.SAE.labyrinthe.modele;

public class PotionVitesse implements Article {

    private final String nom;
    private final int prix;
    private final int bonusCoups; // bonus de coups supplémentaires

    public PotionVitesse() {
        this.nom = "Potion de vitesse";
        this.prix = 50;
        this.bonusCoups = 10;
    }

    @Override
    public String getNom() {
        return nom;
    }

    @Override
    public int getPrix() {
        return prix;
    }

    @Override
    public boolean utilisation(Joueur joueur, Labyrinthe laby) {
        if (laby instanceof LabyrintheModele) {
            LabyrintheModele labyModele = (LabyrintheModele) laby;
            labyModele.ajouterCoupsRestants(bonusCoups);
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return nom + " (prix : " + prix + ", bonus coups : " + bonusCoups + ")";
    }
}
