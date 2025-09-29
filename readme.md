# PROJET LABYRINTHE  

---

## Description  
<span style="background-color:#f5f5f5; padding:6px 10px; border-radius:6px; display:block;">  
Ce projet consiste à créer un **labyrinthe** en utilisant des **structures de données** et des **algorithmes** pour le générer et le résoudre.  
Le labyrinthe est représenté sous forme de **grille**, où chaque cellule peut être un **mur** ou un **chemin**.  
</span>  

---

## Membres du groupe  
<span style="background-color:#eef2f7; padding:6px 10px; border-radius:6px; display:block;">  
- Alex MARESCAUX  
- Aliocha DEFLOU  
- Emile CAMARD  
- Mattiheu CALESSE  
- Enzo DEWAMME  
</span>  

---

## Outils et méthode d'organisation  

<span style="background-color:#f5f5f5; padding:6px 10px; border-radius:6px; display:block;">  
- Gestion de version : Git  
- Plateforme de collaboration : Git / Google Docs / Figma / Canva  
- Outils de développement : Visual Studio Code / IntelliJ IDEA  
- Langage de programmation : Java  
</span>  

**Lien vers le dépôt Git** : [Accéder au projet](https://gitlab.univ-lille.fr/sae302/2025/H4_SAE3.3)  

---

## Suivi du projet  

### Semaine du 29 septembre  
<span style="background-color:#eef2f7; padding:6px 10px; border-radius:6px; display:block;">  
- Création du dépôt Git  
- Mise en place de la structure du projet  
- Répartition des tâches entre les membres du groupe  
</span>  

---

### Tâches attribuées  

| Tâche                        | Membre du groupe            |
|-------------------------------|-----------------------------|
| <span style="background-color:#f5f5f5; padding:2px 6px; border-radius:4px;">Création du dépôt Git</span> | Alex MARESCAUX              | 
| <span style="background-color:#f5f5f5; padding:2px 6px; border-radius:4px;">Prototype Figma</span>       | Aliocha DEFLOU              |
| <span style="background-color:#f5f5f5; padding:2px 6px; border-radius:4px;">Fiche descriptive</span>     | Emile CAMARD, Enzo DEWAMME  |
| <span style="background-color:#f5f5f5; padding:2px 6px; border-radius:4px;">Diagramme de classe</span>   | Mattiheu CALESSE, Alex MARESCAUX |
| <span style="background-color:#f5f5f5; padding:2px 6px; border-radius:4px;">Diagramme de CU</span>       | Matthieu CALESSE            |


 ### Reflexion sur l'organisation des classes

- Le projet est structuré pour séparer clairement les responsabilités de chaque classe.  
- **`Jeu`** : point d'entrée, orchestre le programme et crée les parties.  
- **`Menu`** : gère l'affichage et récupère les choix du joueur.  
- **`Partie`** : représente une session, contient le joueur, le labyrinthe et le mode choisi.  
- **`ModeJeu`** : classe abstraite pour différencier **ModeLibre** et **ModeProgression**.  
- **`Étape`** et **`Défi`** : organisent la progression dans le mode progression.  
- **`Labyrinthe`** : contient les cellules, gère la génération et vérifie les chemins.  
- **`Cellule`** : représente chaque case du labyrinthe (mur, entrée, sortie).  
- **`Joueur`** : stocke les informations permanentes comme le score et les défis réussis.  
- Cette organisation rend le projet **clair, modulable et facile à faire évoluer**.
