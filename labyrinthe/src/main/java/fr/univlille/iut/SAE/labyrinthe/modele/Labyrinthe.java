package fr.univlille.iut.SAE.labyrinthe.modele;

import fr.univlille.iut.SAE.labyrinthe.vue.JeuObservateur;

import java.util.List;
import java.util.Random;

public interface Labyrinthe {

    void add(JeuObservateur observateur);

    void remove(JeuObservateur observateur);

    public void genererLaby(int pourcentageMurs, int largeur, int hauteur);

    public void seDeplacer(String direction);


    //Getter et Setter


    public boolean[][] getGrille();
    public void setGrille(boolean[][] grille);

    public int getLargeur();

    public void setLargeur(int largeur);
    public int getHauteur();

    public void setHauteur(int hauteur);

    public double getPourcentageMur();

    public void setPourcentageMur(double pourcentageMur);

    public Coordonnee getEntree();
    public void setEntree(Coordonnee entree);

    public Coordonnee getSortie();

    public void setSortie(Coordonnee sortie);
    public Coordonnee getPositionJoueur();

    public void setPositionJoueur(Coordonnee positionJoueur);

    public List<JeuObservateur> getObservables();
}

