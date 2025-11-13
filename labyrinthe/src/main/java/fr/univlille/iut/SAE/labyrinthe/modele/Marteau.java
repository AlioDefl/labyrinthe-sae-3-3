package fr.univlille.iut.SAE.labyrinthe.modele;

import java.io.Serializable;
import java.util.List;
import java.util.Objects;

public class Marteau implements Article, Serializable {
    private static int COMPTEUR = 0;
    private final int id;
    private final String nom;
    private final int prix;

    public Marteau() {
        this.id = COMPTEUR++;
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

    @Override
    public boolean utilisation(Joueur joueur, LabyrintheModele laby) {
        Coordonnee pos = laby.getPositionJoueur();
        int ligne = pos.getX();
        int colonne = pos.getY();

        List<Coordonnee> voisins = laby.voisins(ligne, colonne);
        for (Coordonnee v : voisins) {
            if (laby.estMur(ligne, colonne, v.getX(), v.getY())) {
                laby.enleverMurs(ligne, colonne, v.getX(), v.getY());
                joueur.retirerArticle(this); // ne retirera que CE marteau
                System.out.println("Un mur adjacent a été détruit par le marteau !");
                laby.notifyObservers();
                return true;
            }
        }
        System.out.println("Aucun mur adjacent à casser !");
        return false;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Marteau)) return false;
        Marteau marteau = (Marteau) o;
        return id == marteau.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return nom + " (id: " + id + ", prix : " + prix + ")";
    }
}
