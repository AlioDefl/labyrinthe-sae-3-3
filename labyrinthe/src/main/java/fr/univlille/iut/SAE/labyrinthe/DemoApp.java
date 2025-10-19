package fr.univlille.iut.SAE.labyrinthe;

import fr.univlille.iut.SAE.labyrinthe.modele.LabyrintheModele;
import fr.univlille.iut.SAE.labyrinthe.modele.Difficulte;

/**
 * Version de démonstration de l'application Labyrinthe
 * Cette version utilise la console pour simuler l'interface utilisateur
 */
public class DemoApp {
    public static void main(String[] args) {
        System.out.println("=== LABYRINTHE - DÉMONSTRATION ===");
        System.out.println();
        
        // Afficher le menu principal
        afficherMenuPrincipal();
    }
    
    private static void afficherMenuPrincipal() {
        System.out.println("Menu Principal:");
        System.out.println("1. Jouer");
        System.out.println("2. Réglages");
        System.out.println("3. Se connecter");
        System.out.println("4. Quitter");
        System.out.println();
        
        // Simuler la sélection du mode de jeu
        System.out.println("Sélection du mode de jeu:");
        System.out.println("1. Mode libre");
        System.out.println("2. Mode progression");
        System.out.println();
        
        // Simuler la création d'un labyrinthe et le jeu
        System.out.println("Création d'un labyrinthe 10x10...");
        LabyrintheModele labyrinthe = new LabyrintheModele(10, 10, 20);
        labyrinthe.genererLaby();
        
        System.out.println("Labyrinthe généré !");
        System.out.println("Difficulté: " + Difficulte.FACILE);
        System.out.println("Score: 0");
        System.out.println("Coups joués: 0");
        System.out.println("Coups restants: 50");
        System.out.println();
        
        // Afficher les contrôles
        System.out.println("Contrôles:");
        System.out.println("H - Haut");
        System.out.println("G - Gauche");
        System.out.println("D - Droite");
        System.out.println("B - Bas");
        System.out.println("Q - Quitter");
        System.out.println();
        
        // Afficher la grille du labyrinthe
        afficherGrille(labyrinthe);
        
        System.out.println();
        System.out.println("=== INTERFACE JAVA FX CRÉÉE ===");
        System.out.println("Toutes les vues JavaFX ont été créées selon les maquettes Figma:");
        System.out.println("- Menu principal (connecté/non connecté)");
        System.out.println("- Sélection des profils");
        System.out.println("- Création de nouveau profil");
        System.out.println("- Profil détaillé");
        System.out.println("- Sélection du mode de jeu");
        System.out.println("- Mode libre avec paramètres");
        System.out.println("- Mode progression");
        System.out.println("- Interface de jeu avec statistiques");
        System.out.println("- Chargement/nouvelle partie");
        System.out.println();
        System.out.println("Pour utiliser l'interface JavaFX, installez JavaFX et utilisez:");
        System.out.println("java --module-path [chemin-javafx] --add-modules javafx.controls,javafx.fxml fr.univlille.iut.SAE.labyrinthe.App");
    }
    
    private static void afficherGrille(LabyrintheModele labyrinthe) {
        boolean[][] grille = labyrinthe.getGrille();
        int largeur = labyrinthe.getLargeur();
        int hauteur = labyrinthe.getHauteur();
        
        System.out.println("Grille du labyrinthe:");
        for (int j = 0; j < hauteur; j++) {
            for (int i = 0; i < largeur; i++) {
                if (i == 0 && j == 0) {
                    System.out.print("J "); // Joueur
                } else if (i == largeur - 1 && j == hauteur - 1) {
                    System.out.print("S "); // Sortie
                } else if (grille[i][j]) {
                    System.out.print("█ "); // Mur
                } else {
                    System.out.print("  "); // Vide
                }
            }
            System.out.println();
        }
    }
}
