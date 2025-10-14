package fr.univlille.iut.SAE.labyrinthe.controleur;

import fr.univlille.iut.SAE.labyrinthe.modele.LabyrintheModele;

public class Controleur{
    private LabyrintheModele modele;

    public Controleur(LabyrintheModele modele) {
        this.modele = modele;
    }

    public void seDeplacer(String direction) {
        modele.seDeplacer(direction);
    }

}
