package fr.univlille.iut.SAE.labyrinthe.modele;

import fr.univlille.iut.SAE.labyrinthe.vue.AppManager;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe pour gérer les sauvegardes de parties
 */
public class SauvegardePartie implements Serializable {
    private AppManager appManager;
    private Joueur joueur;
    private String nomSauvegarde;

    public SauvegardePartie(AppManager appManager) {
        this.appManager = appManager;
        this.joueur = appManager.getJoueurActuel();
        this.nomSauvegarde = "sauvegarde_" + joueur.getNom() + joueur.getSave();
    }
    
    /**
     * Sauvegarde la partie dans un fichier
     */
    public void sauvegarder() {
        String nomFichier = "labyrinthe/docs/ressources/save/sauvegarde_" + joueur.getNom() + joueur.getSave() + ".ser";
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomFichier))) {
            joueur.incrSave();
            oos.writeObject(this);

        } catch (IOException e) {
            System.err.println("Erreur lors de la sauvegarde : " + e.getMessage());
        }
    }
    
    /**
     * Charge une sauvegarde depuis un fichier
     */
    public static SauvegardePartie charger(String nomJoueur) {
        String nomFichier = "labyrinthe/docs/ressources/sauvegarde_" + nomJoueur + "_" + ".ser";
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nomFichier))) {
            return (SauvegardePartie) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return null; // Aucune sauvegarde trouvée
        }
    }
    
    /**
     * Liste toutes les sauvegardes disponibles pour un joueur
     */
    public static List<SauvegardePartie> listerSauvegardes(String nomJoueur) {
        List<SauvegardePartie> sauvegardes = new ArrayList<>();
        File dossier = new File("labyrinthe/docs/ressources/save/");
        
        if (dossier.exists()) {
            File[] fichiers = dossier.listFiles((dir, name) -> name.startsWith("sauvegarde_" + nomJoueur) && name.endsWith(".ser"));
            System.out.println("dossier existe");
            if (fichiers != null) {
                System.out.println("Fichiers de sauvegarde trouvés : " + fichiers.length);
                for (File fichier : fichiers) {
                    System.out.println("Chargement du fichier : " + fichier.getName());
                    try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fichier))) {
                        SauvegardePartie sauvegarde = (SauvegardePartie) ois.readObject();
                        System.out.println("Sauvegarde chargée : " + sauvegarde.getNomSauvegarde());
                        sauvegardes.add(sauvegarde);
                        System.out.println("sauvegarde added" );
                    } catch (IOException | ClassNotFoundException e) {
                        // Ignorer les fichiers corrompus
                        System.out.println("Erreur lors du chargement de la sauvegarde : " + e.getMessage());
                    }
                }
            }
        }
        System.out.println("sauvegardes size: " + sauvegardes.size());
        return sauvegardes;
    }

    
    // Getters

    public AppManager getAppManager() {
        return appManager;
    }

    public void setAppManager(AppManager appManager) {
        this.appManager = appManager;
    }

    public Joueur getJoueur() {
        return joueur;
    }

    public void setJoueur(Joueur joueur) {
        this.joueur = joueur;
    }

    public String getNomSauvegarde() {
        return nomSauvegarde;
    }

    public void setNomSauvegarde(String nomSauvegarde) {
        this.nomSauvegarde = nomSauvegarde;
    }
}
