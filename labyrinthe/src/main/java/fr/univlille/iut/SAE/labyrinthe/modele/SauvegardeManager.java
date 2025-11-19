package fr.univlille.iut.SAE.labyrinthe.modele;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe utilitaire pour gérer les sauvegardes de parties de joueurs.
 * Chaque joueur possède UNE SEULE sauvegarde qui est écrasée à chaque fois.
 */
public class SauvegardeManager {

    private static final String SAVE_DIR = "labyrinthe/docs/ressources/save/";

    /**
     * Sauvegarde la partie d'un joueur dans un fichier .ser.
     * Le fichier est toujours le même pour un joueur (écrase l'ancienne sauvegarde).
     *
     * @param joueurActuel le joueur dont la partie doit être sauvegardée
     * @param modeDeJeu le mode de jeu associé à la partie
     */
    public static void saveGame(Joueur joueurActuel, ModeDeJeu modeDeJeu) {
        // Créer le dossier de sauvegarde s'il n'existe pas
        File saveDir = new File(SAVE_DIR);
        if (!saveDir.exists()) {
            saveDir.mkdirs();
        }

        // Un seul fichier par joueur (pas de numéro)
        String fichier = SAVE_DIR + joueurActuel.getNom() + ".ser";

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fichier))) {
            oos.writeObject(joueurActuel);
            oos.writeObject(modeDeJeu);
            System.out.println("Partie sauvegardée pour " + joueurActuel.getNom());
        } catch (IOException e) {
            System.err.println("Erreur lors de la sauvegarde : " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Charge la partie d'un joueur depuis son fichier de sauvegarde.
     *
     * @param nomJoueur le nom du joueur dont on veut charger la partie
     * @return un tableau contenant [Joueur, ModeDeJeu] ou null si erreur
     */
    public static Object[] loadGame(String nomJoueur) {
        String fichier = SAVE_DIR + nomJoueur + ".ser";

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fichier))) {
            Joueur joueur = (Joueur) ois.readObject();
            ModeDeJeu modeDeJeu = (ModeDeJeu) ois.readObject();
            System.out.println("Partie chargée pour " + nomJoueur);
            return new Object[]{joueur, modeDeJeu};
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erreur lors du chargement : " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Vérifie si un joueur possède une sauvegarde.
     *
     * @param nomJoueur le nom du joueur
     * @return true si une sauvegarde existe, false sinon
     */
    public static boolean hasSave(String nomJoueur) {
        File fichier = new File(SAVE_DIR + nomJoueur + ".ser");
        return fichier.exists();
    }

    /**
     * Supprime la sauvegarde d'un joueur.
     *
     * @param nomJoueur le nom du joueur
     * @return true si la suppression a réussi, false sinon
     */
    public static boolean deleteSave(String nomJoueur) {
        File fichier = new File(SAVE_DIR + nomJoueur + ".ser");
        if (fichier.exists()) {
            boolean deleted = fichier.delete();
            if (deleted) {
                System.out.println("🗑️ Sauvegarde supprimée pour " + nomJoueur);
            }
            return deleted;
        }
        return false;
    }

    /**
     * Liste tous les fichiers de sauvegarde disponibles.
     *
     * @return liste des noms de joueurs ayant une sauvegarde
     */
    public static List<String> listSaves() {
        List<String> saves = new ArrayList<>();
        File saveDir = new File(SAVE_DIR);

        if (saveDir.exists() && saveDir.isDirectory()) {
            File[] files = saveDir.listFiles((dir, name) -> name.endsWith(".ser"));
            if (files != null) {
                for (File file : files) {
                    // Enlever l'extension .ser pour obtenir le nom du joueur
                    String nomJoueur = file.getName().replace(".ser", "");
                    saves.add(nomJoueur);
                }
            }
        }

        return saves;
    }
}
