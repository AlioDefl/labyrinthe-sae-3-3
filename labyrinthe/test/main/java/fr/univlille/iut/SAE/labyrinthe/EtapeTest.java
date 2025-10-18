package main.java.fr.univlille.iut.SAE.labyrinthe;

import fr.univlille.iut.SAE.labyrinthe.modele.Defi;
import fr.univlille.iut.SAE.labyrinthe.modele.Difficulte;
import fr.univlille.iut.SAE.labyrinthe.modele.Etape;
import fr.univlille.iut.SAE.labyrinthe.modele.LabyrintheModele;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EtapeTest {

    private Etape etape1;
    private Defi defiA;
    private Defi defiB;

    @BeforeEach
    public void setUp() {

        LabyrintheModele labyFictif = new LabyrintheModele(5, 5, 20);

        etape1 = new Etape(1);
        defiA = new Defi(Difficulte.FACILE, labyFictif);
        defiB = new Defi(Difficulte.DIFFICILE, labyFictif);

        // Ajout des défis à l'étape
        etape1.getDefis().add(defiA);
        etape1.getDefis().add(defiB);
    }

    @Test
    void testInitialisationEtape() {
        // Vérifie que l'étape est créee
        assertEquals(1, etape1.getNumero(), " numéro de l'étape correspond à celui donné.");
        assertEquals(2, etape1.getDefis().size(), "étape contiens les deux défis ajoutés.");
        // Vérifie l'état initial (doit être non réussi)
        assertEquals(false, etape1.isReussi(), "étape pas réussie à l'initialisation.");
    }

    @Test
    void testValiderEtapeAvecUnDefiReussi() {
        // Valide uniquement le premier défi
        defiA.validerDefi();

        // Valide l'étape
        etape1.validerEtape();

        assertEquals(true, etape1.isReussi(), "L'étape doit être réussie si au moins un défi est validé.");
    }

    @Test
    void testValiderEtapeSansDefiReussi() {
        // Aucun défi n'est validé par défaut

        // Valide l'étape
        etape1.validerEtape();

        assertEquals(false, etape1.isReussi(), "L'étape ne doit pas être réussie si aucun défi n'est validé.");
    }
}