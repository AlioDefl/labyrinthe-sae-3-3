package fr.univlille.iut.SAE.labyrinthe.modele;

import java.io.Serializable;

/**
 * Représente un défi dans le labyrinthe.
 * <p>
 * Un défi possède une difficulté, un labyrinthe associé, un nombre d'essais
 * et un indicateur de réussite.
 * </p>
 */
public class Defi implements Serializable {
    
    /** La difficulté du défi */
    public Difficulte difficulte;
    
    /** Le labyrinthe associé au défi */
    public LabyrintheModele labyrinthe;
    
    /** Indique si le défi a été réussi */
    public boolean reussi;
    
    /** Nombre d'essais effectués pour ce défi */
    public int nbEssais;

    public int etapeAssociee;
    
    /**
     * Crée un nouveau défi avec une difficulté et un labyrinthe.
     * Le défi n'est pas encore réussi et le nombre d'essais est initialisé à 0.
     *
     * @param difficulte la difficulté du défi
     * @param labyrinthe le labyrinthe associé
     */
    public Defi(Difficulte difficulte, LabyrintheModele labyrinthe, int etapeAssociee) {
        this.difficulte = difficulte;
        this.labyrinthe = labyrinthe;
        this.reussi = false;
        this.nbEssais = 0;
        this.etapeAssociee = etapeAssociee;
        System.out.println("Création du défi : " + this.toString());

    }

    public String getNomDifficulte() {
        return difficulte.toString();
    }

    public String estReussi() {
        return reussi ? "Réussi" : "Non réussi";
    }

    /**
     * Marque le défi comme réussi.
     */
    public void validerDefi() {
        this.reussi = true;
    }

    // Getters et setters
    public Difficulte getDifficulte() {
        return difficulte;
    }

    public void setDifficulte(Difficulte difficulte) {
        this.difficulte = difficulte;
    }

    public LabyrintheModele getLabyrinthe() {
        return labyrinthe;
    }

    public void setLabyrinthe(LabyrintheModele labyrinthe) {
        this.labyrinthe = labyrinthe;
    }

    public boolean isReussi() {
        return reussi;
    }

    public void setReussi() {
        this.reussi = this.labyrinthe.isReussi();

    }

    public int getNbEssais() {
        return nbEssais;
    }

    public void setNbEssais(int nbEssais) {
        this.nbEssais = nbEssais;
    }

    /**
     * Retourne une représentation textuelle du défi
     * incluant la difficulté et le labyrinthe associé.
     *
     * @return chaîne de caractères représentant le défi
     */
    @Override
    public String toString() {
        return difficulte.toString() + " " + labyrinthe.toString();
    }
}
