package main.java.fr.univlille.iut.SAE.labyrinthe;

import fr.univlille.iut.SAE.labyrinthe.modele.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestArticle {

    private Joueur joueur;
    private Boutique boutique;
    private LabyrintheModele laby;

    @BeforeEach
    public void setUp() {
        joueur = new Joueur("Testeur");
        joueur.setArgent(200); // donne un peu d’argent
        boutique = new Boutique();

        boolean[][] labStructure = new boolean[][]{
                {false, false, false},
                {false, true, false},
                {false, false, false},
        };
        laby = new LabyrintheModele(labStructure, 3, 3);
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
        assertEquals(2, joueur.getInventaire().size(), "Le joueur devrait avoir 2 marteaux");

        // Utilisation du premier marteau
        Article premier = joueur.getInventaire().get(0);
        premier.utilisation(joueur, laby);

        // Après utilisation, il ne devrait en rester qu’un
        assertEquals(1, joueur.getInventaire().size(),
                "Après utilisation d’un marteau, il ne devrait en rester qu’un seul dans l’inventaire");

        // Vérifie que l’autre marteau est toujours présent et bien une instance différente
        Article restant = joueur.getInventaire().get(0);
        assertNotEquals(premier, restant, "Le marteau restant doit être une autre instance");
    }
}
