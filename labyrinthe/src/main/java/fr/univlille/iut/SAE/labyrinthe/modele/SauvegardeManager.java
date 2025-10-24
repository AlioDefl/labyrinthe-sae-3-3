package fr.univlille.iut.SAE.labyrinthe.modele;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe utilitaire pour gérer les sauvegardes de parties de joueurs.
 * Permet de sauvegarder, charger et lister les fichiers de sauvegarde.
 */
public class SauvegardeManager {

    private static final String SAVE_FILE = "labyrinthe/docs/ressources/save/";

    /**
     * Sauvegarde la partie d'un joueur dans un fichier .ser.
     *
     * @param joueurActuel le joueur dont la partie doit être sauvegardée
     * @param modeDeJeu    le mode de jeu associé à la partie
     */
    public static void saveGame(Joueur joueurActuel, ModeDeJeu modeDeJeu) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(SAVE_FILE + joueurActuel.getNom() + joueurActuel.getSave() + ".ser"))) {
            oos.writeObject(joueurActuel);
            oos.writeObject(modeDeJeu);
            joueurActuel.incrSave();
            oos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Charge une partie depuis un fichier .ser.
     *
     * @param fileName le nom du fichier de sauvegarde
     * @return un objet SauvegardeData contenant le joueur et le mode de jeu, ou null si échec
     */
    public static SauvegardeData loadGame(String fileName) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(SAVE_FILE + fileName))) {
            Joueur joueurActuel = (Joueur) ois.readObject();
            ModeDeJeu modeDeJeu = (ModeDeJeu) ois.readObject();
            ois.close();
            return new SauvegardeData(joueurActuel, modeDeJeu);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Record pour stocker les données d'une sauvegarde (joueur + mode de jeu).
     */
    public record SauvegardeData(Joueur joueurActuel, ModeDeJeu modeDeJeu) {
    }

    /**
     * Liste tous les fichiers de sauvegarde d'un joueur donné.
     *
     * @param nomJoueur le nom du joueur
     * @return une liste de fichiers .ser correspondant aux sauvegardes du joueur
     */
    public static List<File> getSauvegardesJoueur(String nomJoueur) {
        List<File> saves = new ArrayList<>();
        File dossier = new File("labyrinthe/docs/ressources/save/");

        if (!dossier.exists() || !dossier.isDirectory()) {
            System.out.println("Le dossier de sauvegardes n'existe pas ou n'est pas un répertoire.");
            return saves;
        }

        File[] fichiers = dossier.listFiles((file) -> file.getName().startsWith(nomJoueur) && file.getName().endsWith(".ser"));

        if (fichiers != null) {
            System.out.println(fichiers.length);
            for (File f : fichiers) saves.add(f);
        }

        return saves;
    }
}
