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
 * Fenêtre pour créer un nouveau joueur.
 * L'utilisateur peut saisir son nom et commencer une partie.
 */
public class NouveauJoueurVue extends Stage {

    private TextField nomJoueur;
    private VBox root;
    private Label erreur;

    /**
     * Constructeur.
     * Initialise et affiche la fenêtre de création du joueur.
     */
    public NouveauJoueurVue() {
        root = new VBox();
        root.setAlignment(Pos.CENTER);
        root.setSpacing(15);

        // Champ de saisie du nom
        HBox champ = new HBox();
        champ.setAlignment(Pos.CENTER);
        champ.setSpacing(10);

        Label label = new Label("Nom :");
        nomJoueur = new TextField();
        nomJoueur.setPromptText("Entrez le nom");

        // Bouton de validation
        Button valider = new Button("Valider");
        valider.setOnAction(e -> valider());

        champ.getChildren().addAll(label, nomJoueur, valider);

        // Label d'erreur
        erreur = new Label();
        erreur.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");

        root.getChildren().addAll(champ, erreur);

        Scene scene = new Scene(root, 400, 200);
        this.setTitle("Nouveau Joueur");
        this.setScene(scene);
        this.show();
    }

    /**
     * Vérifie le nom saisi par l'utilisateur.
     * Si valide, crée une partie avec le nouveau joueur et ferme cette fenêtre.
     * Sinon, affiche un message d'erreur.
     */
    private void valider() {
        String nom = nomJoueur.getText().trim();

        if (nom.isEmpty()) {
            erreur.setText("Veuillez saisir un nom valide");
        } else {
            Partie partie = new Partie(new Joueur(nom));
            new ChoixModeVue(partie);
            this.close();
        }
    }
}
