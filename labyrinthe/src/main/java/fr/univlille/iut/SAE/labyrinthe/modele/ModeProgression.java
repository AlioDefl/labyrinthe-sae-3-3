package fr.univlille.iut.SAE.labyrinthe.modele;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;


public class ModeProgression extends ModeDeJeu {
    private List<Etape> etapes;
    private LabyrintheModele labyrintheActuel;

    public ModeProgression() {
        this.etapes = new ArrayList<>();
        this.labyrintheActuel = etapes.get(0).getDefis().get(0).getLabyrinthe();
    }

    public void chargerDepuisCSV(String cheminFichier) {
        etapes.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(cheminFichier))) {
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
                Defi defi = new Defi(
                        Difficulte.getDifficulte(idx),
                        new LabyrintheModele(largeur, hauteur, pourcentageMurs)
                );
                etapeEnCours.getDefis().add(defi);
            }

            if (etapeEnCours != null) {
                etapes.add(etapeEnCours);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public List<Etape> getEtapes() {
        return etapes;
    }

    public void setEtapes(List<Etape> etapes) {
        this.etapes = etapes;
    }

    public LabyrintheModele getLabyrintheActuel() {
        return labyrintheActuel;
    }

    public void setLabyrintheActuel(LabyrintheModele labyrintheActuel) {
        this.labyrintheActuel = labyrintheActuel;
    }
}