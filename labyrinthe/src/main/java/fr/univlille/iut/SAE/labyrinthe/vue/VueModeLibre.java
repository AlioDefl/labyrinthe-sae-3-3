package fr.univlille.iut.SAE.labyrinthe.vue;

import fr.univlille.iut.SAE.labyrinthe.App;
import fr.univlille.iut.SAE.labyrinthe.modele.ModeLibre;
import fr.univlille.iut.SAE.labyrinthe.modele.Partie;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

/**
 * vue permettant de configurer et lancer un labyrinthe en mode libre
 * l'utilisateur peut choisir la largeur, la hauteur et le pourcentage de murs
 */
public class VueModeLibre extends Stage {

    private int largeur;
    private int hauteur;
    private int pourcentageMur;

    /**
     * constructeur de la vue
     * affiche un formulaire pour saisir les parametres du labyrinthe
     *
     * @param partie la partie en cours
     */
    public VueModeLibre(Partie partie) {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        grid.setAlignment(Pos.CENTER);

        Label largeurLabel = new Label("Largeur :");
        TextField largeurField = new TextField();

        Label hauteurLabel = new Label("Hauteur :");
        TextField hauteurField = new TextField();

        Label pourcentageLabel = new Label("Pourcentage de murs :");
        TextField pourcentageField = new TextField();

        Button valider = new Button("Valider");

        grid.add(largeurLabel, 0, 0);
        grid.add(largeurField, 1, 0);
        grid.add(hauteurLabel, 0, 1);
        grid.add(hauteurField, 1, 1);
        grid.add(pourcentageLabel, 0, 2);
        grid.add(pourcentageField, 1, 2);
        grid.add(valider, 1, 3);

        // Action du bouton valider : récupère les valeurs et lance le mode libre
        valider.setOnAction(e -> {
            try {
                largeur = Integer.parseInt(largeurField.getText());
                hauteur = Integer.parseInt(hauteurField.getText());
                pourcentageMur = Integer.parseInt(pourcentageField.getText());
                lancerModeLibre(largeur, hauteur, pourcentageMur);
            } catch (NumberFormatException ex) {
                System.out.println("Veuillez entrer des nombres valides.");
            }
        });

        Scene scene = new Scene(grid);
        this.setScene(scene);
        this.setTitle("Paramètres du labyrinthe");
        this.showAndWait(); // attend que l'utilisateur valide
    }

    // getters et setters
    public int getLargeur() {
        return largeur;
    }

    public int getHauteur() {
        return hauteur;
    }

    public int getPourcentageMur() {
        return pourcentageMur;
    }

    /**
     * lance le labyrinthe en mode libre avec les parametres choisis
     * ferme cette fenetre et ouvre la vue du labyrinthe
     *
     * @param largeur la largeur du labyrinthe
     * @param hauteur la hauteur du labyrinthe
     * @param pourcentage pourcentage de murs
     */
    public void lancerModeLibre(int largeur, int hauteur, int pourcentage) {
        ModeLibre modelibre = new ModeLibre(largeur, hauteur, pourcentage);

        modelibre.Lancer();
        this.close();
        VueLab vue = new VueLab(modelibre.getLabyrinthe());
    }
}
