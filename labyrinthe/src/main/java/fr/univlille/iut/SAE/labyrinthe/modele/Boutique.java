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
        articlesDisponibles.add(new Teleporteur());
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

            Article instanceUnique;
            if (article instanceof PotionVitesse) {
                instanceUnique = new PotionVitesse();
            } else if (article instanceof Marteau) {
                instanceUnique = new Marteau();
            }else if (article instanceof Teleporteur) {
                    instanceUnique = new Teleporteur();
            } else {
                // Pour d'autres types d'articles futurs
                System.out.println("Article inconnu !");
                return false;
            }

            joueur.ajouterArticle(instanceUnique);
            System.out.println(joueur.getNom() + " a acheté : " + article.getNom());
            return true;
        }
        System.out.println("Pas assez d'argent pour acheter " + article.getNom());
        return false;
    }


}
