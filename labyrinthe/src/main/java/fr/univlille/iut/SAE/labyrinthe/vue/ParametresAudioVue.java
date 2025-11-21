package fr.univlille.iut.SAE.labyrinthe.vue;

import fr.univlille.iut.SAE.labyrinthe.modele.SoundManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

/**
 * Vue pour gérer les paramètres audio (volume musique, volume effets, activation/désactivation)
 */
public class ParametresAudioVue {
    private Stage stage;
    private SoundManager soundManager;

    /**
     * Constructeur qui ouvre une nouvelle fenêtre de paramètres audio
     */
    public ParametresAudioVue() {
        this.soundManager = SoundManager.getInstance();
        creerInterface();
    }

    /**
     * Crée l'interface graphique des paramètres audio
     */
    private void creerInterface() {
        stage = new Stage();
        stage.setTitle("Paramètres Audio");

        VBox root = new VBox(20);
        root.setPadding(new Insets(30));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #87CEEB, #4682B4);");

        // Titre
        Label titre = new Label("⚙ Paramètres Audio");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        titre.setTextFill(Color.WHITE);

        // Section Musique
        VBox musiqueBox = creerSectionMusique();

        // Section Effets Sonores
        VBox effetsBox = creerSectionEffets();

        // Bouton Fermer
        Button fermerBtn = creerBouton("Fermer", 200, 40);
        fermerBtn.setOnAction(e -> stage.close());

        root.getChildren().addAll(titre, musiqueBox, effetsBox, fermerBtn);

        Scene scene = new Scene(root, 400, 450);
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Crée la section de contrôle de la musique de fond
     */
    private VBox creerSectionMusique() {
        VBox box = new VBox(10);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(15));
        box.setStyle("-fx-background-color: rgba(255, 255, 255, 0.9); -fx-background-radius: 10px;");

        Label label = new Label("🎵 Musique de fond");
        label.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        label.setTextFill(Color.web("#FF1493"));

        // Checkbox pour activer/désactiver
        CheckBox musiqueCheckBox = new CheckBox("Musique activée");
        musiqueCheckBox.setSelected(soundManager.isMusiqueActivee());
        musiqueCheckBox.setFont(Font.font("Arial", 14));
        musiqueCheckBox.setOnAction(e -> {
            soundManager.setMusiqueActivee(musiqueCheckBox.isSelected());
        });

        // Slider pour le volume
        Label volumeLabel = new Label("Volume : " + (int)(soundManager.getVolumeMusique() * 100) + "%");
        volumeLabel.setFont(Font.font("Arial", 14));

        Slider volumeSlider = new Slider(0, 1, soundManager.getVolumeMusique());
        volumeSlider.setShowTickLabels(false);
        volumeSlider.setShowTickMarks(false);
        volumeSlider.setPrefWidth(250);
        volumeSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            soundManager.setVolumeMusique(newVal.doubleValue());
            volumeLabel.setText("Volume : " + (int)(newVal.doubleValue() * 100) + "%");
        });

        // Boutons de test
        HBox boutonsMusique = new HBox(10);
        boutonsMusique.setAlignment(Pos.CENTER);

        Button playBtn = creerPetitBouton("▶ Play", 80, 30);
        playBtn.setOnAction(e -> soundManager.demarrerMusique());

        Button pauseBtn = creerPetitBouton("⏸ Pause", 80, 30);
        pauseBtn.setOnAction(e -> soundManager.pauserMusique());

        Button stopBtn = creerPetitBouton("⏹ Stop", 80, 30);
        stopBtn.setOnAction(e -> soundManager.arreterMusique());

        boutonsMusique.getChildren().addAll(playBtn, pauseBtn, stopBtn);

        box.getChildren().addAll(label, musiqueCheckBox, volumeLabel, volumeSlider, boutonsMusique);
        return box;
    }

    /**
     * Crée la section de contrôle des effets sonores
     */
    private VBox creerSectionEffets() {
        VBox box = new VBox(10);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(15));
        box.setStyle("-fx-background-color: rgba(255, 255, 255, 0.9); -fx-background-radius: 10px;");

        Label label = new Label("🔊 Effets sonores");
        label.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        label.setTextFill(Color.web("#FF1493"));

        // Checkbox pour activer/désactiver
        CheckBox effetsCheckBox = new CheckBox("Effets activés");
        effetsCheckBox.setSelected(soundManager.isEffetsActives());
        effetsCheckBox.setFont(Font.font("Arial", 14));
        effetsCheckBox.setOnAction(e -> {
            soundManager.setEffetsActives(effetsCheckBox.isSelected());
        });

        // Slider pour le volume
        Label volumeLabel = new Label("Volume : " + (int)(soundManager.getVolumeEffets() * 100) + "%");
        volumeLabel.setFont(Font.font("Arial", 14));

        Slider volumeSlider = new Slider(0, 1, soundManager.getVolumeEffets());
        volumeSlider.setShowTickLabels(false);
        volumeSlider.setShowTickMarks(false);
        volumeSlider.setPrefWidth(250);
        volumeSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            soundManager.setVolumeEffets(newVal.doubleValue());
            volumeLabel.setText("Volume : " + (int)(newVal.doubleValue() * 100) + "%");
        });

        // Bouton de test
        Button testBtn = creerPetitBouton("🎉 Tester (Victoire)", 200, 30);
        testBtn.setOnAction(e -> soundManager.jouerEffet("victoire"));

        box.getChildren().addAll(label, effetsCheckBox, volumeLabel, volumeSlider, testBtn);
        return box;
    }

    /**
     * Crée un bouton stylisé
     */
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

    /**
     * Crée un petit bouton stylisé
     */
    private Button creerPetitBouton(String texte, double largeur, double hauteur) {
        Button bouton = new Button(texte);
        bouton.setPrefSize(largeur, hauteur);
        bouton.setStyle(
                "-fx-background-color: #87CEEB; " +
                "-fx-text-fill: #000080; " +
                "-fx-font-size: 12px; " +
                "-fx-font-weight: bold; " +
                "-fx-border-radius: 5px; " +
                "-fx-background-radius: 5px; " +
                "-fx-border-color: #4682B4; " +
                "-fx-border-width: 2px;"
        );

        bouton.setOnMouseEntered(e -> bouton.setStyle(
                "-fx-background-color: #4682B4; " +
                "-fx-text-fill: white; " +
                "-fx-font-size: 12px; " +
                "-fx-font-weight: bold; " +
                "-fx-border-radius: 5px; " +
                "-fx-background-radius: 5px; " +
                "-fx-border-color: #000080; " +
                "-fx-border-width: 2px;"
        ));

        bouton.setOnMouseExited(e -> bouton.setStyle(
                "-fx-background-color: #87CEEB; " +
                "-fx-text-fill: #000080; " +
                "-fx-font-size: 12px; " +
                "-fx-font-weight: bold; " +
                "-fx-border-radius: 5px; " +
                "-fx-background-radius: 5px; " +
                "-fx-border-color: #4682B4; " +
                "-fx-border-width: 2px;"
        ));

        return bouton;
    }
}
