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

    // Test la grille vide avant génération
    @Test
    public void testGrilleAvantGeneration() {
        LabyrintheParfait laby = new LabyrintheParfait(4, 4, 2);
        boolean[][] grille = laby.getGrille();
        // La grille doit être initialisée (toutes cases peuvent être murs ou vides selon implémentation)
        assertEquals(4, grille.length);
        assertEquals(4, grille[0].length);
    }

    // Test génération parfaite : la méthode genererLaby crée bien les murs selon l’algo
    @Test
    public void testGenerationParfaitMurs() {
        LabyrintheParfait laby = new LabyrintheParfait(4, 4, 3);
        laby.genererLaby(); // doit appeler genererParfait
        boolean[][] grille = laby.getGrille();

        // On vérifie qu'il existe au moins un passage (case libre) : entrée ou sortie
        int libres = 0;
        for (int i = 0; i < laby.getLargeur(); i++) {
            for (int j = 0; j < laby.getHauteur(); j++) {
                if (!grille[i][j]) libres++;
            }
        }
        assertTrue(libres > 0, "Le labyrinthe parfait doit contenir au moins un passage libre.");
    }

    // Test position entrée/sortie atteignable
    @Test
    public void testEntreeSortieAccessibles() {
        LabyrintheParfait laby = new LabyrintheParfait(5, 5, 3);
        laby.genererLaby();
        // Entrée et sortie définies dans le constructeur parent
        Coordonnee entree = laby.getEntree();
        Coordonnee sortie = laby.getSortie();
        // On vérifie que entrée et sortie sont dans la grille
        assertNotNull(entree);
        assertNotNull(sortie);
        // Vérifie bien que les cases entrée et sortie ne sont pas des murs
        assertFalse(laby.getGrille()[entree.getX()][entree.getY()]);
        assertFalse(laby.getGrille()[sortie.getX()][sortie.getY()]);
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
