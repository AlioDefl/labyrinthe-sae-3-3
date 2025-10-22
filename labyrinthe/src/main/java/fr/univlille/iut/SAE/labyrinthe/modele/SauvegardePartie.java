package fr.univlille.iut.SAE.labyrinthe.modele;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe pour gérer les sauvegardes de parties
 */
public class SauvegardePartie implements Serializable {
    private String nomJoueur;
    private Difficulte difficulte;
    private int score;
    private int etapeMax;
    private boolean[] difficultesDebloquees;
    private LabyrintheModele labyrinthe;
    private long timestamp;
    
    public SauvegardePartie(Joueur joueur, Difficulte difficulte, LabyrintheModele labyrinthe) {
        this.nomJoueur = joueur.getNom();
        this.difficulte = difficulte;
        this.score = joueur.getScore();
        this.etapeMax = joueur.getEtapeMax();
        this.difficultesDebloquees = joueur.difficultesDebloquees.clone();
        this.labyrinthe = labyrinthe;
        this.timestamp = System.currentTimeMillis();
    }
    
    /**
     * Sauvegarde la partie dans un fichier
     */
    public void sauvegarder() {
        String nomFichier = "labyrinthe/docs/ressources/save/sauvegarde_" + nomJoueur + "_" + difficulte.name() + ".ser";
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomFichier))) {
            oos.writeObject(this);
        } catch (IOException e) {
            System.err.println("Erreur lors de la sauvegarde : " + e.getMessage());
        }
    }
    
    /**
     * Charge une sauvegarde depuis un fichier
     */
    public static SauvegardePartie charger(String nomJoueur, Difficulte difficulte) {
        String nomFichier = "labyrinthe/docs/ressources/sauvegarde_" + nomJoueur + "_" + difficulte.name() + ".ser";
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
        File dossier = new File("labyrinthe/docs/ressources/");
        
        if (dossier.exists()) {
            File[] fichiers = dossier.listFiles((dir, name) -> 
                name.startsWith("sauvegarde_" + nomJoueur + "_") && name.endsWith(".ser"));
            
            if (fichiers != null) {
                for (File fichier : fichiers) {
                    try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fichier))) {
                        SauvegardePartie sauvegarde = (SauvegardePartie) ois.readObject();
                        sauvegardes.add(sauvegarde);
                    } catch (IOException | ClassNotFoundException e) {
                        // Ignorer les fichiers corrompus
                    }
                }
            }
        }
        
        return sauvegardes;
    }
    
    /**
     * Restaure un joueur à partir de la sauvegarde
     */
    public Joueur restaurerJoueur() {
        Joueur joueur = new Joueur(nomJoueur, score, etapeMax);
        joueur.difficultesDebloquees = difficultesDebloquees.clone();
        return joueur;
    }
    
    // Getters
    public String getNomJoueur() { return nomJoueur; }
    public Difficulte getDifficulte() { return difficulte; }
    public int getScore() { return score; }
    public int getEtapeMax() { return etapeMax; }
    public boolean[] getDifficultesDebloquees() { return difficultesDebloquees; }
    public LabyrintheModele getLabyrinthe() { return labyrinthe; }
    public long getTimestamp() { return timestamp; }
}
