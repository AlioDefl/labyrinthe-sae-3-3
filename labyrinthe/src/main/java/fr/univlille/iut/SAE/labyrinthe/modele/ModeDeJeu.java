package fr.univlille.iut.SAE.labyrinthe.modele;

import java.util.List;

public interface ModeDeJeu {


    //TODO
    public  LabyrintheModele lancerLabyrinthe();

    //TODO
    public  void demarrer();

    public List<Etape> getEtapes();


    public Etape getEtape(int numero);

    void initialiserObs();
}