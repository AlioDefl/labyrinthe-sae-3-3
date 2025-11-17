package fr.univlille.iut.SAE.labyrinthe;

import fr.univlille.iut.SAE.labyrinthe.modele.Defi;
import fr.univlille.iut.SAE.labyrinthe.modele.Difficulte;
import fr.univlille.iut.SAE.labyrinthe.modele.Etape;
import fr.univlille.iut.SAE.labyrinthe.modele.LabyrintheModele;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;


class DefiSimuleTest {

    private Etape etape;
    private Defi defi1;
    private Defi defi2;

    @BeforeEach
    public void setUp() {
        etape = new Etape(1);
        LabyrintheModele lb = new LabyrintheModele(10,10,70);
        defi1 = new Defi(Difficulte.FACILE, lb,2);
        defi2 = new Defi(Difficulte.DIFFICILE, lb,1);
        etape.getDefis().add(defi1);
        etape.getDefis().add(defi2);
    }

    @Test
    void testEtatInitialEtAccesseurs() {
        // Initialisation
        assertEquals(1, etape.getNumero());
        assertFalse(etape.isReussi());
        assertEquals(2, etape.getDefis().size());

        // Accesseurs
        etape.setNumero(10);
        assertEquals(10, etape.getNumero());
        etape.setDefis(new ArrayList<>());
        assertEquals(0, etape.getDefis().size());
    }

    @Test
    void testValidation_AvecSucces() {
        // Valide un seul défi
        defi1.validerDefi();

        etape.validerEtape();
        assertTrue(etape.isReussi(), "Doit réussir si un défi est validé.");
    }

    @Test
    void testValidation_SansSucces() {
        // Aucun défi n'est validé
        etape.validerEtape();
        assertFalse(etape.isReussi(), "Ne doit pas réussir sans défi validé.");
    }
}
