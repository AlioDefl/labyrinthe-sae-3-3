package main.java.fr.univlille.iut.SAE.labyrinthe;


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
        mode = new ModeLibre(LARGEUR_TEST, HAUTEUR_TEST, POURCENTAGE_TEST);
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
        // Récup l'état initial
        LabyrintheModele laby = mode.getLabyrinthe();
        int mursInitiaux = 0; // Compteur de murs

        // vérif qu'il y a des murs après la génération.

        // Lance la génération du labyrinthe
        mode.Lancer();

        //  Vérif que le labyrinthe a bien une entrée et une sortie vides
        assertEquals(false, laby.getGrille()[0][0]);
        assertEquals(false, laby.getGrille()[LARGEUR_TEST - 1][HAUTEUR_TEST - 1]);

        //  Vérifie qu'il existe bien des murs après la génération
        int mursApresLancer = 0;
        for (int i = 0; i < LARGEUR_TEST; i++) {
            for (int j = 0; j < HAUTEUR_TEST; j++) {
                if (laby.getGrille()[i][j]) {
                    mursApresLancer++;
                }
            }
        }
        assertTrue(mursApresLancer > 0, "Le labyrinthe doit contenir des murs après la génération.");
    }
}