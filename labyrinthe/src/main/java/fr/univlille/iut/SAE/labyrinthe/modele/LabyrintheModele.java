package fr.univlille.iut.SAE.labyrinthe.modele;
import fr.univlille.iut.SAE.labyrinthe.modele.JeuObservateur;

import java.util.*;

public class LabyrintheModele implements Labyrinthe, java.io.Serializable {
    private boolean[][] grille;
    private int largeur;
    private int hauteur;
    private int pourcentageMur;
    private Coordonnee entree;
    private Coordonnee sortie;
    private Coordonnee positionJoueur;
    transient Random rand = new Random();
    private transient List<JeuObservateur> observables;
    private boolean reussi;

    public LabyrintheModele(int largeur, int hauteur, int pourcentageMur){
        this.largeur = largeur;
        this.hauteur = hauteur;
        this.pourcentageMur = pourcentageMur;
        this.entree = new Coordonnee(0,0);
        this.sortie = new Coordonnee(largeur-1,hauteur-1);
        this.positionJoueur = new Coordonnee(0,0);
        this.grille = new boolean[largeur][hauteur];
        this.observables = new ArrayList<>();
        this.reussi = false;

    }

    public LabyrintheModele(boolean[][]laby, int largeur, int hauteur){
        this.grille = laby;
        this.largeur=largeur;
        this.hauteur=hauteur;
        this.observables = new ArrayList<>();
        this.rand = new Random();
    }


    @Override
    public void add(JeuObservateur observateur) {
        this.observables.add(observateur);
    }

    @Override
    public void remove(JeuObservateur observateur) {
        this.observables.remove(observateur);
    }

    public void genererLaby() {
        // Initialisation complète en murs
        for (int i = 0; i < largeur; i++)
            Arrays.fill(grille[i], true);

        // Création du labyrinthe parfait via DFS
        boolean[][] visite = new boolean[largeur][hauteur];
        for (int i = 0; i < largeur; i++)
            Arrays.fill(visite[i], false);

        genererCheminsDFS(0, 0, visite);

        ajouterMurs(pourcentageMur);

        // 4️⃣ Assurer l’entrée et la sortie accessibles
        grille[0][0] = false;
        grille[largeur-1][hauteur-1] = false;

        positionJoueur = new Coordonnee(0,0);
        notifyObservers();
    }

    private void genererCheminsDFS(int x, int y, boolean[][] visite) {
        visite[x][y] = true;
        grille[x][y] = false; // cellule vide

        List<int[]> voisins = Arrays.asList(
                new int[]{x-1, y}, new int[]{x+1, y},
                new int[]{x, y-1}, new int[]{x, y+1}
        );
        Collections.shuffle(voisins, rand);

        for (int[] v : voisins) {
            int nx = v[0], ny = v[1];
            if (nx >= 0 && ny >= 0 && nx < largeur && ny < hauteur && !visite[nx][ny]) {
                grille[nx][ny] = false; // creuser le mur
                genererCheminsDFS(nx, ny, visite);
            }
        }
    }

    private void ajouterMurs(int pourcentage) {
        int nbMurs = largeur * hauteur * pourcentage / 100;
        int mursAjoutes = 0;

        while (mursAjoutes < nbMurs) {
            int x = rand.nextInt(largeur);
            int y = rand.nextInt(hauteur);
            if ((x == 0 && y == 0) || (x == largeur-1 && y == hauteur-1)) continue;
            if (grille[x][y]) continue;

            grille[x][y] = true;
            if (!cheminExiste(entree.getX(), entree.getY(), sortie.getX(), sortie.getY())) {
                grille[x][y] = false; // annuler si bloque le chemin
            } else {
                mursAjoutes++;
            }
        }
    }

