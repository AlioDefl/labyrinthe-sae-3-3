package fr.univlille.iut.SAE.labyrinthe.modele;
import java.util.Random;
import java.util.Scanner;

public class Labyrinthe{
    private boolean[][] laby;
    private int length;
    private int width;
    private boolean canSeeAll;
    Random rand = new Random();


    public Labyrinthe(double PourcentageMur, int length, int width){
        this.laby = genererLaby(PourcentageMur, length, width);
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

    public String afficheLaby(int playerX, int playerY){
        String lab="";
        for (int i = 0;i<this.length;i++){
            for (int j = 0; j<this.width;j++){
                if (i == playerX && j == playerY){
                    lab=lab+("P");
                }
                else if(this.laby[i][j]==true){
                    lab=lab+"□";
                }else{
                    lab=lab+"■";

                }
            }
            lab=lab+"\n";
        }
        return lab;
    }

    public boolean[][] genererLaby(double pourcentageMur, int length, int width) {
        boolean[][] lab = new boolean[length][width];
        Random rand = new Random();

        int l = 0;
        int w = 0;
        lab[l][w] = true;

        while (l != length - 1 || w != width - 1) {
            int direction = rand.nextInt(2);
            if (direction == 0 && l < length - 1) {
                l++;
            } else if (direction == 1 && w < width - 1) {
                w++;
            }
            lab[l][w] = true;
        }
        for (int i = 0; i < length; i++) {
            for (int j = 0; j < width; j++) {
                if (!lab[i][j]) {
                    double randomValue = rand.nextDouble();
                    lab[i][j] = randomValue > pourcentageMur;
                }
            }
        }

        return lab;
    }

    public void jouerLaby() {
        Scanner sc = new Scanner(System.in);
        int playerX = 0;
        int playerY = 0;

        while (true) {

            // Afficher le labyrinthe avec le joueur
            System.out.println(afficheLaby(playerX, playerY));

            // Vérifier si le joueur est arrivé
            if (playerX == length - 1 && playerY == width - 1) {
                System.out.println("🎉 Bravo ! Tu as terminé le labyrinthe !");
                break;
            }

            // Lecture de la commande
            System.out.print("Déplace-toi (ZQSD, X pour quitter) : ");
            char input = sc.next().toUpperCase().charAt(0);

            if (input == 'X') {
                System.out.println("Fin du jeu !");
                break;
            }

            // Calcul du prochain mouvement
            int newX = playerX;
            int newY = playerY;
            switch (input) {
                case 'Z': newX--; break;
                case 'S': newX++; break;
                case 'Q': newY--; break;
                case 'D': newY++; break;
                default:
                    System.out.println("❌ Touche invalide !");
                    continue;
            }

            // Vérifie si le mouvement est valide
            if (newX >= 0 && newX < length && newY >= 0 && newY < width && laby[newX][newY]) {
                playerX = newX;
                playerY = newY;
            } else {
                System.out.println("⛔ Mur ou sortie du labyrinthe !");
            }
        }
        sc.close();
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