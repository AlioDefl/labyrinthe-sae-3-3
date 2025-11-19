package fr.univlille.iut.SAE.labyrinthe.modele;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.Serializable;
import java.util.List;
import java.util.ArrayList;

/**
 * Mode de jeu "Progression" basé sur une série d'étapes et de défis.
 * <p>
 * Chaque étape contient plusieurs défis, et chaque défi possède son propre labyrinthe.
 * Les étapes peuvent être chargées depuis un fichier CSV.
 * </p>
 */
public class ModeProgression implements ModeDeJeu, Serializable {

    private List<Etape> etapes;
    private LabyrintheModele labyrintheActuel;

    /**
     * Constructeur par défaut.
     * <p>
     * Initialise la liste d'étapes et définit le labyrinthe actuel comme le premier défi de la première étape.
     * Charge les étapes depuis le fichier CSV par défaut.
     * </p>
     */
    public ModeProgression() {
        this.etapes = new ArrayList<>();
        this.labyrintheActuel = null;
        chargerDepuisCSV("labyrinthe/docs/ressources/mode_progression.csv");
    }

    /**
     * Charge les étapes et défis depuis un fichier CSV.
     * <p>
     * Le fichier doit contenir des lignes avec les colonnes :
     * numéro étape, numéro défi, largeur, hauteur, pourcentage de murs.
     * </p>
     *
     * @param cheminFichier chemin vers le fichier CSV
     */
    public void chargerDepuisCSV(String cheminFichier) {
        etapes.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(cheminFichier))) {
            System.out.println("Chargement des étapes depuis " + cheminFichier);
            String ligne = br.readLine(); // ignorer l'entête
            Etape etapeEnCours = null;
            int etapeCourante = -1;

            while ((ligne = br.readLine()) != null) {
                String[] valeurs = ligne.split(",");
                if (valeurs.length != 5) continue;

                int numeroEtape = Integer.parseInt(valeurs[0].trim());
                int numeroDefi = Integer.parseInt(valeurs[1].trim());
                int largeur = Integer.parseInt(valeurs[2].trim());
                int hauteur = Integer.parseInt(valeurs[3].trim());
                int pourcentageMurs = Integer.parseInt(valeurs[4].trim());

                if (etapeEnCours == null || numeroEtape != etapeCourante) {
                    if (etapeEnCours != null) etapes.add(etapeEnCours);
                    etapeEnCours = new Etape(numeroEtape);
                    etapeCourante = numeroEtape;
                }
                int idx = Math.max(0, Math.min(Difficulte.values().length - 1, numeroDefi - 1));

                LabyrintheModele labyrinthe;
                if(etapeCourante <=3){
                    labyrinthe = new LabyrintheAleatoire(largeur, hauteur, pourcentageMurs, etapeCourante, idx);
                } else {
                    labyrinthe = new LabyrintheParfait(largeur, hauteur, pourcentageMurs, etapeCourante, idx);
                }

                Defi defi = new Defi(
                        Difficulte.getDifficulte(idx),
                       labyrinthe, etapeCourante
                );


                etapeEnCours.getDefis().add(defi);
            }

            if (etapeEnCours != null) {
                etapes.add(etapeEnCours);
            }
            System.out.println("Chargement terminé. Nombre d'étapes : " + etapes.size());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Getters et setters

    public void setEtapes(List<Etape> etapes) {
        this.etapes = etapes;
    }

    public LabyrintheModele getLabyrintheActuel() {
        return labyrintheActuel;
    }

    public void setLabyrintheActuel(LabyrintheModele labyrintheActuel) {
        this.labyrintheActuel = labyrintheActuel;
    }

    @Override
    public LabyrintheModele lancerLabyrinthe() {
        return null;
    }

    @Override
    public void demarrer() {

    }

    @Override
    public List<Etape> getEtapes() {
        return etapes;
    }

    /**
     * Retourne l'étape correspondant au numéro donné.
     *
     * @param etape numéro de l'étape
     * @return l'objet {@link Etape} correspondant, ou null si non trouvé
     */
    public Etape getEtape(int etape) {
        for (Etape e : etapes) {
            if (e.getNumero() == etape) {
                return e;
            }
        }
        return null;
    }

    /**
     * Initialise les observateurs pour tous les labyrinthes de chaque défi.
     * <p>
     * Doit être appelé après le chargement des labyrinthes pour réinitialiser les observateurs.
     * </p>
     */
    public void initialiserObs(){
        for (Etape e : etapes) {
            for (Defi d : e.getDefis()) {
                d.getLabyrinthe().reinitialiserObservateurs();
            }
        }
    }
}
