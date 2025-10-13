package fr.univlille.iut.SAE.labyrinthe.modele;
import java.util.Random;

public class Labyrinthe{
    private boolean[][] laby;
    private int length;
    private int width;
    private boolean canSeeAll;
    Random rand = new Random();


    public Labyrinthe(double PourcentageMur, int length, int width){
        this.laby = gernererLaby(PourcentageMur, length, width);
        this.length=length;
        this.width=width;
        this.canSeeAll=true;
    }

        public Labyrinthe(boolean[][]laby,int length, int width){
        this.laby = laby;
        this.length=length;
        this.width=width;
        this.canSeeAll=true;
    }

    public String afficheLaby(){
        String lab="";
        for (int i = 0;i<this.length;i++){
            for (int j = 0; j<this.width;j++){
                if(this.laby[i][j]==true){
                    lab=lab+"■";
                }else{
                    lab=lab+"□";

                }
            }
            lab=lab+"\n";
        }
        return lab;
    }

    public boolean[][] gernererLaby(double PourcentageMur, int length, int width){
        boolean[][] lab = new boolean[length][width];
        lab[0][0]=true;
        lab[length][width]=true;
        
        

        return lab;
    }





       public boolean[][] getLaby() {
        return laby;
    }

    public void setLaby(boolean[][] laby) {
        this.laby = laby;
    }

    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public boolean isCanSeeAll() {
        return canSeeAll;
    }

    public void setCanSeeAll(boolean canSeeAll) {
        this.canSeeAll = canSeeAll;
    }

}