package fr.univlille.iut.SAE.labyrinthe.vue;

import fr.univlille.iut.SAE.labyrinthe.modele.Jeu;
import fr.univlille.iut.SAE.labyrinthe.modele.Joueur;
import fr.univlille.iut.SAE.labyrinthe.modele.Labyrinthe;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.scene.control.Button;



public class VueJeu extends Stage {
    private Joueur joueur;
    private Rectangle[][] grille;
    private Labyrinthe labyrinthe;
    private GridPane grid;
    private final int TAILLE_CASE = 20;

    public VueJeu() {
        this.labyrinthe = new Labyrinthe(50, 10, 10);
        this.grille = new Rectangle[labyrinthe.getLargeur()][labyrinthe.getHauteur()];
        this.grid = new GridPane();
        this.joueur = new Joueur("Alex");

        HBox content = new HBox();

        VBox laby = new VBox();
        laby.setSpacing(10);

        labyrinthe.genererLaby(50, 10, 10);
        initialiserGrille();
        laby.getChildren().add(grid);

        VBox InfoJoueur = new VBox();
        InfoJoueur.setSpacing(10);
        Label nomJoueur = new Label("Joueur :");
        Label nomJoueurText = new Label(joueur.getNom());
        Label scoreJoueur = new Label("Score :");
        Label scoreJoueurText = new Label(String.valueOf(joueur.getScore()));

        InfoJoueur.getChildren().addAll(nomJoueur, nomJoueurText, scoreJoueur, scoreJoueurText);

        // Création des boutons de déplacement
        Button haut = new Button("↑");
        Button bas = new Button("↓");
        Button gauche = new Button("←");
        Button droite = new Button("→");

        // Organisation des boutons
        VBox controles = new VBox();
        controles.setSpacing(5);
        controles.getChildren().addAll(haut, gauche, droite, bas); // disposition verticale


        content.getChildren().addAll(laby, InfoJoueur, controles);

        Scene scene = new Scene(content);
        this.setScene(scene);
        this.getScene().getWindow().setWidth(800);
        this.getScene().getWindow().setHeight(600);
        this.setTitle("Vue Labyrinthe");
        this.show();
    }

    public Rectangle[][] getGrille() {
        return grille;
    }

    public Labyrinthe getLabyrinthe() {
        return labyrinthe;
    }

    public void initialiserGrille() {
        grid.getChildren().clear();
        boolean[][] lab = labyrinthe.getGrille();

        for (int i = 0; i < labyrinthe.getLargeur(); i++) {
            for (int j = 0; j < labyrinthe.getHauteur(); j++) {
                System.out.println(labyrinthe.getGrille()[i][j] + " ");
                Rectangle rect = new Rectangle(TAILLE_CASE, TAILLE_CASE);
                rect.setFill(lab[i][j] ? Color.BLACK : Color.WHITE);
                rect.setStroke(Color.GRAY);
                grille[i][j] = rect;
                grid.add(rect, i, j);
            }
        }
    }
}
