package fr.univlille.iut.SAE.labyrinthe.vue;

import fr.univlille.iut.SAE.labyrinthe.controleur.Controleur;
import fr.univlille.iut.SAE.labyrinthe.modele.Coordonnee;
import fr.univlille.iut.SAE.labyrinthe.modele.LabyrintheModele;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.scene.control.Button;

/**
 * Vue du labyrinthe.
 *
 * Cette classe représente l'affichage graphique du labyrinthe.
 * Elle observe le modèle LabyrintheModele et met à jour la grille
 * en fonction de la position du joueur et de l'état des cases.
 *
 * Elle fournit également des boutons pour déplacer le joueur
 * (haut, bas, gauche, droite).
 */
public class VueLab extends Stage implements fr.univlille.iut.SAE.labyrinthe.modele.JeuObservateur {
    /** Grille de rectangles représentant le labyrinthe */
    private Rectangle[][] grille;

    /** Modèle du labyrinthe observé */
    private LabyrintheModele labyrinthe;

    /** Conteneur JavaFX pour la grille */
    private GridPane grid;

    /** Taille des cases du labyrinthe */
    private int taille_case = 20;

    /** Controleur gérant les déplacements du joueur */
    private Controleur controleur;

    /**
     * Constructeur de la vue du labyrinthe.
     * Initialise l'affichage de la grille et les boutons de déplacement.
     *
     * @param labyrinthe le modèle du labyrinthe à afficher
     */
    public VueLab(LabyrintheModele labyrinthe) {
        this.labyrinthe = labyrinthe;
        this.grille = new Rectangle[labyrinthe.getLargeur()][labyrinthe.getHauteur()];
        this.grid = new GridPane();
        this.controleur = new Controleur(labyrinthe);

        HBox content = new HBox();
        VBox laby = new VBox();
        laby.setSpacing(10);

        labyrinthe.genererLaby();
        initialiserGrille();

        // création des boutons de déplacement
        Button haut = new Button("↑");
        Button bas = new Button("↓");
        Button gauche = new Button("←");
        Button droite = new Button("→");

        // actions des boutons
        haut.setOnAction(e -> controleur.seDeplacer("haut"));
        bas.setOnAction(e -> controleur.seDeplacer("bas"));
        gauche.setOnAction(e -> controleur.seDeplacer("gauche"));
        droite.setOnAction(e -> controleur.seDeplacer("droite"));

        // organisation des boutons
        HBox controles = new HBox();
        controles.setSpacing(5);
        controles.setAlignment(Pos.CENTER);
        controles.getChildren().addAll(haut, gauche, droite, bas);

        laby.getChildren().addAll(grid, controles);
        content.getChildren().addAll(laby);
        content.setAlignment(Pos.CENTER);

        labyrinthe.add(this);

        Scene scene = new Scene(content);
        this.setScene(scene);
        this.getScene().getWindow().setWidth(800);
        this.getScene().getWindow().setHeight(600);
        this.setTitle("Vue Labyrinthe");
        this.show();
    }

    /**
     * Ajuste dynamiquement la taille des cases pour que le labyrinthe
     * rentre correctement dans la fenêtre.
     */
    private void ajusterTailleCases() {
        double maxLargeurScene = 800;
        double maxHauteurScene = 600;
        double margeLargeur = 200;
        double margeHauteur = 100;

        double largeurDispo = maxLargeurScene - margeLargeur;
        double hauteurDispo = maxHauteurScene - margeHauteur;

        double tailleFixe = 30;
        double largeurTotale = labyrinthe.getLargeur() * tailleFixe;
        double hauteurTotale = labyrinthe.getHauteur() * tailleFixe;

        if (largeurTotale > largeurDispo || hauteurTotale > hauteurDispo) {
            double tailleX = largeurDispo / labyrinthe.getLargeur();
            double tailleY = hauteurDispo / labyrinthe.getHauteur();
            taille_case = (int) Math.floor(Math.min(tailleX, tailleY));
        } else {
            taille_case = (int) tailleFixe;
        }

        this.setWidth(Math.max(largeurDispo, largeurTotale) + margeLargeur);
        this.setHeight(Math.max(hauteurDispo, hauteurTotale) + margeHauteur);
    }

    /**
     * Met à jour l'affichage de la grille selon la position du joueur
     * et l'état du labyrinthe.
     *
     * @param modele le modèle du labyrinthe observé
     */
    @Override
    public void update(LabyrintheModele modele) {
        boolean[][] lab = modele.getGrille();
        Coordonnee pos = modele.getPositionJoueur();

        if (labyrinthe.estReussi()) {
            labyrinthe.setReussi(true);
            System.out.println("Réussi !");
            this.close();
        }

        for (int i = 0; i < modele.getLargeur(); i++) {
            for (int j = 0; j < modele.getHauteur(); j++) {
                Coordonnee coordonnee = new Coordonnee(i, j);
                if (i == pos.getX() && j == pos.getY()) {
                    grille[i][j].setFill(Color.RED);
                } else if (labyrinthe.getSortie().equals(coordonnee)) {
                    grille[i][j].setFill(Color.BLUE);
                } else {
                    grille[i][j].setFill(lab[i][j] ? Color.BLACK : Color.WHITE);
                }
            }
        }
    }

    /**
     * Initialise et affiche la grille du labyrinthe.
     * Crée les rectangles pour chaque case et les colore selon leur état.
     */
    public void initialiserGrille() {
        ajusterTailleCases();
        grid.getChildren().clear();
        boolean[][] lab = labyrinthe.getGrille();
        Coordonnee pos = labyrinthe.getPositionJoueur();
        int largeur = labyrinthe.getLargeur();
        int hauteur = labyrinthe.getHauteur();

        grille = new Rectangle[largeur][hauteur];

        for (int i = 0; i < largeur; i++) {
            for (int j = 0; j < hauteur; j++) {
                Rectangle rect = new Rectangle(taille_case, taille_case);
                rect.setStroke(null);

                if (i == pos.getX() && j == pos.getY()) {
                    rect.setFill(Color.RED);
                } else if (i == largeur - 1 && j == hauteur - 1) {
                    rect.setFill(Color.BLUE);
                } else {
                    rect.setFill(lab[i][j] ? Color.BLACK : Color.WHITE);
                }

                grille[i][j] = rect;
                grid.add(rect, i, j);
            }
        }
    }

    /**
     * Retourne la grille de rectangles représentant le labyrinthe.
     *
     * @return la grille
     */
    public Rectangle[][] getGrille() {
        return grille;
    }

    /**
     * Retourne le modèle du labyrinthe observé.
     *
     * @return le modèle du labyrinthe
     */
    public LabyrintheModele getLabyrinthe() {
        return labyrinthe;
    }
}
