package fr.univlille.iut.SAE.labyrinthe.modele;
import java.util.List;
import java.util.ArrayList;



public class Etape {
    private int numero;
    private List<Defi> defis;
    private boolean reussi;

    public  Etape(int numero) {
        this.numero = numero;
        this.defis = new ArrayList<>();
    }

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

    public void validerEtape(){
        for(Defi defi : defis){
            if(defi.isReussi()){
                this.reussi = true;
            }
        }
    }
}