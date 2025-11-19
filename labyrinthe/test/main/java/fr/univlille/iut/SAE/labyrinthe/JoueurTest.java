package fr.univlille.iut.SAE.labyrinthe;

import fr.univlille.iut.SAE.labyrinthe.modele.*;
import org.junit.jupiter.api.*;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class JoueurTest {

    private static final String NOM_TEST = "Enzo";
    private Article article1;
    private Article article2;

    @BeforeEach
    public void setUp() {
        // Création des articles avant chaque test
        article1 = new Marteau();
        article2 = new PotionVitesse();
        // Création des articles Marteau avant chaque test
        article1 = new Marteau();
        article2 = new Marteau(); // deuxième marteau distinct
    }

    // -------------------------------------------------------------------------
    //  Constructeurs
    // -------------------------------------------------------------------------

    @Test
    public void testConstructeurComplet() {
        Joueur joueur = new Joueur(NOM_TEST, 150, 3);

        assertEquals(NOM_TEST, joueur.getNom());
        assertEquals(150, joueur.getScore());
        assertEquals(3, joueur.getEtapeMax());

        assertEquals(100, joueur.getArgent());
        assertEquals(0, joueur.getInventaire().size());
        assertTrue(joueur.getDifficultesDebloquees()[0]);  // facile débloqué
        assertFalse(joueur.getDifficultesDebloquees()[1]);
        assertFalse(joueur.getDifficultesDebloquees()[2]);
    }

    @Test
    public void testConstructeurNomSeulement() {
        Joueur joueur = new Joueur(NOM_TEST);

        assertEquals(NOM_TEST, joueur.getNom());
        assertEquals(0, joueur.getScore());
        assertEquals(0, joueur.getEtapeMax());
    }

    // -------------------------------------------------------------------------
    //  Score & Étape
    // -------------------------------------------------------------------------

    @Test
    public void testAjouterScore() {
        Joueur joueur = new Joueur(NOM_TEST, 50, 1);

        joueur.ajouterScore(25);
        assertEquals(75, joueur.getScore());

        joueur.ajouterScore(-10);
        assertEquals(65, joueur.getScore());
    }

    @Test
    public void testSetEtapeMax() {
        Joueur joueur = new Joueur(NOM_TEST);
        joueur.setEtapeMax(7);
        assertEquals(7, joueur.getEtapeMax());
    }

    @Test
    public void testIncrSave() {
        Joueur joueur = new Joueur(NOM_TEST);
        assertEquals(0, joueur.getSave());
        joueur.incrSave();
        joueur.incrSave();
        assertEquals(2, joueur.getSave());
    }

    // -------------------------------------------------------------------------
    //  Difficultés
    // -------------------------------------------------------------------------

    @Test
    public void testDebloquerDifficulte() {
        Joueur joueur = new Joueur(NOM_TEST);

        assertFalse(joueur.estDifficulteDebloquee(Difficulte.MOYEN));
        joueur.debloquerDifficulte(Difficulte.MOYEN);
        assertTrue(joueur.estDifficulteDebloquee(Difficulte.MOYEN));
    }

    // -------------------------------------------------------------------------
    //  Gestion de l'argent
    // -------------------------------------------------------------------------

    @Test
    public void testArgentAjoutRetrait() {
        Joueur joueur = new Joueur(NOM_TEST);

        joueur.setArgent(200);
        assertEquals(200, joueur.getArgent());

        joueur.ajouterArgent(50);
        assertEquals(250, joueur.getArgent());

        assertTrue(joueur.retirerArgent(100));
        assertEquals(150, joueur.getArgent());

        assertFalse(joueur.retirerArgent(1000)); // impossible
        assertEquals(150, joueur.getArgent());
    }

    @Test
    public void testSetArgentNePeutPasEtreNegatif() {
        Joueur joueur = new Joueur(NOM_TEST);
        joueur.setArgent(-200);
        assertEquals(0, joueur.getArgent());
    }

    @Test
    public void testResetArgent() {
        Joueur joueur = new Joueur(NOM_TEST);
        joueur.setArgent(500);
        joueur.resetArgent();
        assertEquals(0, joueur.getArgent());
    }

    // -------------------------------------------------------------------------
    //  Inventaire
    // -------------------------------------------------------------------------

    @Test
    public void testAjoutInventaire() {
        Joueur joueur = new Joueur(NOM_TEST);
        joueur.ajouterArticle(article1);

        assertTrue(joueur.possedeArticle(article1));
        assertEquals(1, joueur.getTailleInventaire());
    }

    @Test
    public void testRetirerArticle() {
        Joueur joueur = new Joueur(NOM_TEST);
        joueur.ajouterArticle(article2);
        joueur.retirerArticle(article2);

        assertFalse(joueur.possedeArticle(article2));
        assertEquals(0, joueur.getTailleInventaire());
    }
    @Test
    public void testSetInventaireRemplaceCompletement() {
        Joueur joueur = new Joueur(NOM_TEST);
        List<Article> liste = new ArrayList<>();

        liste.add(article1);
        liste.add(article2);

        joueur.setInventaire(liste);

        assertEquals(2, joueur.getTailleInventaire());
    }

    @Test
    public void testGetInventaireEstUneCopie() {
        Joueur joueur = new Joueur(NOM_TEST);
        joueur.ajouterArticle(article1);

        List<Article> copie = joueur.getInventaire();
        copie.clear();

        assertEquals(1, joueur.getTailleInventaire(), "L'inventaire interne ne doit PAS être modifié.");
    }

    // -------------------------------------------------------------------------
    //  Achat
    // -------------------------------------------------------------------------


    @Test
    public void testAchatReussi() {
        Joueur joueur = new Joueur(NOM_TEST);
        joueur.setArgent(200);

        boolean achat = joueur.acheterArticle(article1);

        assertTrue(achat);
        assertEquals(150, joueur.getArgent()); // 200 - 50
        assertTrue(joueur.possedeArticle(article1));
    }

    @Test
    public void testAchatImpossiblePasAssezArgent() {
        Joueur joueur = new Joueur(NOM_TEST);
        joueur.setArgent(20);

        boolean achat = joueur.acheterArticle(article1);

        assertFalse(achat);
        assertEquals(20, joueur.getArgent());
        assertFalse(joueur.possedeArticle(article1));
    }

    @Test
    public void testAchatArticleNull() {
        Joueur joueur = new Joueur(NOM_TEST);
        assertFalse(joueur.acheterArticle(null));
    }

    // -------------------------------------------------------------------------
    //  toString()
    // -------------------------------------------------------------------------

    @Test
    public void testToStringNonVide() {
        Joueur joueur = new Joueur(NOM_TEST);
        String s = joueur.toString();
        assertTrue(s.contains("Joueur{"));
        assertTrue(s.contains(NOM_TEST));
    }
}
