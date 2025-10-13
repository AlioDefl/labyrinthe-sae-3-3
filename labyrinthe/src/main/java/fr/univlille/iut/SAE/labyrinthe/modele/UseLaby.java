package fr.univlille.iut.SAE.labyrinthe.modele;

public class UseLaby {

    public static void main(String[] args) {
        
        boolean[][] labT = new boolean[5][5];
        boolean[][] labF = new boolean[5][5];

            for (int i = 0;i<5;i++){
            for (int j = 0; j<5;j++){
                labT[i][j]=true;
                labF[i][j]=false;
            }
            }
        Labyrinthe labFalse = new Labyrinthe(labF, 5, 5);
        Labyrinthe labTrue = new Labyrinthe(labT, 5, 5);

        System.out.println(labFalse.afficheLaby(5,5));
        System.out.println(labTrue.afficheLaby(5,5));
    }
}