package fr.univlille.iut.SAE.labyrinthe;

import fr.univlille.iut.SAE.labyrinthe.modele.Coordonnee;
import fr.univlille.iut.SAE.labyrinthe.modele.LabyrintheModele;

import java.util.ArrayList;

/**
 * Implémentation minimale de {@link LabyrintheModele} dédiée aux tests.
 * Elle expose les mêmes constructeurs que ceux utilisés historiquement et
 * neutralise la génération aléatoire pour garantir un environnement déterministe.
 */
class LabyrintheModeleStub extends LabyrintheModele {

    LabyrintheModeleStub(int largeur, int hauteur) {
        super(largeur, hauteur);
        initialiserPositions();
    }

    LabyrintheModeleStub(boolean[][] grille, int largeur, int hauteur) {
        super(grille, largeur, hauteur);
        initialiserPositions();
    }

    private void initialiserPositions() {
        this.entree = new Coordonnee(0, 0);
        this.sortie = new Coordonnee(Math.max(0, hauteur - 1), Math.max(0, largeur - 1));
        this.positionJoueur = new Coordonnee(entree.getX(), entree.getY());
        if (this.getObservables() == null) {
            this.setObservables(new ArrayList<>());
        }
    }

    @Override
    public void genererLaby() {
        // Pas de génération automatique pour les tests.
    }
}

