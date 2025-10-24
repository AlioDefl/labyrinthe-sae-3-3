package fr.univlille.iut.SAE.labyrinthe.modele;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class SauvegardeManager {

    private static final String SAVE_FILE = "labyrinthe/docs/ressources/save/";

    public static void saveGame(Joueur joueurActuel, ModeDeJeu modeDeJeu) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(SAVE_FILE+joueurActuel.getNom() + joueurActuel.getSave()+".ser"))) {
            oos.writeObject(joueurActuel);
            oos.writeObject(modeDeJeu);
            joueurActuel.incrSave();
            oos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static SauvegardeData loadGame(String fileName) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(SAVE_FILE+fileName))) {
            Joueur joueurActuel = (Joueur) ois.readObject();
            ModeDeJeu modeDeJeu = (ModeDeJeu) ois.readObject();
            ois.close();
            return new SauvegardeData(joueurActuel, modeDeJeu);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    public record SauvegardeData(Joueur joueurActuel, ModeDeJeu modeDeJeu) {

    }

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
