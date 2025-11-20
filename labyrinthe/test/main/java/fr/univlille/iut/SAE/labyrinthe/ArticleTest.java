package fr.univlille.iut.SAE.labyrinthe;

import fr.univlille.iut.SAE.labyrinthe.modele.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ArticleTest {

    private Joueur joueur;
    private Boutique boutique;
    private LabyrintheModele laby;

    @BeforeEach
    public void setUp() {
        joueur = new Joueur("Testeur");
        joueur.setArgent(200);
        boutique = new Boutique();

        boolean[][] labStructure = new boolean[][]{
                {false, false, false},
                {false, true, false},
                {false, false, false},
        };
        laby = new LabyrintheModeleStub(labStructure, 3, 3);
        laby.setEntree(new Coordonnee(1, 1));
        laby.setPositionJoueur(laby.getEntree());
    }

    @Test
    public void testUtilisationMarteauNeSupprimeQuUnObjet() {
        Marteau prototypeMarteau = new Marteau();

        // Le joueur achète deux marteaux distincts
        assertTrue(boutique.acheterArticle(joueur, prototypeMarteau));
        assertTrue(boutique.acheterArticle(joueur, prototypeMarteau));

        // Vérifie qu'il en a bien deux dans l'inventaire
        assertEquals(2, joueur.getInventaire().size());
    }
}
