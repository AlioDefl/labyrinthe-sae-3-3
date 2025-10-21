package fr.univlille.iut.SAE.labyrinthe.modele;

/**
 * Représente un joueur dans le jeu de labyrinthe.
 * <p>
 * Un joueur possède un nom, un score et le numéro de l'étape maximale atteinte.
 * </p>
 */
public class Joueur {
    
    /** Le nom du joueur */
    public String nom;
    
    /** Le score actuel du joueur */
    public int score;
    
    /** L'étape maximale atteinte par le joueur */
    public int etapeMax;
    public boolean[] difficultesDebloquees;
    
    /**
     * Crée un joueur avec un nom, un score initial et une étape maximale.
     *
     * @param nom le nom du joueur
     * @param score le score initial
     * @param etapeMax l'étape maximale initiale
     */
    public Joueur(String nom, int score, int etapeMax) {
        this.nom = nom;
        this.score = score;
        this.etapeMax = etapeMax;
        this.difficultesDebloquees = new boolean[3]; // FACILE, MOYEN, DIFFICILE
        this.difficultesDebloquees[0] = true; // Le niveau facile est toujours débloqué
    }

    /**
     * Crée un joueur avec un nom, un score et une étape maximale initialisés à 0.
     *
     * @param nom le nom du joueur
     */
    public Joueur(String nom) {
        this(nom, 0, 0);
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

    /**
     * Ajoute des points au score du joueur.
     *
     * @param point le nombre de points à ajouter
     */
    public void ajouterScore(int point) {
        this.score += point;
    }
    
    /**
     * Vérifie si une difficulté est débloquée
     */
    public boolean estDifficulteDebloquee(Difficulte difficulte) {
        return difficultesDebloquees[difficulte.ordinal()];
    }
    
    /**
     * Débloque une difficulté
     */
    public void debloquerDifficulte(Difficulte difficulte) {
        difficultesDebloquees[difficulte.ordinal()] = true;
    }
    
    /**
     * Valide un défi et met à jour la progression
     */
    public void validerDefi(Difficulte difficulte) {
        // Ajouter des points selon la difficulté
        switch (difficulte) {
            case FACILE:
                ajouterScore(100);
                break;
            case MOYEN:
                ajouterScore(200);
                break;
            case DIFFICILE:
                ajouterScore(300);
                break;
        }
        
        // Mettre à jour l'étape maximale
        if (difficulte.ordinal() + 1 > etapeMax) {
            etapeMax = difficulte.ordinal() + 1;
        }
        
        // Débloquer la difficulté suivante si nécessaire
        if (difficulte.ordinal() < 2) { // Pas la dernière difficulté
            debloquerDifficulte(Difficulte.values()[difficulte.ordinal() + 1]);
        }
    }
}
