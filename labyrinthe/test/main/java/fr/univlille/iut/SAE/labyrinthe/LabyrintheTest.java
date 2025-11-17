package fr.univlille.iut.SAE.labyrinthe;

import fr.univlille.iut.SAE.labyrinthe.modele.Coordonnee;
import fr.univlille.iut.SAE.labyrinthe.modele.LabyrintheModele;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class LabyrintheTest {

    boolean[][] l = new boolean[][]{
            {false, false, false},
            {false, true, false},
            {false, false, false},


    };
    private LabyrintheModele lab;

    @BeforeEach
    public void setUp(){
        lab = new LabyrintheModele(l,3,3);

        //création des positions entre/sortie
        lab.setEntree(new Coordonnee(0,0));
        lab.setPositionJoueur(lab.getEntree());

        lab.setObservables(new ArrayList<>());
    }

    @Test
    public void testPositionInitialeJoueur() {
        assertEquals(lab.getEntree(), lab.getPositionJoueur(), "Le joueur doit commencer à l'entrée");
    }

    @Test
    public void testDeplacementBas() {
        lab.seDeplacer("bas");
        assertEquals(new Coordonnee(0, 1), lab.getPositionJoueur(), "Le joueur doit se déplacer vers le bas");
    }

    @Test
    public void testCollisionGauche() {
        lab.seDeplacer("bas"); // pour ne pas être à (0,0)
        lab.seDeplacer("gauche");
        assertEquals(new Coordonnee(0, 1), lab.getPositionJoueur(), "Le joueur ne doit pas traverser le mur gauche");
    }

    @Test
    public void testCollisionHaut() {
        lab.seDeplacer("haut");
        lab.seDeplacer("haut");
        assertEquals(new Coordonnee(0, 0), lab.getPositionJoueur(), "Le joueur ne doit pas traverser le mur haut");
    }

    @Test
    public void testCollisionDroite() {
        lab.seDeplacer("droite");
        lab.seDeplacer("droite");
        lab.seDeplacer("droite");
        assertEquals(new Coordonnee(2, 0), lab.getPositionJoueur(), "Le joueur ne doit pas traverser le mur droit");
    }

    @Test
    public void testCollisionBas() {
        lab.seDeplacer("bas");
        lab.seDeplacer("bas");
        lab.seDeplacer("bas");
        assertEquals(new Coordonnee(2, 2), lab.getPositionJoueur(), "Le joueur ne doit pas traverser le mur bas");
    }
    @Test
    public void testDeplacementMur(){
        lab.setPositionJoueur(new Coordonnee(0,1));
        lab.seDeplacer("droite");
        assertEquals(new Coordonnee(0,1),lab.getPositionJoueur());
    }
}