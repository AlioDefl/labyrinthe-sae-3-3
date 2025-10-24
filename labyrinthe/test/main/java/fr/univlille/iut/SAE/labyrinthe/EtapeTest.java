package main.java.fr.univlille.iut.SAE.labyrinthe;


import fr.univlille.iut.SAE.labyrinthe.modele.Defi;
import fr.univlille.iut.SAE.labyrinthe.modele.Difficulte;
import fr.univlille.iut.SAE.labyrinthe.modele.Etape;
import fr.univlille.iut.SAE.labyrinthe.modele.LabyrintheModele;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;


class DefiSimule extends Defi {
    private boolean etatReussi = false;

    public DefiSimule() {
        super(Difficulte.FACILE, new LabyrintheModele(1, 1, 0, 1, 0), 1);
    }

    @Override public boolean isReussi() { return etatReussi; }
    @Override public void validerDefi() { this.etatReussi = true; }
    @Override public void setReussi() { this.etatReussi = true; } // Simule la réussite du labyrinthe interne
}

public class EtapeTest {

    private Etape etape;
    private DefiSimule defi1;
    private DefiSimule defi2;

    @BeforeEach
    public void setUp() {
        etape = new Etape(1);
        defi1 = new DefiSimule();
        defi2 = new DefiSimule();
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

    @Test
    void testUpdateDefis() {
        // UpdateDefis met les défis en réussi (selon DefiSimule)
        etape.UpdateDefis();

        // Vérifie l'état interne des défis
        assertTrue(defi1.isReussi());
        assertTrue(defi2.isReussi());

        // Vérifie si l'étape peut être validée suite à la mise à jour
        etape.validerEtape();
        assertTrue(etape.isReussi(), "L'étape doit être validée après UpdateDefis.");
    }
}
