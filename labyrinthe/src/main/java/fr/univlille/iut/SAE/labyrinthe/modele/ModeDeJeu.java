package fr.univlille.iut.SAE.labyrinthe.modele;

import java.util.List;

/**
 * Interface représentant un mode de jeu pour le labyrinthe.
 * <p>
 * Chaque mode de jeu doit pouvoir lancer un labyrinthe, démarrer une partie,
 * fournir la liste des étapes et permettre l'initialisation des observateurs.
 * </p>
 */
public interface ModeDeJeu {

    /**
     * Lance le labyrinthe associé au mode de jeu.
     *
     * @return le labyrinthe généré ou courant
     */
    LabyrintheModele lancerLabyrinthe();

    /**
     * Démarre le mode de jeu.
     * <p>
     * Peut initialiser des paramètres, des compteurs ou préparer le labyrinthe.
     * </p>
     */
    void demarrer();

    /**
     * Retourne la liste des étapes disponibles dans ce mode de jeu.
     *
     * @return liste des {@link Etape}
     */
    List<Etape> getEtapes();

    /**
     * Retourne l'étape correspondant au numéro donné.
     *
     * @param numero numéro de l'étape
     * @return l'objet {@link Etape} correspondant, ou null si non trouvé
     */
    Etape getEtape(int numero);

    /**
     * Initialise les observateurs pour tous les labyrinthes de ce mode de jeu.
     * <p>
     * Doit être appelé après le chargement des labyrinthes pour réinitialiser les observateurs.
     * </p>
     */
    void initialiserObs();
}
