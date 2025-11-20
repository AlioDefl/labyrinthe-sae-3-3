package fr.univlille.iut.SAE.labyrinthe;

import fr.univlille.iut.SAE.labyrinthe.modele.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class ModeProgressionTest {

    private ModeProgression mode;
    private String chemin;

    @BeforeEach
    public void setUp() throws IOException {
        mode = new ModeProgression();
        chemin = "labyrinthe/docs/ressources/mode_progression.csv";
        mode.chargerDepuisCSV(chemin);
    }

    @Test
    public void testNombreEtapesChargees() {
        assertEquals(6, mode.getEtapes().size(), "Le fichier CSV courant contient 6 étapes.");
    }

    @Test
    public void testNombreDefisParEtape() {
        for (Etape e : mode.getEtapes()) {
            assertEquals(3, e.getDefis().size(), "Chaque étape doit contenir 3 défis");
        }
    }

    @Test
    public void testDifficultesCorrectes() {
        Difficulte[] expected = { Difficulte.FACILE, Difficulte.MOYEN, Difficulte.DIFFICILE };
        for (Etape e : mode.getEtapes()) {
            for (int i = 0; i < 3; i++) {
                assertEquals(expected[i], e.getDefis().get(i).difficulte,
                        "La difficulté doit correspondre à l'ordre du CSV");
            }
        }
    }

    @Test
    public void testLabyrinthesGeneres() {
        for (Etape e : mode.getEtapes()) {
            for (Defi d : e.getDefis()) {
                assertNotNull(d.labyrinthe, "Le labyrinthe ne doit pas être null");
                assertTrue(d.labyrinthe.getLargeur() > 0);
                assertTrue(d.labyrinthe.getHauteur() > 0);
            }
        }
    }

    @Test
    public void testChargementSansErreur() {
        assertDoesNotThrow(() -> mode.chargerDepuisCSV(chemin));
    }
}
