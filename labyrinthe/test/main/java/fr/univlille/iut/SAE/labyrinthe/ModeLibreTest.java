package fr.univlille.iut.SAE.labyrinthe;


import fr.univlille.iut.SAE.labyrinthe.modele.LabyrintheAleatoire;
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
        assertEquals("aléatoire", mode.getTypeLabyrinthe());
    }

    @Test
    void testCreationLabyrintheModele() {
        // Vérifie qu'une instance de LabyrintheModele a bien été créée
        assertNotNull(mode.getLabyrinthe(), "LabyrintheModele ne doit pas être null ");
        assertTrue(mode.getLabyrinthe() instanceof LabyrintheAleatoire, "Le mode aléatoire doit produire un LabyrintheAleatoire.");

        // Vérifie que le LabyrintheModele a les bons parametres
        assertEquals(LARGEUR_TEST, mode.getLabyrinthe().getLargeur(), "Le labyrinthe doit avoir la bonne largeur.");
        assertEquals(HAUTEUR_TEST, mode.getLabyrinthe().getHauteur(), "Le labyrinthe doit avoir la bonne hauteur.");
        LabyrintheAleatoire labyAleatoire = (LabyrintheAleatoire) mode.getLabyrinthe();
        assertEquals(POURCENTAGE_TEST, labyAleatoire.getPourcentageMur(), "Le labyrinthe doit avoir le bon pourcentage de murs.");
    }

    @Test
    void testLancerNeModifiePasLeLabyrinthe() {
        LabyrintheModele labyAvant = mode.getLabyrinthe();

        assertDoesNotThrow(() -> mode.Lancer(), "Lancer ne doit pas lever d'exception même sans implémentation.");

        assertSame(labyAvant, mode.getLabyrinthe(), "Sans implémentation, Lancer ne doit pas remplacer le labyrinthe existant.");
    }
}