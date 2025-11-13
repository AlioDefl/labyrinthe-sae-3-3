package fr.univlille.iut.SAE.labyrinthe.modele;

import java.io.Serializable;
import java.util.List;

/**
 * Mode de jeu "Libre" où le joueur peut explorer un labyrinthe généré
 * selon les paramètres de largeur, hauteur et type (Aléatoire ou Parfait).
 */
public class ModeLibre implements ModeDeJeu, Serializable {

    private int largeur;
    private int hauteur;
    private int pourcentage;
    private LabyrintheModele labyrinthe;
    private String typeLabyrinthe;

    /**
     * Constructeur du mode libre.
     *
     * @param largeur    largeur du labyrinthe
     * @param hauteur    hauteur du labyrinthe
     * @param pourcentage pourcentage de murs dans le labyrinthe (pour Aléatoire)
     * @param typeLabyrinthe Type de labyrinthe ("aleatoire" ou "parfait")
     * @param distanceMinimale Distance minimale entre entrée/sortie (pour Parfait)
     */
    public ModeLibre(int largeur, int hauteur, int pourcentage, String typeLabyrinthe, int distanceMinimale) {
        this.largeur = largeur;
        this.hauteur = hauteur;
        this.pourcentage = pourcentage;
        this.typeLabyrinthe = typeLabyrinthe;

        if ("parfait".equalsIgnoreCase(typeLabyrinthe)) {
            this.labyrinthe = new LabyrintheParfait(largeur, hauteur, distanceMinimale);
        } else {
            this.labyrinthe = new LabyrintheModele(largeur, hauteur, pourcentage);
        }
        this.labyrinthe.genererLaby();
    }

    public ModeLibre(LabyrintheModele labyrinthe) {
        this.labyrinthe = labyrinthe;
        this.largeur = labyrinthe.getLargeur();
        this.hauteur = labyrinthe.getHauteur();
        this.pourcentage = labyrinthe.getPourcentageMur();
    }

    /**
     * Lance le labyrinthe en générant les chemins et les murs.
     */
    public void Lancer() {
    }

    // Getters et setters

    public int getLargeur() {
        return largeur;
    }

    public void setLargeur(int largeur) {
        this.largeur = largeur;
    }

    public int getHauteur() {
        return hauteur;
    }

    public void setHauteur(int hauteur) {
        this.hauteur = hauteur;
    }

    public int getPourcentage() {
        return pourcentage;
    }

    public void setPourcentage(int pourcentage) {
        this.pourcentage = pourcentage;
    }

    public LabyrintheModele getLabyrinthe() {
        return labyrinthe;
    }

    public void setLabyrinthe(LabyrintheModele labyrinthe) {
        this.labyrinthe = labyrinthe;
    }

    public String getTypeLabyrinthe() {
        return typeLabyrinthe;
    }

    public void setTypeLabyrinthe(String typeLabyrinthe) {
        this.typeLabyrinthe = typeLabyrinthe;
    }

    @Override
    public LabyrintheModele lancerLabyrinthe() {
        return labyrinthe;
    }

    @Override
    public void demarrer() {

    }

    @Override
    public List<Etape> getEtapes() {
        return null;
    }

    @Override
    public Etape getEtape(int numero) {
        return null;
    }

    @Override
    public void initialiserObs() {
        if (labyrinthe != null) {
            labyrinthe.reinitialiserObservateurs();
        }
    }
}