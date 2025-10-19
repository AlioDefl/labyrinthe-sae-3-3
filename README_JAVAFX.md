# Labyrinthe - Interface JavaFX

## Description

Ce projet implémente un jeu de labyrinthe avec une interface utilisateur JavaFX basée sur les maquettes Figma fournies. L'application suit une architecture MVC (Modèle-Vue-Contrôleur) et propose deux modes de jeu : Mode Libre et Mode Progression.

## Structure du Projet

### Modèle (Package `modele`)
- `Joueur.java` - Gestion des profils de joueurs
- `LabyrintheModele.java` - Logique du labyrinthe
- `Difficulte.java` - Énumération des niveaux de difficulté
- `Partie.java` - Gestion des parties
- `JeuObservateur.java` - Interface pour le pattern Observer

### Vue (Package `vue`)
- `AppManager.java` - Gestionnaire principal de navigation
- `MenuPrincipalVue.java` - Menu principal (non connecté)
- `MenuPrincipalConnecteVue.java` - Menu principal (connecté)
- `SelectionProfilsVue.java` - Sélection des profils
- `NouveauProfilVue.java` - Création de nouveau profil
- `ProfilDetailleVue.java` - Affichage des détails du profil
- `SelectionModeVue.java` - Sélection du mode de jeu
- `ModeLibreVue.java` - Mode libre avec paramètres
- `ModeProgressionVue.java` - Mode progression
- `JeuVue.java` - Interface de jeu avec statistiques
- `ChargerPartieVue.java` - Chargement de partie
- `NouvellePartieVue.java` - Création de nouvelle partie

### Contrôleur (Package `controleur`)
- `Controleur.java` - Gestion des interactions utilisateur

## Fonctionnalités Implémentées

### Interface Utilisateur
✅ **Menu Principal** - Écran d'accueil avec options Jouer, Réglages, Se connecter
✅ **Gestion des Profils** - Création, sélection et affichage des profils
✅ **Sélection du Mode** - Choix entre Mode Libre et Mode Progression
✅ **Mode Libre** - Paramétrage personnalisé du labyrinthe
✅ **Mode Progression** - Progression structurée avec niveaux
✅ **Interface de Jeu** - Grille interactive avec statistiques en temps réel
✅ **Système de Navigation** - Navigation fluide entre les écrans

### Fonctionnalités de Jeu
✅ **Génération de Labyrinthe** - Algorithme DFS pour créer des labyrinthes parfaits
✅ **Système de Déplacement** - Contrôles H/G/D/B (Haut/Gauche/Droite/Bas)
✅ **Statistiques** - Score, coups joués, coups restants
✅ **Gestion des Difficultés** - Facile, Moyen, Difficile
✅ **Sauvegarde** - Système de sauvegarde des parties

## Installation et Exécution

### Prérequis
- Java 17 ou supérieur
- JavaFX 21.0.5

### Méthode 1 : Avec Maven (Recommandée)
```bash
mvn clean compile
mvn javafx:run
```

### Méthode 2 : Compilation Manuelle
1. Téléchargez JavaFX 21.0.5 depuis [OpenJFX](https://openjfx.io/)
2. Compilez le projet :
```bash
javac -d target/classes -cp "lib/*" labyrinthe/src/main/java/fr/univlille/iut/SAE/labyrinthe/*.java labyrinthe/src/main/java/fr/univlille/iut/SAE/labyrinthe/controleur/*.java labyrinthe/src/main/java/fr/univlille/iut/SAE/labyrinthe/modele/*.java labyrinthe/src/main/java/fr/univlille/iut/SAE/labyrinthe/vue/*.java
```

3. Exécutez l'application :
```bash
java --module-path [chemin-javafx] --add-modules javafx.controls,javafx.fxml -cp "target/classes" fr.univlille.iut.SAE.labyrinthe.App
```

### Méthode 3 : Version de Démonstration (Sans JavaFX)
```bash
java -cp "target/classes" fr.univlille.iut.SAE.labyrinthe.DemoApp
```

## Utilisation

### Navigation
1. **Démarrage** - L'application s'ouvre sur le menu principal
2. **Connexion** - Cliquez sur "Se connecter" pour sélectionner un profil
3. **Mode de Jeu** - Choisissez entre Mode Libre ou Mode Progression
4. **Jeu** - Utilisez les boutons H/G/D/B pour vous déplacer dans le labyrinthe

### Contrôles
- **H** - Se déplacer vers le haut
- **G** - Se déplacer vers la gauche  
- **D** - Se déplacer vers la droite
- **B** - Se déplacer vers le bas
- **Quitter** - Retourner au menu principal

### Objectif
Atteindre la case bleue (sortie) en évitant les murs noirs. Le joueur est représenté par un carré rouge.

## Architecture

### Pattern Observer
L'interface `JeuObservateur` permet aux vues de se mettre à jour automatiquement lorsque l'état du jeu change.

### Pattern MVC
- **Modèle** : Logique métier et données
- **Vue** : Interface utilisateur JavaFX
- **Contrôleur** : Gestion des interactions

### Navigation
Le `AppManager` centralise la navigation entre les différentes vues, permettant une architecture modulaire et maintenable.

## Personnalisation

### Ajout de Nouvelles Difficultés
Modifiez l'énumération `Difficulte.java` et ajustez la logique dans `NouvellePartieVue.java`.

### Modification du Style
Les styles CSS sont définis directement dans les classes Java. Modifiez les méthodes `creerBouton()` pour changer l'apparence.

### Ajout de Fonctionnalités
1. Créez une nouvelle vue dans le package `vue`
2. Ajoutez la méthode de navigation dans `AppManager.java`
3. Connectez les boutons aux actions appropriées

## Dépannage

### Erreur "JavaFX not found"
- Vérifiez que JavaFX est correctement installé
- Utilisez la version de démonstration si JavaFX n'est pas disponible

### Erreur de compilation
- Vérifiez que Java 17+ est installé
- Vérifiez que tous les fichiers sont dans les bons packages

## Contribution

Pour contribuer au projet :
1. Respectez l'architecture MVC existante
2. Ajoutez des tests pour les nouvelles fonctionnalités
3. Documentez les nouvelles classes et méthodes
4. Suivez les conventions de nommage Java

## Licence

Ce projet est développé dans le cadre d'un projet académique SAE (Situation d'Apprentissage et d'Évaluation).
