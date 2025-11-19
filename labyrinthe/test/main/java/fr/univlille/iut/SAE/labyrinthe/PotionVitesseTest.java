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
        // Objets testés
        potion1 = new PotionVitesse();
        potion2 = new PotionVitesse();

        // Labyrinthe avec constructeur par défaut (que tu ajoutes dans la classe)
        laby = new LabyrintheModele(10, 10, 50);

        // Joueur test
        joueur = new Joueur("test");
    }

    @Test
    void testConstructeur() {
        assertEquals("Potion de vitesse", potion1.getNom(), "Nom incorrect");
        assertEquals(50, potion1.getPrix(), "Prix incorrect");
        assertNotEquals(potion1, potion2, "Deux potions doivent avoir des IDs différents");
    }

    @Test
    void testUtilisation() {
        joueur.ajouterArticle(potion1);

        int coupsAvant = laby.getCoupsRestants();

        boolean result = potion1.utilisation(joueur, laby);

        assertTrue(result, "utilisation() doit retourner true");
        assertEquals(coupsAvant + 10, laby.getCoupsRestants(), "Les coups doivent augmenter de 10");
        assertFalse(joueur.getInventaire().contains(potion1), "La potion doit être retirée de l'inventaire");
    }

    @Test
    void testEqualsEtHashCode() {
        assertEquals(potion1, potion1, "Une potion doit être égale à elle-même");
        assertNotEquals(potion1, potion2, "Deux potions différentes doivent être différentes");
        assertNotEquals(potion1.hashCode(), potion2.hashCode(), "Les hashcodes doivent être différents");
    }

    @Test
    void testToString() {
        String str = potion1.toString();
        assertTrue(str.contains("Potion de vitesse"), "toString doit contenir le nom");
        assertTrue(str.contains("id"), "toString doit contenir l'id");
        assertTrue(str.contains("prix"), "toString doit contenir le prix");
        assertTrue(str.contains("bonus"), "toString doit mentionner le bonus");
    }
}
