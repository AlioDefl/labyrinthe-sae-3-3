package fr.univlille.iut.SAE.labyrinthe.modele;

import java.io.Serializable;

/**
 * Représente les différents niveaux de difficulté possibles
 * pour un défi ou une étape dans le jeu du labyrinthe.
 *
 * <p>Les difficultés disponibles sont :
 * <ul>
 *     <li>{@link #FACILE} — pour les labyrinthes simples.</li>
 *     <li>{@link #MOYEN} — pour une difficulté intermédiaire.</li>
 *     <li>{@link #DIFFICILE} — pour les labyrinthes complexes.</li>
 * </ul>
 */
public enum Difficulte implements Serializable {
    /** Niveau de difficulté facile. */
    FACILE,

    /** Niveau de difficulté moyen. */
    MOYEN,

    /** Niveau de difficulté difficile. */
    DIFFICILE;

    /**
     * Renvoie la difficulté correspondant à un indice ordinal donné.
     *
     * @param ordinal l'indice ordinal (0 = FACILE, 1 = MOYEN, 2 = DIFFICILE)
     * @return la {@link Difficulte} correspondante
     * @throws ArrayIndexOutOfBoundsException si l'indice est invalide
     */
    public static Difficulte getDifficulte(int ordinal) {
        return Difficulte.values()[ordinal];
    }
}
