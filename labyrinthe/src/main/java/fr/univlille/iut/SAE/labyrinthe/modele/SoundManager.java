package fr.univlille.iut.SAE.labyrinthe.modele;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.AudioClip;
import javafx.util.Duration;

import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/**
 * Gestionnaire centralisé pour la musique et les effets sonores du jeu
 */
public class SoundManager {

    private static SoundManager instance;

    private MediaPlayer musiqueDefond;
    private Map<String, AudioClip> effetsSonores;

    private double volumeMusique = 0.5;
    private double volumeEffets = 0.7;
    private boolean musiqueActivee = true;
    private boolean effetsActives = true;

    /**
     * Constructeur privé (Singleton)
     */
    private SoundManager() {
        effetsSonores = new HashMap<>();
        chargerRessources();
    }

    /**
     * Récupère l'instance unique du SoundManager
     */
    public static SoundManager getInstance() {
        if (instance == null) {
            instance = new SoundManager();
        }
        return instance;
    }

    /**
     * Charge toutes les ressources audio
     */
    private void chargerRessources() {
        try {
            // Charger la musique de fond
            URL musicUrl = getClass().getResource("/audio/musique_fond.mp3");
            if (musicUrl != null) {
                Media media = new Media(musicUrl.toString());
                musiqueDefond = new MediaPlayer(media);
                musiqueDefond.setCycleCount(MediaPlayer.INDEFINITE);
                musiqueDefond.setVolume(volumeMusique);
            }

            // Charger les effets sonores (si disponibles)
            chargerEffetSonore("victoire", "/audio/victoire.wav");
            chargerEffetSonore("defaite", "/audio/defaite.wav");
            chargerEffetSonore("clic", "/audio/clic.wav");
            chargerEffetSonore("collision", "/audio/collision.wav");
            chargerEffetSonore("teleport", "/audio/teleport.wav");
            chargerEffetSonore("bonus", "/audio/bonus.wav");

        } catch (Exception e) {
            System.err.println("Erreur lors du chargement des ressources audio : " + e.getMessage());
        }
    }

    /**
     * Charge un effet sonore
     */
    private void chargerEffetSonore(String nom, String chemin) {
        try {
            URL url = getClass().getResource(chemin);
            if (url != null) {
                AudioClip clip = new AudioClip(url.toString());
                clip.setVolume(volumeEffets);
                effetsSonores.put(nom, clip);
            }
        } catch (Exception e) {
            // Effet sonore optionnel, on ignore l'erreur
        }
    }

    /**
     * Démarre la musique de fond
     */
    public void demarrerMusique() {
        if (musiqueDefond != null && musiqueActivee) {
            musiqueDefond.play();
        }
    }

    /**
     * Met en pause la musique de fond
     */
    public void pauserMusique() {
        if (musiqueDefond != null) {
            musiqueDefond.pause();
        }
    }

    /**
     * Arrête la musique de fond
     */
    public void arreterMusique() {
        if (musiqueDefond != null) {
            musiqueDefond.stop();
        }
    }

    /**
     * Joue un effet sonore
     */
    public void jouerEffet(String nom) {
        if (effetsActives && effetsSonores.containsKey(nom)) {
            effetsSonores.get(nom).play();
        }
    }

    /**
     * Règle le volume de la musique (0.0 à 1.0)
     */
    public void setVolumeMusique(double volume) {
        this.volumeMusique = Math.max(0.0, Math.min(1.0, volume));
        if (musiqueDefond != null) {
            musiqueDefond.setVolume(this.volumeMusique);
        }
    }

    /**
     * Règle le volume des effets sonores (0.0 à 1.0)
     */
    public void setVolumeEffets(double volume) {
        this.volumeEffets = Math.max(0.0, Math.min(1.0, volume));
        effetsSonores.values().forEach(clip -> clip.setVolume(this.volumeEffets));
    }

    /**
     * Active ou désactive la musique
     */
    public void setMusiqueActivee(boolean activee) {
        this.musiqueActivee = activee;
        if (!activee) {
            pauserMusique();
        } else {
            demarrerMusique();
        }
    }

    /**
     * Active ou désactive les effets sonores
     */
    public void setEffetsActives(boolean actives) {
        this.effetsActives = actives;
    }

    /**
     * Vérifie si la musique est activée
     */
    public boolean isMusiqueActivee() {
        return musiqueActivee;
    }

    /**
     * Vérifie si les effets sont activés
     */
    public boolean isEffetsActives() {
        return effetsActives;
    }

    /**
     * Récupère le volume de la musique
     */
    public double getVolumeMusique() {
        return volumeMusique;
    }

    /**
     * Récupère le volume des effets
     */
    public double getVolumeEffets() {
        return volumeEffets;
    }

    /**
     * Réinitialise le lecteur audio
     */
    public void reset() {
        arreterMusique();
        if (musiqueDefond != null) {
            musiqueDefond.seek(Duration.ZERO);
        }
    }
}
