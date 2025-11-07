package fr.univlille.iut.SAE.labyrinthe.modele;

import java.util.ArrayList;
import java.util.List;

/**
 * Représente la boutique du jeu.
 * <p>
 * La boutique contient une liste d'articles que le joueur peut acheter
 * en échange d'argent gagné dans le labyrinthe.
 * </p>
 */
public class Boutique {

    /** Liste des articles disponibles dans la boutique */
    private List<Article> articlesDisponibles;

    /**
     * Crée une boutique contenant une sélection d'articles par défaut.
     */
    public Boutique() {
        this.articlesDisponibles = new ArrayList<>();
        articlesDisponibles.add(new PotionVitesse());
        articlesDisponibles.add(new Marteau());
    }

    /**
     * Retourne la liste des articles actuellement disponibles.
     *
     * @return la liste des articles disponibles
     */
    public List<Article> getArticlesDisponibles() {
        return articlesDisponibles;
    }

    /**
     * Permet à un joueur d'acheter un article.
     *
     * @param joueur le joueur qui effectue l'achat
     * @param article l'article que le joueur souhaite acheter
     * @return {@code true} si l'achat a réussi, {@code false} sinon
     */
    public boolean acheterArticle(Joueur joueur, Article article) {
        if (joueur.getArgent() >= article.getPrix()) {
            joueur.retirerArgent(article.getPrix());
            joueur.ajouterArticle(article);
            System.out.println(joueur.getNom() + " a acheté : " + article.getNom());
            return true;
        } else {
            System.out.println("Pas assez d'argent pour acheter " + article.getNom());
            return false;
        }
    }
}
