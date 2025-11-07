package fr.univlille.iut.SAE.labyrinthe.modele;

public class PotionVitesse implements Article {

    private static int COMPTEUR = 0; // static pour partager entre toutes les instances
    private int id;
    private final String nom;
    private final int prix;
    private final int bonusCoups;

    public PotionVitesse() {
        this.id = COMPTEUR;
        COMPTEUR++;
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
    public boolean utilisation(Joueur joueur, LabyrintheModele laby) {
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
