package fr.univlille.iut.SAE.labyrinthe.modele;

import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/**
 * Représente un marteau utilisable dans le labyrinthe.
 * <p>
 * Un Marteau est un Article consommable qui possède un identifiant unique, un nom
 * ("Marteau") et un prix fixe. Lorsqu'il est utilisé, il tente de détruire un mur
 * adjacent à la position du joueur dans le LabyrintheModele.
 *
 * @implNote L'objet est sérialisable.
 */
 
/**
 * Construit un nouveau Marteau.
 * <p>
 * L'instance reçoit un identifiant unique (incrémental), le nom "Marteau" et un prix
 * fixé à 50 unités.
 */
 
/**
 * Utilise le marteau pour tenter de casser un mur adjacent à la position courante du joueur.
 * <p>
 * Le comportement est le suivant :
 * - Récupère la position du joueur dans le labyrinthe et parcourt les cases voisines.
 * - Si une paroi existante reliant la case du joueur et une case voisine est trouvée,
 *   la paroi est retirée via LabyrintheModele.enleverMurs(...), le marteau courant est
 *   retiré de l'inventaire du joueur (joueur.retirerArticle(this)), les observateurs du
 *   labyrinthe sont notifiés et la méthode retourne true.
 * - Si aucune paroi adjacente n'est trouvée, aucune modification n'est effectuée et la méthode retourne false.
 *
 * @param joueur l'objet Joueur qui utilise le marteau ; son inventaire sera modifié si le marteau est utilisé
 * @param laby   le modèle du labyrinthe dans lequel l'opération est effectuée
 * @return true si un mur adjacent a été détruit et le marteau consommé; false sinon
 */
 
/**
 * Teste l'égalité avec un autre objet.
 * <p>
 * Deux Marteau sont considérés égaux si et seulement si leurs identifiants uniques (id) sont identiques.
 *
 * @param o l'objet à comparer avec cette instance
 * @return true si l'objet passé est un Marteau avec le même id, false sinon
 */
 
/**
 * Calcule le code de hachage pour ce Marteau.
 * <p>
 * Le code de hachage est basé uniquement sur l'identifiant unique (id) pour être cohérent
 * avec la définition de l'égalité.
 *
 * @return un entier représentant le code de hachage basé sur l'id
 */
 
/**
 * Retourne une représentation textuelle lisible du marteau.
 * <p>
 * La chaîne contient le nom de l'article, son identifiant et son prix.
 *
 * @return une représentation sous forme de chaîne du marteau (par ex. "Marteau (id: 0, prix : 50)")
 */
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
