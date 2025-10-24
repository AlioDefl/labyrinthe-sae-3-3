package fr.univlille.iut.SAE.labyrinthe.modele;
import java.io.Serializable;
import java.util.List;
import java.util.ArrayList;

/**
 * Représente une étape dans un parcours de labyrinthe.
 * <p>
 * Une étape possède un numéro, une liste de défis et un indicateur de réussite.
 * </p>
 */
public class Etape implements Serializable {

    /** Le numéro de l'étape */
    private int numero;

    /** La liste des défis de l'étape */
    private List<Defi> defis;

    /** Indique si l'étape a été réussie */
    private boolean reussi;

    /**
     * Crée une nouvelle étape avec un numéro donné.
     * La liste des défis est initialisée vide.
     *
     * @param numero le numéro de l'étape
     */
    public Etape(int numero) {
        this.numero = numero;
        this.defis = new ArrayList<>();
    }

    // Getters et setters
    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public List<Defi> getDefis() {
        return defis;
    }

    public void setDefis(List<Defi> defis) {
        this.defis = defis;
    }

    public boolean isReussi() {
        return reussi;
    }

    /**
     * Valide l'étape si au moins un des défis a été réussi.
     */
    public void validerEtape() {
        for (Defi defi : defis) {
            if (defi.isReussi()) {
                this.reussi = true;
            }
        }
    }
    /**
     * Met à jour l'état de réussite de tous les défis de l'étape.
     */
    public void UpdateDefis() {
        for (Defi defi : defis) {
            defi.setReussi();
            System.out.println(defi.reussi);
        }
    }
}
