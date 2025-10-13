package fr.univlille.iut.SAE.labyrinthe.modele;

public class Etape {
    private int numero;
    private List<Defi> defis;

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
}