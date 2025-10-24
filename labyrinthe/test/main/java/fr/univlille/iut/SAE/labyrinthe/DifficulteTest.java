package main.java.fr.univlille.iut.SAE.labyrinthe;



import fr.univlille.iut.SAE.labyrinthe.modele.Difficulte;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DifficulteTest {

    @Test
    void testNombreTotalDeDifficultes() {
        assertEquals(3, Difficulte.values().length, "L'énumération doit contenir exactement trois niveaux.");
    }

    @Test
    void testOrdreEtNomsDesDifficultes() {

        // FACILE
        Difficulte facile = Difficulte.values()[0];
        assertEquals(Difficulte.FACILE, facile, "L'élément à l'index 0 doit être FACILE.");
        assertEquals("FACILE", facile.name(), "Le nom de l'énumération doit être 'FACILE'.");
        assertEquals(0, facile.ordinal(), "FACILE doit être 0.");

        // MOYEN
        Difficulte moyen = Difficulte.values()[1];
        assertEquals(Difficulte.MOYEN, moyen, "L'élément à l'index 1 doit être MOYEN.");
        assertEquals("MOYEN", moyen.name(), "Le nom de l'énumération MOYEN doit être 'MOYEN'.");
        assertEquals(1, moyen.ordinal(), "MOYEN doit être 1.");

        // DIFFICILE
        Difficulte difficile = Difficulte.values()[2];
        assertEquals(Difficulte.DIFFICILE, difficile, "L'élément à l'index 2 doit être DIFFICILE.");
        assertEquals("DIFFICILE", difficile.name(), "Le nom de l'énumération doit être 'DIFFICILE'.");
        assertEquals(2, difficile.ordinal(), " DIFFICILE doit être 2.");
    }

    @Test
    void testGetDifficulte_OrdinalMinimum() {
        Difficulte result = Difficulte.getDifficulte(0);
        assertEquals(Difficulte.FACILE, result, "0 doit retourner la difficulté FACILE.");
    }

    @Test
    void testGetDifficulte_OrdinalIntermediaire() {
        Difficulte result = Difficulte.getDifficulte(1);
        assertEquals(Difficulte.MOYEN, result, " 1 doit retourner la difficulté MOYEN.");
    }

    @Test
    void testGetDifficulte_OrdinalMaximum() {
        Difficulte result = Difficulte.getDifficulte(2);
        assertEquals(Difficulte.DIFFICILE, result, "2 doit retourner la difficulté DIFFICILE.");
    }

    @Test
    void testGetDifficulte_OrdinalTropGrand() {
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> {
            Difficulte.getDifficulte(3);
        }, "nombre supérieur à 2 doit lever une ArrayIndexOutOfBoundsException.");
    }

    @Test
    void testGetDifficulte_OrdinalNegatif() {
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> {
            Difficulte.getDifficulte(-1);
        }, "nombre négatif doit lever une ArrayIndexOutOfBoundsException.");
    }
}