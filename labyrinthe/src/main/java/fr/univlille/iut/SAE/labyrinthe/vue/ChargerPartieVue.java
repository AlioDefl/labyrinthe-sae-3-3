package fr.univlille.iut.SAE.labyrinthe.vue;

import fr.univlille.iut.SAE.labyrinthe.modele.SauvegardeManager;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.io.File;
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
        
        // Charger l'image d'arrière-plan
        try {
            Image bgImage = new Image(getClass().getResourceAsStream("/images/arriere-plan1.jpg"));
            BackgroundSize bgSize = new BackgroundSize(BackgroundSize.AUTO, BackgroundSize.AUTO, false, false, false, true);
            BackgroundImage backgroundImage = new BackgroundImage(bgImage, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER, bgSize);
            root.setBackground(new Background(backgroundImage));
        } catch (Exception e) {
            root.setStyle("-fx-background-color: #87CEEB;");
            e.printStackTrace();
        }
        
        Label titre = new Label("Charger une partie");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        titre.setTextFill(Color.web("#FF1493")); // Rose Patrick
        root.getChildren().add(titre);

        List<File> sauvegardes = SauvegardeManager.getSauvegardesJoueur(appManager.getJoueurActuel().getNom());
        if(sauvegardes.isEmpty()) {
            Label aucuneSauvegardeLabel = new Label("Aucune sauvegarde disponible.");
            aucuneSauvegardeLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
            aucuneSauvegardeLabel.setTextFill(Color.web("#8B4513")); // Marron
            root.getChildren().add(aucuneSauvegardeLabel);
        }else{
            Label selectionLabel = new Label("Sélectionnez une sauvegarde :");
            selectionLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
            selectionLabel.setTextFill(Color.web("#8B4513")); // Marron
            root.getChildren().add(selectionLabel);
        }
        for (File sauvegarde : sauvegardes) {
            Button btn = creerBouton("Sauvegarde: " + sauvegarde.getName(), 300, 50);
            btn.setOnAction(e -> {
                appManager.chargerPartie(sauvegarde.getName());
            });
            root.getChildren().add(btn);
        }

        Button retourButton = creerBouton("Retour", 200, 50);
        retourButton.setOnAction(e -> appManager.afficherModeProgression());
        root.getChildren().add(retourButton);

        scene = new Scene(root, 600, 400);
    }

    private Button creerBouton(String texte, double largeur, double hauteur) {
        Button bouton = new Button(texte);
        bouton.setPrefSize(largeur, hauteur);
        bouton.setStyle(
                "-fx-background-color: #FFD700; " +
                        "-fx-text-fill: #8B4513; " +
                        "-fx-font-size: 16px; " +
                        "-fx-font-weight: bold; " +
                        "-fx-border-radius: 10px; " +
                        "-fx-background-radius: 10px; " +
                        "-fx-border-color: #FFA500; " +
                        "-fx-border-width: 2px;"
        );

        bouton.setOnMouseEntered(e -> bouton.setStyle(
                "-fx-background-color: #FFA500; " +
                        "-fx-text-fill: #8B4513; " +
                        "-fx-font-size: 16px; " +
                        "-fx-font-weight: bold; " +
                        "-fx-border-radius: 10px; " +
                        "-fx-background-radius: 10px; " +
                        "-fx-border-color: #FF8C00; " +
                        "-fx-border-width: 2px;"
        ));

        bouton.setOnMouseExited(e -> bouton.setStyle(
                "-fx-background-color: #FFD700; " +
                        "-fx-text-fill: #8B4513; " +
                        "-fx-font-size: 16px; " +
                        "-fx-font-weight: bold; " +
                        "-fx-border-radius: 10px; " +
                        "-fx-background-radius: 10px; " +
                        "-fx-border-color: #FFA500; " +
                        "-fx-border-width: 2px;"
        ));

        return bouton;
    }

    public Scene getScene() {
        return scene;
    }
}
