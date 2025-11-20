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
            {false, false, false},
            {false, false, false},
    };

    private LabyrintheModele lab;

    @BeforeEach
    public void setUp() {
        lab = new LabyrintheModeleStub(l, 3, 3);

        // Supprimer tous les murs pour les tests
        for (int i = 0; i < 2; i++)
            for (int j = 0; j < 3; j++)
                lab.getMurVerticaux()[i][j] = false;

        for (int i = 0; i < 2; i++)
            for (int j = 0; j < 3; j++)
                lab.getMurHorizontaux()[i][j] = false;

        // Position joueur/entrée
        lab.setEntree(new Coordonnee(0, 0));
        lab.setPositionJoueur(lab.getEntree());

        lab.setObservables(new ArrayList<>());
    }

    @Test
    public void testPositionInitialeJoueur() {
        assertEquals(lab.getEntree(), lab.getPositionJoueur(),
                "Le joueur doit commencer à l'entrée");
    }

    @Test
    public void testDeplacementBas() {
        lab.seDeplacer("bas");
        assertEquals(new Coordonnee(1, 0), lab.getPositionJoueur(),
                "Le joueur doit se déplacer vers le bas");
    }

    @Test
    public void testCollisionGauche() {
        lab.seDeplacer("bas"); // passe en (1,0)
        lab.seDeplacer("gauche"); // impossible car mur extérieur
        assertEquals(new Coordonnee(1, 0), lab.getPositionJoueur(),
                "Le joueur ne doit pas traverser le mur gauche");
    }

    @Test
    public void testCollisionHaut() {
        lab.seDeplacer("haut"); // impossible car déjà en haut
        assertEquals(new Coordonnee(0, 0), lab.getPositionJoueur(),
                "Le joueur ne doit pas traverser le mur du haut");
    }

    @Test
    public void testCollisionDroite() {
        lab.seDeplacer("droite");
        lab.seDeplacer("droite");
        lab.seDeplacer("droite"); // dépassement impossible
        assertEquals(new Coordonnee(0, 2), lab.getPositionJoueur(),
                "Le joueur ne doit pas dépasser le mur droit");
    }

    @Test
    public void testCollisionBas() {
        lab.seDeplacer("bas");
        lab.seDeplacer("bas");
        lab.seDeplacer("bas"); // dépassement impossible
        assertEquals(new Coordonnee(2, 0), lab.getPositionJoueur(),
                "Le joueur ne doit pas dépasser le bas du labyrinthe");
    }

    @Test
    public void testDeplacementMur() {
        // Ajouter un mur manuellement
        lab.getMurVerticaux()[0][1] = true; // mur entre (1,0) et (1,1)

        lab.setPositionJoueur(new Coordonnee(1, 0));
        lab.seDeplacer("droite");

        assertEquals(new Coordonnee(1, 0), lab.getPositionJoueur(),
                "Le joueur ne doit pas passer un mur interne");
    }
}
