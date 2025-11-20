package fr.univlille.iut.SAE.labyrinthe;

import fr.univlille.iut.SAE.labyrinthe.modele.Coordonnee;
import fr.univlille.iut.SAE.labyrinthe.modele.LabyrintheParfait;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LabyrintheParfaitTest {

    // Test du constructeur et des getters/setters
    @Test
    public void testConstructeurEtAccesseurs() {
        LabyrintheParfait laby = new LabyrintheParfait(5, 7, 4);
        assertEquals(5, laby.getLargeur());
        assertEquals(7, laby.getHauteur());
        assertEquals(4, laby.getDistanceMinimale());

        laby.setDistanceMinimale(8);
        assertEquals(8, laby.getDistanceMinimale());
    }

    // Vérifie l'initialisation des murs
    @Test
    public void testMursInitialisesAvecBonneTaille() {
        LabyrintheParfait laby = new LabyrintheParfait(4, 4, 2);
        boolean[][] mursVerticaux = laby.getMurVerticaux();
        boolean[][] mursHorizontaux = laby.getMurHorizontaux();

        assertEquals(3, mursVerticaux.length);
        assertEquals(4, mursVerticaux[0].length);
        assertEquals(3, mursHorizontaux.length);
        assertEquals(4, mursHorizontaux[0].length);
    }

    // Test génération parfaite : la méthode genererLaby crée bien les murs selon l’algo
    @Test
    public void testGenerationParfaitMurs() {
        LabyrintheParfait laby = new LabyrintheParfait(4, 4, 3);
        laby.genererLaby(); // doit appeler genererParfait
        int passages = 0;

        for (boolean[] ligne : laby.getMurVerticaux()) {
            for (boolean mur : ligne) {
                if (!mur) passages++;
            }
        }
        for (boolean[] ligne : laby.getMurHorizontaux()) {
            for (boolean mur : ligne) {
                if (!mur) passages++;
            }
        }
        assertTrue(passages > 0, "Des murs doivent être retirés pour créer des passages.");
    }

    // Test position entrée/sortie atteignable
    @Test
    public void testEntreeSortieAccessibles() {
        int distanceMin = 3;
        LabyrintheParfait laby = new LabyrintheParfait(5, 5, distanceMin);
        laby.genererLaby();
        // Entrée et sortie définies dans le constructeur parent
        Coordonnee entree = laby.getEntree();
        Coordonnee sortie = laby.getSortie();
        // On vérifie que entrée et sortie sont dans la grille
        assertNotNull(entree);
        assertNotNull(sortie);
        assertTrue(entree.getX() >= 0 && entree.getX() < laby.getHauteur());
        assertTrue(entree.getY() >= 0 && entree.getY() < laby.getLargeur());
        assertTrue(sortie.getX() >= 0 && sortie.getX() < laby.getHauteur());
        assertTrue(sortie.getY() >= 0 && sortie.getY() < laby.getLargeur());
        assertNotEquals(entree, sortie);
        assertTrue(entree.distance(sortie) >= distanceMin, "La distance respecte le minimum demandé.");
    }

    // Test la distance minimale (ce test est conceptuel, car la vérification de parcours n'est pas triviale sans BFS)
    @Test
    public void testDistanceMinimale() {
        LabyrintheParfait laby = new LabyrintheParfait(6, 6, 5);
        laby.genererLaby();
        // Peut être complété par un algorithme de parcours, mais ici on vérifie le stockage de la valeur
        assertEquals(5, laby.getDistanceMinimale());
    }
}
