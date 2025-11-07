package fr.univlille.iut.SAE.labyrinthe.modele;

import java.util.List;

public class Marteau implements Article {

    private static int COMPTEUR = 0; // static pour partager entre toutes les instances
    private int id;
    private String nom;
    private int prix;

    public Marteau() {
        this.id = COMPTEUR;
        COMPTEUR++;
        this.nom = "Marteau";
        this.prix = 50;
    }


    @Override
    public String getNom() {
        return nom;
    }

    @Override
    public int getPrix() {
        return prix;
    }

    /**
     * Utilisation du marteau :
     * Supprime un mur adjacent au joueur (aléatoirement s'il y en a plusieurs).
     */
    @Override
    public boolean utilisation(Joueur joueur, LabyrintheModele laby) {
        Coordonnee pos = laby.getPositionJoueur();
        int ligne = pos.getX();
        int colonne = pos.getY();

        // Récupère les voisins directs du joueur
        List<Coordonnee> voisins = laby.voisins(ligne, colonne);

        // Cherche les voisins séparés par un mur
        for (Coordonnee v : voisins) {
            if (laby.estMur(ligne, colonne, v.getX(), v.getY())) {
                laby.enleverMurs(ligne, colonne, v.getX(), v.getY());
                joueur.retirerArticle(this);
                System.out.println(" Un mur adjacent a été détruit par le marteau !");
                laby.notifyObservers(); // met à jour la vue si elle est liée
                return true;
            }
        }

        System.out.println(" Aucun mur adjacent à casser !");
        return false;
    }

    @Override
    public String toString() {
        return nom + " (prix : " + prix + ", bonus coups : " + ")";
    }
}
