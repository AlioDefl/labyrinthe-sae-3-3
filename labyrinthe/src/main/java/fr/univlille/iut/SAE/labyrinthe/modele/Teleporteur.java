package fr.univlille.iut.SAE.labyrinthe.modele;

import java.io.Serializable;
import java.util.Random;

public class Teleporteur implements Article, Serializable {
    private String nom;
    private int prix;
    private Random rand = new Random();

    public Teleporteur() {
        this.nom = "Teleporteur";
        this.prix = 50;
    }

    @Override
    public String getNom() {
        return nom;
    }

    @Override
    public int getPrix() {
        return prix;
    }
    @Override
    public boolean utilisation(Joueur J, LabyrintheModele laby){
        int ligneAleatoire = rand.nextInt(laby.getHauteur());
        int colonneAleatoire = rand.nextInt(laby.getLargeur());
        Coordonnee coordonnee = new Coordonnee(ligneAleatoire, colonneAleatoire);
        laby.setPositionJoueur(coordonnee);

        // Jouer le son de téléportation
        SoundManager.getInstance().jouerEffet("teleport");

        J.retirerArticle(this);
        laby.notifyObservers();
        return true;
    }


}
