package fr.univlille.iut.SAE.labyrinthe.modele;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Représente un joueur dans le jeu de labyrinthe.
 *
 * <p>Un joueur possède un nom, un score, une étape maximale atteinte, de l'argent,
 * un inventaire d'articles et les difficultés débloquées.</p>
 *
 * <p>Cette classe est sérialisable afin de pouvoir persister l'état du joueur.</p>
 */
public class Joueur implements Serializable {

    /** Le nom du joueur */
    public String nom;

    /** Le score actuel du joueur */
    public int score;

    /** L'étape maximale atteinte par le joueur */
    public int etapeMax;
    public boolean[] difficultesDebloquees;

    /** Argent du joueur (utilisé pour acheter des objets dans la boutique) */
    private int argent;

    /** Inventaire d'articles possédés par le joueur */
    private ArrayList<Article> inventaire;

    /**
     * Crée un joueur avec un nom, un score initial et une étape maximale.
     *
     * <p>Par défaut le joueur commence avec 100 pièces et un inventaire vide.
     * Le niveau "FACILE" est débloqué.</p>
     *
     * @param nom le nom du joueur
     * @param score le score initial
     * @param etapeMax l'étape maximale initiale
     */
    public Joueur(String nom, int score, int etapeMax) {
        this(nom, score, etapeMax, 100, new ArrayList<>());

    }

    /**
     * Crée un joueur avec toutes les propriétés initiales fournies.
     *
     * <p>La liste {@code inventaire} est utilisée telle quelle (copie non effectuée ici).</p>
     *
     * @param nom le nom du joueur
     * @param score le score initial
     * @param etapeMax l'étape maximale initiale
     * @param argent le solde initial du joueur (en pièces)
     * @param inventaire la liste d'articles initiale
     */
    public Joueur(String nom, int score, int etapeMax, int argent, ArrayList<Article> inventaire) {
        this.nom = nom;
        this.score = score;
        this.etapeMax = etapeMax;
        this.difficultesDebloquees = new boolean[3]; // FACILE, MOYEN, DIFFICILE
        this.difficultesDebloquees[0] = true; // Le niveau facile est toujours débloqué
        this.argent = argent;
        this.inventaire = inventaire;
        System.out.println("🎮 Joueur créé : " + this.toString());
    }


    /**
     * Crée un joueur avec un nom, un score et une étape maximale initialisés à des valeurs par défaut.
     *
     * <p>Score = 0, étapeMax = 1, argent = 100, inventaire vide.</p>
     *
     * @param nom le nom du joueur
     */
    public Joueur(String nom) {
        this(nom, 0, 1);
    }

    // Getters et setters
    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getScore() {
        return score;
    }

    public int getEtapeMax() {
        return etapeMax;
    }

    public void setEtapeMax(int etapeMax) {
        this.etapeMax = etapeMax;
    }
    
    public void setScore(int score) {
        this.score = score;
    }

    public boolean[] getDifficultesDebloquees() {
        return difficultesDebloquees;
    }

    public void setDifficultesDebloquees(boolean[] difficultesDebloquees) {
        this.difficultesDebloquees = difficultesDebloquees;
    }

    /**
     * Met à jour l'étape maximale atteinte si la nouvelle étape est supérieure à l'actuelle.
     *
     * <p>Si {@code numeroEtape} est supérieur à {@code etapeMax}, met à jour {@code etapeMax}
     * et affiche une notification sur la console.</p>
     *
     * @param numeroEtape numéro de l'étape atteinte
     */
    public void updateEtapeMax(int numeroEtape) {
        if (numeroEtape > this.etapeMax) {
            this.etapeMax = numeroEtape;
            System.out.println("🏆 Nouvelle étape débloquée : " + numeroEtape);
        }
    }

    /**
     * Ajoute des points au score du joueur.
     *
     * <p>Les points peuvent être positifs (gain) ou nuls. Cette méthode incrémente
     * simplement le champ {@code score}.</p>
     *
     * @param point le nombre de points à ajouter (positif ou 0)
     */
    public void ajouterScore(int point) {
        this.score += point;
    }

    /**
     * Vérifie si une difficulté est débloquée pour ce joueur.
     *
     * @param difficulte l'enum correspondant à la difficulté à tester
     * @return true si la difficulté est débloquée, false sinon
     */
    public boolean estDifficulteDebloquee(Difficulte difficulte) {
        return difficultesDebloquees[difficulte.ordinal()];
    }

