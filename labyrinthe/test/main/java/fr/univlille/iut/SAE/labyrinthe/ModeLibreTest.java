package fr.univlille.iut.SAE.labyrinthe;


import fr.univlille.iut.SAE.labyrinthe.modele.LabyrintheModele;
import fr.univlille.iut.SAE.labyrinthe.modele.ModeLibre;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ModeLibreTest {

    private ModeLibre mode;
    private static final int LARGEUR_TEST = 20;
    private static final int HAUTEUR_TEST = 15;
    private static final int POURCENTAGE_TEST = 30;

    @BeforeEach
    public void setUp() {
        // Initialisation du ModeLibre avec des paramètres spécifiques
        mode = new ModeLibre(LARGEUR_TEST, HAUTEUR_TEST, POURCENTAGE_TEST,"aléatoire",10);
    }

    @Test
    void testInitialisationParametres() {
        // Vérifie que les paramètres sont corrects
        assertEquals(LARGEUR_TEST, mode.getLargeur());
        assertEquals(HAUTEUR_TEST, mode.getHauteur());
        assertEquals(POURCENTAGE_TEST, mode.getPourcentage());
    }

    @Test
    void testCreationLabyrintheModele() {
        // Vérifie qu'une instance de LabyrintheModele a bien été créée
        assertNotNull(mode.getLabyrinthe(), "LabyrintheModele ne doit pas être null ");

        // Vérifie que le LabyrintheModele a les bons parametres
        assertEquals(LARGEUR_TEST, mode.getLabyrinthe().getLargeur(), "Le labyrinthe doit avoir la bonne largeur.");
        assertEquals(HAUTEUR_TEST, mode.getLabyrinthe().getHauteur(), "Le labyrinthe doit avoir la bonne hauteur.");
        assertEquals(POURCENTAGE_TEST, mode.getLabyrinthe().getPourcentageMur(), "Le labyrinthe doit avoir le bon pourcentage de murs.");
    }

    @Test
    void testLancerGenereLabyrinthe() {

        mode.Lancer();

        LabyrintheModele laby = mode.getLabyrinthe();

        // Vérifier qu'il existe des murs horizontaux ou verticaux
        int nbMurs = 0;

        // Murs verticaux
        for (int i = 0; i < laby.getMurVerticaux().length; i++) {
            for (int j = 0; j < laby.getMurVerticaux()[0].length; j++) {
                if (laby.getMurVerticaux()[i][j]) nbMurs++;
            }
        }

        // Murs horizontaux
        for (int i = 0; i < laby.getMurHorizontaux().length; i++) {
            for (int j = 0; j < laby.getMurHorizontaux()[0].length; j++) {
                if (laby.getMurHorizontaux()[i][j]) nbMurs++;
            }
        }

        assertTrue(nbMurs > 0, "Le labyrinthe doit contenir des murs après génération.");
    }
}