package fr.univlille.iut.SAE.labyrinthe.modele;

import java.io.Serializable;

/**
 * Représente un joueur dans le jeu de labyrinthe.
 * <p>
 * Un joueur possède un nom, un score et le numéro de l'étape maximale atteinte.
 * </p>
 */
public class Joueur extends saveCsv implements Serializable {
    
    /** Le nom du joueur */
    public String nom;
    public int save = 0;
    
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

    public int getSave() {
        return save;
    }

    public void incrSave() {
        this.save += 1;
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
    public void validerDefi( Defi defi ) {
        //TODO
    }
}
