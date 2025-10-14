package fr.univlille.iut.SAE.labyrinthe.vue;

import fr.univlille.iut.SAE.labyrinthe.controleur.Controleur;
import fr.univlille.iut.SAE.labyrinthe.modele.Coordonnee;
import fr.univlille.iut.SAE.labyrinthe.modele.Joueur;
import fr.univlille.iut.SAE.labyrinthe.modele.Labyrinthe;
import fr.univlille.iut.SAE.labyrinthe.modele.LabyrintheModele;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import javafx.scene.control.Button;



public class VueLab extends Stage implements JeuObservateur {
    private Joueur joueur;
    private Rectangle[][] grille;
    private LabyrintheModele labyrinthe;
    private GridPane grid;
    private final int TAILLE_CASE = 40;
    private Controleur controleur;

    public VueLab(LabyrintheModele labyrinthe) {
        this.labyrinthe = labyrinthe;
        this.grille = new Rectangle[labyrinthe.getLargeur()][labyrinthe.getHauteur()];
        this.grid = new GridPane();
        this.joueur = new Joueur("Alex");
        this.controleur = new Controleur(labyrinthe);

//        this.grid.setHgap(0);
//        this.grid.setVgap(0);
//        this.grid.setGridLinesVisible(false);

        HBox content = new HBox();

        VBox laby = new VBox();
        laby.setSpacing(10);

        labyrinthe.genererLaby(labyrinthe.getPourcentageMur(), labyrinthe.getLargeur(), labyrinthe.getHauteur());
        initialiserGrille();


        VBox InfoJoueur = new VBox();
        InfoJoueur.setSpacing(10);
        Label nomJoueur = new Label("Joueur : " + joueur.getNom());
        Label scoreJoueur = new Label("Score :" + joueur.getScore());

        InfoJoueur.getChildren().addAll(nomJoueur, scoreJoueur);

        // Création des boutons de déplacement
        Button haut = new Button("↑");
        Button bas = new Button("↓");
        Button gauche = new Button("←");
        Button droite = new Button("→");

        //Action des boutons
        haut.setOnAction(e -> {controleur.seDeplacer("haut");});
        bas.setOnAction(e -> {controleur.seDeplacer("bas");});
        gauche.setOnAction(e -> {controleur.seDeplacer("gauche");});
        droite.setOnAction(e -> {controleur.seDeplacer("droite");});



        // Organisation des boutons
        HBox controles = new HBox();
        controles.setSpacing(5);
        controles.setAlignment(Pos.CENTER);
        controles.getChildren().addAll(haut, gauche, droite, bas); // disposition verticale

        laby.getChildren().addAll(grid, controles);


        content.getChildren().addAll(laby, InfoJoueur);

        labyrinthe.add(this);

        Scene scene = new Scene(content);
        this.setScene(scene);
        this.getScene().getWindow().setWidth(800);
        this.getScene().getWindow().setHeight(600);
        this.setTitle("Vue Labyrinthe");
        this.show();
    }

    @Override
    public void update(LabyrintheModele modele) {
        boolean[][] lab = modele.getGrille();
        Coordonnee pos = modele.getPositionJoueur();

        for (int i = 0; i < modele.getLargeur(); i++) {
            for (int j = 0; j < modele.getHauteur(); j++) {
                if (i == pos.getX() && j == pos.getY()) {
                    grille[i][j].setFill(Color.RED);
                } else {
                    grille[i][j].setFill(lab[i][j] ? Color.BLACK : Color.WHITE);
                }
            }
        }
    }


    public Rectangle[][] getGrille() {
        return grille;
    }

    public LabyrintheModele getLabyrinthe() {
        return labyrinthe;
    }

    public void initialiserGrille() {
        grid.getChildren().clear();
        boolean[][] lab = labyrinthe.getGrille();
        Coordonnee pos = labyrinthe.getPositionJoueur();

        for (int i = 0; i < labyrinthe.getLargeur(); i++) {
            for (int j = 0; j < labyrinthe.getHauteur(); j++) {
                Rectangle rect = new Rectangle(TAILLE_CASE, TAILLE_CASE);
                rect.setStroke(null);
                if (i == pos.getX() && j == pos.getY()) {
                    rect.setFill(Color.RED);
                }else if( i== labyrinthe.getLargeur() - 1 & j == labyrinthe.getHauteur() - 1 ) {
                    rect.setFill(Color.BLUE);
                }else {
                    rect.setFill(lab[i][j] ? Color.BLACK : Color.WHITE);
                }

                grille[i][j] = rect;
                grid.add(rect, i, j);
            }
        }
    }

}
