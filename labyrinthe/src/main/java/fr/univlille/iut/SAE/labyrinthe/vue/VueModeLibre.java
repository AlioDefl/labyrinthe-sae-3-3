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
 * Vue permettant de configurer et lancer un labyrinthe en mode libre.
 *
 * L'utilisateur peut choisir la largeur, la hauteur et le pourcentage de murs
 * du labyrinthe. Cette fenêtre s'affiche comme une boîte de dialogue et
 * ferme la fenêtre après validation pour lancer le labyrinthe.
 */
public class VueModeLibre extends Stage {

    /** Largeur du labyrinthe */
    private int largeur;

    /** Hauteur du labyrinthe */
    private int hauteur;

    /** Pourcentage de murs dans le labyrinthe */
    private int pourcentageMur;

    /**
     * Constructeur de la vue.
     * Affiche un formulaire permettant de saisir les paramètres du labyrinthe.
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

    /**
     * Retourne la largeur du labyrinthe choisie par l'utilisateur.
     *
     * @return largeur du labyrinthe
     */
    public int getLargeur() {
        return largeur;
    }

    /**
     * Retourne la hauteur du labyrinthe choisie par l'utilisateur.
     *
     * @return hauteur du labyrinthe
     */
    public int getHauteur() {
        return hauteur;
    }

    /**
     * Retourne le pourcentage de murs choisi par l'utilisateur.
     *
     * @return pourcentage de murs
     */
    public int getPourcentageMur() {
        return pourcentageMur;
    }

    /**
     * Lance le labyrinthe en mode libre avec les paramètres choisis.
     * Ferme cette fenêtre et ouvre la vue du labyrinthe.
     *
     * @param largeur largeur du labyrinthe
     * @param hauteur hauteur du labyrinthe
     * @param pourcentage pourcentage de murs
     */
    public void lancerModeLibre(int largeur, int hauteur, int pourcentage) {
        ModeLibre modelibre = new ModeLibre(largeur, hauteur, pourcentage,"aleatoire",0);
        modelibre.Lancer();
        this.close();
        VueLab vue = new VueLab(modelibre.getLabyrinthe());
    }
}
