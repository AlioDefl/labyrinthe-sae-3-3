package main.java.fr.univlille.iut.SAE.labyrinthe;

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
    public void testDeplacementsJoueur(){
        assertEquals(lab.getPositionJoueur(), lab.getEntree());

        //déplacement
        lab.seDeplacer("bas");
        assertEquals(new Coordonnee(0,1), lab.getPositionJoueur());

        //déplacement collision gauche
        lab.seDeplacer("gauche");
        assertEquals(new Coordonnee(0,1), lab.getPositionJoueur());

        //déplacement collision haut
        lab.seDeplacer("haut");
        lab.seDeplacer("haut");
        assertEquals(new Coordonnee(0,0), lab.getPositionJoueur());

        //déplacement collision droite
        lab.seDeplacer("droite");
        lab.seDeplacer("droite");
        lab.seDeplacer("droite");
        assertEquals(new Coordonnee(2,0), lab.getPositionJoueur());

        //déplacement collision bas
        lab.seDeplacer("bas");
        lab.seDeplacer("bas");
        lab.seDeplacer("bas");
        assertEquals(new Coordonnee(2,2), lab.getPositionJoueur());
    }
    @Test
    public void testDeplacementMur(){
        lab.setPositionJoueur(new Coordonnee(0,1));
        lab.seDeplacer("droite");
        assertEquals(new Coordonnee(0,1),lab.getPositionJoueur());
    }
}