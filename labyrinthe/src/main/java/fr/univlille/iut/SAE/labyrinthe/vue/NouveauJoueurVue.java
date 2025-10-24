package fr.univlille.iut.SAE.labyrinthe.vue;

import fr.univlille.iut.SAE.labyrinthe.modele.Joueur;
import fr.univlille.iut.SAE.labyrinthe.modele.Partie;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * fenetre permettant de creer un nouveau joueur
 * l'utilisateur peut saisir son nom et valider pour commencer une partie
 */
public class NouveauJoueurVue extends Stage {

    private TextField nomJoueur;
    private VBox root;
    private Label erreur;

    /**
     * constructeur qui initialise et affiche la fenetre de creation du joueur
     */
    public NouveauJoueurVue() {
        root = new VBox();
        root.setAlignment(Pos.CENTER);
        root.setSpacing(10);

        HBox champ = new HBox();
        champ.setAlignment(Pos.CENTER);
        champ.setSpacing(10);

        this.erreur = new Label();

        Label label = new Label("Nom :");
        nomJoueur = new TextField("Entrez le nom");
        Button valider = new Button("Valider");
        valider.setOnAction(e -> valider());

        champ.getChildren().addAll(label, nomJoueur, valider);
        root.getChildren().addAll(champ, erreur);
        Scene scene = new Scene(root, 400, 400);
        this.setScene(scene);
        this.show();
    }

    /**
     * verifie le nom saisi par l'utilisateur
     * si valide, cree une partie avec le nouveau joueur et ferme cette fenetre
     * sinon, affiche un message d'erreur
     */
    public void valider() {
        if (nomJoueur.getText().equals("Entrez le nom") || nomJoueur.getText().equals("")) {
            erreur.setText("Veuillez saisir le nom");
        } else {
            ChoixModeVue c = new ChoixModeVue(new Partie(new Joueur(nomJoueur.getText())));
            this.close();
        }
    }
}