    /**
     * Débloque une difficulté pour le joueur.
     *
     * @param difficulte la difficulté à débloquer
     */
    public void debloquerDifficulte(Difficulte difficulte) {
        difficultesDebloquees[difficulte.ordinal()] = true;
    }

    /**
     * Valide un défi et met à jour la progression du joueur.
     *
     * <p>Comportement attendu (à implémenter) :
     * - appliquer les récompenses liées au défi (points, argent, objets),
     * - débloquer éventuellement une nouvelle difficulté ou étape,
     * - persister ou notifier la progression si nécessaire.</p>
     *
     * @param defi le défi validé
     */
    public void validerDefi( Defi defi ) {
        //TODO
    }

    // --- Gestion de l'argent ---
    /**
     * Retourne le solde actuel du joueur (en pièces).
     *
     * @return le montant d'argent possédé
     */
    public int getArgent() {
        return argent;
    }

    public void setArgent(int argent) {
        this.argent = Math.max(argent, 0);
    }

    /**
     * Ajoute une somme positive au solde du joueur.
     *
     * @param montant montant à ajouter (doit être > 0)
     */
    public void ajouterArgent(int montant) {
        if (montant > 0) {
            argent += montant;
        }
    }

    /**
     * Tente de retirer une somme du solde du joueur.
     *
     * @param montant montant à retirer (doit être > 0)
     * @return true si le retrait a réussi, false si fonds insuffisants ou montant invalide
     */
    public boolean retirerArgent(int montant) {
        if (montant > 0 && argent >= montant) {
            argent -= montant;
            return true;
        }
        return false;
    }

    /**
     * Remet le solde du joueur à zéro.
     */
    public void resetArgent() {
        argent = 0;
    }

    // --- Gestion de l'inventaire ---
    /**
     * Retourne une copie de l'inventaire du joueur.
     *
     * @return nouvelle liste contenant les mêmes articles (modifications sur la liste retournée
     *         ne modifient pas l'inventaire interne)
     */
    public List<Article> getInventaire() {
        return new ArrayList<>(inventaire);
    }

    /**
     * Remplace entièrement l'inventaire du joueur par une copie de la liste fournie.
     *
     * @param inventaire la nouvelle liste d'articles (peut être vide)
     */
    public void setInventaire(List<Article> inventaire) {
        this.inventaire = new ArrayList<>(inventaire);
    }

    /**
     * Ajoute un article à l'inventaire du joueur si non nul.
     *
     * @param article l'article à ajouter
     */
    public void ajouterArticle(Article article) {
        if (article != null) {
            inventaire.add(article);
        }
    }

    /**
     * Retire une instance précise d'un article de l'inventaire.
     *
     * <p>Si plusieurs instances identiques sont présentes, seule la première rencontrée est retirée.</p>
     *
     * @param article l'article à retirer
     */
    public void retirerArticle(Article article) {
        this.inventaire.remove(article); // Supprime UNIQUEMENT cette instance
    }

    /**
     * Vide complètement l'inventaire du joueur.
     */
    public void viderInventaire() {
        inventaire.clear();
    }

    /**
     * Vérifie si le joueur possède l'article spécifié.
     *
     * @param article l'article à vérifier
     * @return true si l'article est présent dans l'inventaire, false sinon
     */
    public boolean possedeArticle(Article article) {
        return inventaire.contains(article);
    }

    /**
     * Retourne le nombre d'articles possédés par le joueur.
     *
     * @return taille de l'inventaire
     */
    public int getTailleInventaire() {
        return inventaire.size();
    }



    /**
     * Tente d'acheter un article dans la boutique.
     *
     * <p>Si le joueur a suffisamment d'argent, le prix est déduit et l'article est ajouté
     * à l'inventaire. Rien n'est fait si {@code article} est null.</p>
     *
     * @param article l'article à acheter
     * @return true si l'achat a réussi, false sinon
     */
    public boolean acheterArticle(Article article) {
        if (article == null) return false;

        int prix = article.getPrix();

        // Vérifie que le joueur a assez d'argent
        if (argent >= prix) {
            argent -= prix;
            inventaire.add(article);
            return true;
        }

        // Pas assez d'argent pour acheter
        return false;
    }


    @Override
    public String toString() {
        return "Joueur{" +
                "nom='" + nom + '\'' +
                ", score=" + score +
                ", etapeMax=" + etapeMax +
                ", argent=" + argent +
                ", inventaire=" + inventaire.toString() +
                '}';
    }
}
