package fr.univlille.iut.SAE.labyrinthe.modele;

import java.io.*;

/**
 * Représente une partie d'un joueur dans le jeu.
 * <p>
 * Une partie contient un joueur et un mode de jeu associé.
 * La partie peut être sauvegardée sur le disque.
 * </p>
 */
public class Partie implements Serializable {

    private Joueur joueur;
    private ModeDeJeu modeDeJeu;

    /**
     * Constructeur principal.
     *
     * @param joueur    le joueur associé à la partie
     * @param modeDeJeu le mode de jeu choisi pour la partie
     */
    public Partie(Joueur joueur, ModeDeJeu modeDeJeu) {
        this.joueur = joueur;
        this.modeDeJeu = modeDeJeu;
    }

    /**
     * Constructeur avec seulement un joueur.
     * <p>
     * Le mode de jeu peut être défini ultérieurement.
     * </p>
     *
     * @param joueur le joueur associé à la partie
     */
    public Partie(Joueur joueur) {
        this.joueur = joueur;
    }

    // Getters et setters
    public Joueur getJoueur() {
        return joueur;
    }

    public void setJoueur(Joueur joueur) {
        this.joueur = joueur;
    }

    public ModeDeJeu getModeDeJeu() {
        return modeDeJeu;
    }

    public void setModeDeJeu(ModeDeJeu modeDeJeu) {
        this.modeDeJeu = modeDeJeu;
    }

    /**
     * Sauvegarde la partie dans un fichier.
     * <p>
     * La sauvegarde est possible uniquement si le mode de jeu est une instance de {@link ModeProgression}.
     * Le fichier est créé dans le dossier "labyrinthe/docs/ressources/" avec le nom du joueur.
     * </p>
     */
    public void save() {
        if(modeDeJeu != null || modeDeJeu.getClass() != ModeProgression.class){
            System.out.println("Sauvegarde Impossible");
        }
        try (ObjectOutputStream oos =  new ObjectOutputStream(
                new FileOutputStream("labyrinthe/docs/ressources/" + joueur.getNom()))) {
            oos.writeObject(this);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
