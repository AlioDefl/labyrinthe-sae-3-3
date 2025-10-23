package main.java.fr.univlille.iut.SAE.labyrinthe;

import fr.univlille.iut.SAE.labyrinthe.modele.Defi;
import fr.univlille.iut.SAE.labyrinthe.modele.Difficulte;
import fr.univlille.iut.SAE.labyrinthe.modele.LabyrintheModele;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DefiTest {

    private LabyrintheModele labtest;
    private Defi defiFacile;

    @BeforeEach
    public void setUp() {
        labtest = new LabyrintheModele(10, 10, 10);
        // 2. Création défi difficulté FACILE
        defiFacile = new Defi(Difficulte.FACILE, labtest, 1);
    }

    @Test
    void testInitialisationDefi() {
        // Un défi = non réussi et zéro essai au départ
        assertEquals(false, defiFacile.isReussi(), "Un défi commence comme non réussi");
        assertEquals(0, defiFacile.getNbEssais(), "Le nb essais = 0 au départ");
        assertEquals(Difficulte.FACILE, defiFacile.getDifficulte(), "La difficulté est FACILE.");
        assertNotNull(defiFacile.getLabyrinthe(), " labyrinthe associé  pas null.");
    }

    @Test
    void testValidationDefi() {
        // Vérif validerDefi()
        defiFacile.validerDefi();
        assertEquals(true, defiFacile.isReussi(), " défi doit être marqué comme réussi.");
    }

    @Test
    void testSetters() {
        // Test maj essais et difficultés

        defiFacile.setNbEssais(5);
        assertEquals(5, defiFacile.getNbEssais(), "nb essais mis à jour.");

        defiFacile.setDifficulte(Difficulte.DIFFICILE);
        assertEquals(Difficulte.DIFFICILE, defiFacile.getDifficulte(), "difficulté doit être changée.");
    }

    @Test
    void testToStringContientDifficulte() {
        // Vérif que toString contient la difficulté
        String output = defiFacile.toString();
        assertTrue(output.contains("FACILE"), "toString contient difficulté du défi.");
    }
}