    private boolean cheminExiste(int startX, int startY, int endX, int endY) {
        boolean[][] visite = new boolean[largeur][hauteur];
        Queue<int[]> file = new LinkedList<>();
        file.add(new int[]{startX, startY});

        while (!file.isEmpty()) {
            int[] current = file.poll();
            int x = current[0], y = current[1];
            if (x == endX && y == endY) return true;
            if (visite[x][y]) continue;
            visite[x][y] = true;

            int[][] directions = {{1,0},{-1,0},{0,1},{0,-1}};
            for (int[] d : directions) {
                int nx = x + d[0], ny = y + d[1];
                if (nx >=0 && ny >=0 && nx < largeur && ny < hauteur && !grille[nx][ny] && !visite[nx][ny]) {
                    file.add(new int[]{nx, ny});
                }
            }
        }
        return false;
    }






    public void seDeplacer(String direction) {
        int x = positionJoueur.getX();
        int y = positionJoueur.getY();
        int newX = x;
        int newY = y;

        switch (direction.toLowerCase()) {
            case "haut":
                newY -= 1;
                System.out.println("haut");
                break;
            case "bas":
                newY += 1;
                System.out.println("bas");
                break;
            case "gauche":
                newX -= 1;
                System.out.println("gauche");
                break;
            case "droite":
                newX += 1;
                System.out.println("droite");
                break;
            default:
                return;
        }

        // Vérifie que les nouvelles coordonnées sont dans la grille
        if (newX < 0 || newY < 0 || newX >= largeur || newY >= hauteur) {
            return;
        }

        // Vérifie que ce n’est pas un mur
        if (grille[newX][newY]) {
            return;
        }

        // Mise à jour de la position
        positionJoueur.setX(newX);
        positionJoueur.setY(newY);
        notifyObservers();
    }

    public boolean estReussi() {
        return getPositionJoueur().equals(getSortie());
    }

    @Override
    public String toString() {
        return ", largeur=" + largeur +
                ", hauteur=" + hauteur +
                ", pourcentageMur=" + pourcentageMur +
                '}';
    }

    //Getter et Setter


    public boolean[][] getGrille() {
        return grille;
    }

    public void setGrille(boolean[][] grille) {
        this.grille = grille;
    }

    public int getLargeur() {
        return largeur;
    }

    public void setLargeur(int largeur) {
        this.largeur = largeur;
    }

    public int getHauteur() {
        return hauteur;
    }

    public void setHauteur(int hauteur) {
        this.hauteur = hauteur;
    }

    public int getPourcentageMur() {
        return pourcentageMur;
    }

    public Random getRand() {
        return rand;
    }

    public boolean isReussi() {
        return reussi;
    }

    public void setRand(Random rand) {
        this.rand = rand;
    }

    public void setObservables(List<JeuObservateur> observables) {
        this.observables = observables;
    }

    public void setReussi(boolean reussi) {
        this.reussi = reussi;
    }

    public void setPourcentageMur(int pourcentageMur) {
        this.pourcentageMur = pourcentageMur;
    }

    public Coordonnee getEntree() {
        return entree;
    }

    public void setEntree(Coordonnee entree) {
        this.entree = entree;
    }

    public Coordonnee getSortie() {
        return sortie;
    }

    public void setSortie(Coordonnee sortie) {
        this.sortie = sortie;
    }

    public Coordonnee getPositionJoueur() {
        return positionJoueur;
    }

    public void setPositionJoueur(Coordonnee positionJoueur) {
        this.positionJoueur = positionJoueur;
    }

    public List<JeuObservateur> getObservables() {
        return observables;
    }

    public void notifyObservers() {
        // Créer une copie de la liste pour éviter la modification concurrente
        List<JeuObservateur> observateurs = new ArrayList<>(observables);
        for (JeuObservateur observateur : observateurs) {
            observateur.update(this);
        }
    }
    
    /**
     * Réinitialise les observateurs après le chargement
     */
    public void reinitialiserObservateurs() {
        if (observables == null) {
            observables = new ArrayList<>();
        }
        if (rand == null) {
            rand = new Random();
        }
    }
}