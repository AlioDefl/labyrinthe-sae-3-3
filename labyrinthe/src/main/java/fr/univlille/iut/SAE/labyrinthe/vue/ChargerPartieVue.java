package fr.univlille.iut.SAE.labyrinthe.vue;

import fr.univlille.iut.SAE.labyrinthe.modele.LabyrintheModele;
import fr.univlille.iut.SAE.labyrinthe.modele.Difficulte;
import fr.univlille.iut.SAE.labyrinthe.modele.SauvegardePartie;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.util.List;

/**
 * vue de chargement d'une partie
 */
public class ChargerPartieVue {
    private Scene scene;
    private AppManager appManager;
    
    public ChargerPartieVue(AppManager appManager) {
        this.appManager = appManager;
        creerInterface();
    }
    
    private void creerInterface(){
        //A implementer : liste des sauvegardes
        //Faire une vue simple avec label "a implémenter"
        VBox root = new VBox();
        root.setSpacing(20);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f0f0f0;");
        Label titre = new Label("Charger une partie - A implémenter");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        titre.setTextFill(Color.DARKGRAY);
        root.getChildren().add(titre);

        List<SauvegardePartie> sauvegardes = SauvegardePartie.listerSauvegardes(appManager.getJoueurActuel().getNom());
        if(sauvegardes.isEmpty()) {
            Label aucuneSauvegardeLabel = new Label("Aucune sauvegarde disponible.");
            aucuneSauvegardeLabel.setFont(Font.font("Arial", 16));
            aucuneSauvegardeLabel.setTextFill(Color.DARKGRAY);
            root.getChildren().add(aucuneSauvegardeLabel);
        }else{
            Label selectionLabel = new Label("Sélectionnez une sauvegarde :");
            selectionLabel.setFont(Font.font("Arial", 16));
            selectionLabel.setTextFill(Color.DARKGRAY);
            root.getChildren().add(selectionLabel);
        }
        for (SauvegardePartie sauvegarde : sauvegardes) {
            Button btn = new Button("Sauvegarde: " + sauvegarde.getNomSauvegarde());
            root.getChildren().add(btn);
        }

        Button retourButton = new Button("Retour");
        retourButton.setOnAction(e -> appManager.afficherModeProgression());
        root.getChildren().add(retourButton);

        scene = new Scene(root, 600, 400);
    }
    public Scene getScene() {
        return scene;
    }
}
