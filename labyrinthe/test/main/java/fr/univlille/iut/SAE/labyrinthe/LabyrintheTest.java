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
    public void setUp() {
        lab = new LabyrintheModele(l, 3, 3);
        lab.setEntree(new Coordonnee(0, 0));
        lab.setPositionJoueur(lab.getEntree());
        lab.setObservables(new ArrayList<>());
    }

    // Test déplacement gauche (hors limites, ne doit pas bouger)
    @Test
    public void testDeplacementGaucheLimite() {
        lab.seDeplacer("gauche");
        assertEquals(new Coordonnee(0, 0), lab.getPositionJoueur());
    }

    // Test collision contre un mur (droite depuis (0,1) - doit rester sur place)
    @Test
    public void testCollisionMur() {
        lab.setPositionJoueur(new Coordonnee(0, 1));
        lab.seDeplacer("droite");
        assertEquals(new Coordonnee(0, 1), lab.getPositionJoueur());
    }

    // Test déplacement haut (retour case entrée)
    @Test
    public void testDeplacementHaut() {
        lab.seDeplacer("bas");
        lab.seDeplacer("haut");
        assertEquals(new Coordonnee(0, 0), lab.getPositionJoueur());
    }

    // Test que la position entrée est bien initialisée
    @Test
    public void testPositionEntreeInitiale() {
        assertEquals(new Coordonnee(0, 0), lab.getPositionJoueur());
    }

    // Test la présence d'un mur dans la grille
    @Test
    public void testPresenceMurDansGrille() {
        assertTrue(lab.getGrille()[1][1]); // case (1,1) doit être un mur
        assertFalse(lab.getGrille()[0][0]); // case (0,0) doit être libre
    }
}
