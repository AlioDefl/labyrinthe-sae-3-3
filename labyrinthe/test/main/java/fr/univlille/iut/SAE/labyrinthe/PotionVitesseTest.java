package fr.univlille.iut.SAE.labyrinthe;

import static org.junit.jupiter.api.Assertions.*;

import fr.univlille.iut.SAE.labyrinthe.modele.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PotionVitesseTest {

    private PotionVitesse potion1;
    private PotionVitesse potion2;
    private LabyrintheModele laby;
    private Joueur joueur;

    @BeforeEach
    void setUp() {
        // On recrée toujours des instances fraîches pour éviter les interférences
        potion1 = new PotionVitesse();
        potion2 = new PotionVitesse();

        laby = new LabyrintheModele();
        joueur = new Joueur();
    }

    @Test
    void testConstructeur() {
        assertEquals("Potion de vitesse", potion1.getNom());
        assertEquals(50, potion1.getPrix());
        assertNotEquals(potion1, potion2); // ids différents
    }

    @Test
    void testUtilisation() {
        joueur.ajouterArticle(potion1);

        int coupsAvant = laby.getCoupsRestants();
        boolean result = potion1.utilisation(joueur, laby);

        assertTrue(result, "utilisation doit retourner true");
        assertEquals(coupsAvant + 10, laby.getCoupsRestants(), "les coups doivent avoir été augmentés");
        assertFalse(joueur.getArticles().contains(potion1), "la potion doit avoir été retirée du joueur");
    }

    @Test
    void testEqualsEtHashCode() {
        assertEquals(potion1, potion1, "Une potion doit être égale à elle-même");
        assertNotEquals(potion1, potion2, "Deux potions différentes doivent être inégales");
        assertNotEquals(potion1.hashCode(), potion2.hashCode(), "hashCode doit être différent pour des potions différentes");
    }

    @Test
    void testToString() {
        String str = potion1.toString();
        assertTrue(str.contains("Potion de vitesse"));
        assertTrue(str.contains("id"));
        assertTrue(str.contains("prix"));
        assertTrue(str.contains("bonus coups"));
    }
}
