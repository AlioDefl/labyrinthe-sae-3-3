package fr.univlille.iut.SAE.labyrinthe.modele;

import fr.univlille.iut.SAE.labyrinthe.modele.Joueur;

import java.io.*;
import java.util.*;

public class saveCsv {

    private final String csvFile =System.getProperty("user.dir")+ "/labyrinthe/docs/ressources/save/saveJoueur.csv"; // chemin du fichier
    private final String csvSplitBy = ",";

    /**
     * Charge un joueur dans le fichier CSV.
     * @param nom le joueur à charger
     * @return Joueur s'il le trouve sinon null
     */
    protected Joueur chargerJoueur(String nom) {
        File file = new File(csvFile);
        if (!file.exists()) {
            System.err.println("Le fichier CSV n'existe pas : " + csvFile);
            return null;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;

            // Lire l'en-tête et l'ignorer
            br.readLine();

            while ((line = br.readLine()) != null) {
                String[] data = line.split(csvSplitBy);

                if (data.length >= 4 && data[0].equalsIgnoreCase(nom)) {
                    String joueurNom = data[0];
                    int score = 0;
                    int etapeMax = 0;
                    int difficulte = 0;

                    try {
                        score = Integer.parseInt(data[1]);
                        etapeMax = Integer.parseInt(data[2]);
                        difficulte = Integer.parseInt(data[3]);
                    } catch (NumberFormatException e) {
                        System.err.println("Erreur de format dans le CSV pour le joueur " + nom + " : " + e.getMessage());
                    }

                    Joueur j = new Joueur(joueurNom, score, etapeMax);

                    // Débloquer les difficultés selon la valeur lue
                    j.difficultesDebloquees = new boolean[3];
                    for (int i = 0; i <= difficulte && i < 3; i++) {
                        j.difficultesDebloquees[i] = true;
                    }

                    return j;
                }
            }
        } catch (IOException e) {
            System.err.println("Erreur lors du chargement du joueur : " + e.getMessage());
        }

        // Si le joueur n’a pas été trouvé
        return null;
    }


    /**
     * Sauvegarde ou met à jour un joueur dans le fichier CSV.
     * @param j le joueur à sauvegarder
     * @return true si la sauvegarde s’est bien passée, false sinon
     */
    protected boolean saveJoueur(Joueur j) {
        File file = new File(csvFile);
        // Crée les dossiers si nécessaire
        file.getParentFile().mkdirs();

        List<String[]> joueurs = new ArrayList<>();
        String headerLine = "nom,score,etapeMax,difficulte";

        try {
            // === 1. Lecture du fichier existant ===
            if (file.exists()) {
                try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                    String line = br.readLine(); // lire l'en-tête
                    if (line != null && !line.isEmpty()) {
                        headerLine = line; // garder l'en-tête existant
                    }
                    joueurs.add(headerLine.split(csvSplitBy));

                    // Lire les autres lignes et conserver tous les joueurs sauf celui à mettre à jour
                    while ((line = br.readLine()) != null) {
                        String[] data = line.split(csvSplitBy);
                        if (!data[0].equalsIgnoreCase(j.getNom())) {
                            joueurs.add(data);
                        }
                    }
                }
            } else {
                // Si le fichier n'existe pas, ajouter l'en-tête
                joueurs.add(headerLine.split(csvSplitBy));
            }

            // === 2. Calcul de la difficulté max débloquée ===
            int difficulteMax = 0;
            boolean[] diff = j.getDifficultesDebloquees();
            for (int i = 0; i < diff.length; i++) {
                if (diff[i]) difficulteMax = i;
            }

            // === 3. Ajouter ou mettre à jour le joueur courant ===
            String[] joueurData = {
                    j.getNom(),
                    String.valueOf(j.getScore()),
                    String.valueOf(j.getEtapeMax()),
                    String.valueOf(difficulteMax)
            };
            joueurs.add(joueurData);

            // === 4. Réécrire le fichier complet ===
            try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
                for (String[] data : joueurs) {
                    pw.println(String.join(csvSplitBy, data));
                }
            }

            return true; // Sauvegarde réussie
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean enregistrerPartie(String nom, ModeProgression mp){
        return true;
    }



    /**
     * Supprime un joueur du fichier CSV.
     * @param nom le nom du joueur à supprimer
     * @return true si la suppression a été effectuée, false sinon
     */
    protected boolean supprimerJoueur(String nom) {
        File file = new File(csvFile);
        if (!file.exists()) {
            System.err.println("Le fichier CSV n'existe pas : " + csvFile);
            return false;
        }

        boolean joueurTrouve = false;
        List<String[]> joueurs = new ArrayList<>();
        String headerLine = "nom,score,etapeMax,difficulte";

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line = br.readLine(); // lire l'en-tête
            if (line != null && !line.isEmpty()) {
                headerLine = line;
            }
            joueurs.add(headerLine.split(csvSplitBy));

            while ((line = br.readLine()) != null) {
                String[] data = line.split(csvSplitBy);
                if (!data[0].equalsIgnoreCase(nom)) {
                    joueurs.add(data); // garder les autres joueurs
                } else {
                    joueurTrouve = true; // joueur trouvé et supprimé
                }
            }
        } catch (IOException e) {
            System.err.println("Erreur lors de la lecture du fichier CSV : " + e.getMessage());
            return false;
        }

        if (!joueurTrouve) {
            System.out.println("Joueur non trouvé dans le CSV : " + nom);
            return false;
        }

        // Réécrire le fichier sans le joueur supprimé
        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            for (String[] data : joueurs) {
                pw.println(String.join(csvSplitBy, data));
            }
        } catch (IOException e) {
            System.err.println("Erreur lors de l'écriture du fichier CSV : " + e.getMessage());
            return false;
        }

        System.out.println("Joueur supprimé avec succès : " + nom);
        return true;
    }




    // exemple de save, recherche, suppression d'un joueur généré par ia
    public static void main(String[] args) {
        saveCsv save = new saveCsv();

        // --- 1. Création et sauvegarde d'un joueur ---

        Joueur j1 = new Joueur("Charlie", 200, 4);
        j1.difficultesDebloquees[1] = true; // débloque la difficulté moyenne

        boolean saved = save.saveJoueur(j1);
        if (saved) {
            System.out.println("✅ Joueur sauvegardé : " + j1.getNom());
        } else {
            System.out.println("❌ Échec de la sauvegarde !");
        }


        // --- 2. Recherche / Chargement du joueur ---

        Joueur loaded = save.chargerJoueur("Charlie");
        if (loaded != null) {
            System.out.println("✅ Joueur trouvé : " + loaded.getNom() +
                    ", score = " + loaded.getScore() +
                    ", étape max = " + loaded.getEtapeMax());
        } else {
            System.out.println("❌ Joueur non trouvé !");
        }


        // --- 3. Suppression du joueur ---

        boolean deleted = save.supprimerJoueur("Charlie");
        if (deleted) {
            System.out.println("✅ Joueur supprimé : Charlie");
        } else {
            System.out.println("❌ Échec de la suppression !");
        }



        // --- 4. Vérification après suppression ---

        Joueur check = save.chargerJoueur("Charlie");
        if (check == null) {
            System.out.println("✅ Vérification : joueur non présent après suppression");
        } else {
            System.out.println("❌ Vérification : joueur encore présent !");
        }
    }
}



