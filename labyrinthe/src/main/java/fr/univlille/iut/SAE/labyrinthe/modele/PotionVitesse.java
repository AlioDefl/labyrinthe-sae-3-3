package fr.univlille.iut.SAE.labyrinthe.modele;

import java.io.Serializable;
import java.util.Objects;

public class PotionVitesse implements Article, Serializable {

    private static int COMPTEUR = 0; // identifiant unique partagé entre toutes les instances
    private final int id;
    private final String nom;
    private final int prix;
    private final int bonusCoups;

    public PotionVitesse() {
        this.id = COMPTEUR++;
        this.nom = "Potion de vitesse";
        this.prix = 50;
        this.bonusCoups = 10;
    }

    /**
     * @return le nom de la potion
     */
    @Override
    public String getNom() {
        return nom;
    }

    /**
     * @return le prix de la potion
     */
    @Override
    public int getPrix() {
        return prix;
    }

    /**
     * Utilisation de la potion :
     * Ajoute des coups supplémentaires au joueur.
     *
     * @param joueur le joueur qui utilise la potion
     * @param laby   le labyrinthe dans lequel la potion est utilisée
     * @return true si l'utilisation a réussi, false sinon
     */
    @Override
    public boolean utilisation(Joueur joueur, LabyrintheModele laby) {
        System.out.println(laby.getCoupsRestants());
        laby.ajouterCoupsRestants(bonusCoups);
        joueur.retirerArticle(this); // retire uniquement cette instance
        System.out.println(laby.getCoupsRestants());
        laby.notifyObservers(); // met à jour la vue si nécessaire
        return true;
    }

    /**
     * Vérifie si deux objets sont égaux.
     *
     * @param o l'objet à comparer
     * @return true si les objets sont égaux, false sinon
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PotionVitesse)) return false;
        PotionVitesse that = (PotionVitesse) o;
        return id == that.id;
    }

    /**
     * @return le code de hachage de l'objet
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    /**
     * @return une représentation sous forme de chaîne de caractères de la potion
     */
    @Override
    public String toString() {
        return nom + " (id: " + id + ", prix: " + prix + ", bonus coups: " + bonusCoups + ")";
    }
}
