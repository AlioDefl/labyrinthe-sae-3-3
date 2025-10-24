# PROJET LABYRINTHE

---

## Description
<span style="background-color:#f5f5f5; padding:6px 10px; border-radius:6px; display:block; color:black;">
Ce projet consiste à créer un <strong>labyrinthe</strong> en utilisant des <strong>structures de données</strong> et des <strong>algorithmes</strong> pour le générer et le résoudre.  
Le labyrinthe est représenté sous forme de <strong>grille</strong>, où chaque cellule peut être un <strong>mur</strong> ou un <strong>chemin</strong>.
</span>

---

## Membres du groupe
<span style="background-color:#eef2f7; padding:6px 10px; border-radius:6px; display:block; color:black;">  
<ul style="color:black;">
<li>Alex MARESCAUX</li>  
<li>Aliocha DEFLOU</li>  
<li>Emile CAMARD</li>  
<li>Matthieu CALESSE</li>  
<li>Enzo DEWAME</li>  
</ul>
</span>  

---

## Outils et méthode d'organisation

<span style="background-color:#f5f5f5; padding:6px 10px; border-radius:6px; display:block; color:black;">  
<ul style="color:black">
<li>Gestion de version : Git</li>  
<li>Plateforme de collaboration : Git / Google Docs / Figma / Canva</li>  
<li>Outils de développement : Visual Studio Code / IntelliJ IDEA</li>  
<li>Langage de programmation : Java</li>  
</ul>
</span>  

**Lien vers le dépôt Git** : [Accéder au projet](https://gitlab.univ-lille.fr/sae302/2025/H4_SAE3.3)

---

## Suivi du projet

### Semaine du 29 septembre
<span style="background-color:#eef2f7; padding:6px 10px; border-radius:6px; display:block; color:black;">  
<ul style="color:black">
<li>Création du dépôt Git</li>  
<li>Mise en place de la structure du projet</li>  
<li>Répartition des tâches entre les membres du groupe</li>  
</ul>
</span>  

---

### Tâches attribuées

| Tâche                                                                                                  | Membre du groupe            |
|--------------------------------------------------------------------------------------------------------|-----------------------------|
| <span style="background-color:#FFB6C1; padding:2px 6px; border-radius:4px; color:black;">Création du dépôt Git</span> | Alex MARESCAUX              | 
| <span style="background-color:#ADD8E6; padding:2px 6px; border-radius:4px; color:black;">Prototype Figma</span>     | Aliocha DEFLOU              |
| <span style="background-color:#90EE90; padding:2px 6px; border-radius:4px; color:black;">Fiche descriptive</span>   | Emile CAMARD, Enzo DEWAME  |
| <span style="background-color:#FFD700; padding:2px 6px; border-radius:4px; color:black;">Diagramme de classe</span> | Matthieu CALESSE, Alex MARESCAUX |
| <span style="background-color:#FFA500; padding:2px 6px; border-radius:4px; color:black;">Diagramme de CU</span>     | Matthieu CALESSE            |

### Reflexion sur l'organisation des classes

<span style="background-color:#f5f5f5; padding:6px 10px; border-radius:6px; display:block; color:black;">
<ul>
<li>Le projet est structuré pour séparer clairement les responsabilités de chaque classe.</li>  
<li><strong>`Jeu`</strong> : point d'entrée, orchestre le programme et crée les parties.</li>  
<li><strong>`Menu`</strong> : gère l'affichage et récupère les choix du joueur.</li>  
<li><strong>`Partie`</strong> : représente une session, contient le joueur, le labyrinthe et le mode choisi.</li>  
<li><strong>`ModeJeu`</strong> : classe abstraite pour différencier <strong>ModeLibre</strong> et <strong>ModeProgression</strong>.</li>  
<li><strong>`Étape`</strong> et <strong>`Défi`</strong> : organisent la progression dans le mode progression.</li>  
<li><strong>`Labyrinthe`</strong> : contient les cellules, gère la génération et vérifie les chemins.</li>  
<li><strong>`Cellule`</strong> : représente chaque case du labyrinthe (mur, entrée, sortie).</li>  
<li><strong>`Joueur`</strong> : stocke les informations permanentes comme le score et les défis réussis.</li>  
<li>Cette organisation rend le projet <strong>clair, modulable et facile à faire évoluer</strong>.</li>
</ul>
</span>

### Semaine du 6 octobre

<span style="background-color:#eef2f7; padding:6px 10px; border-radius:6px; display:block; color:black;">
<ul style="color:black">
<li>Re-Structuration du git</li>  
<li>pom.xml changé</li>  
<li>avancé sur l'uml</li>  
<li>finalisation de la maquette figma</li>  
<li>finalisation du rendu Analyse</li>  
<li>test de logique pour générer et affiché un labyrinthe</li>
</ul>
</span>

---

### Tâches attribuées

| Tâche                                                                                                                | Membre du groupe                 |
|----------------------------------------------------------------------------------------------------------------------|----------------------------------|
| <span style="background-color:#FFB6C1; padding:2px 6px; border-radius:4px; color:black;">Restructuration du git et pom.xml</span> | Alex MARESCAUX                   | 
| <span style="background-color:#ADD8E6; padding:2px 6px; border-radius:4px; color:black;">Prototype Figma Finalisé</span>          | Aliocha DEFLOU                   |
| <span style="background-color:#90EE90; padding:2px 6px; border-radius:4px; color:black;">Rendu Analyse</span>                     | Enzo DEWAME                      |
| <span style="background-color:#FFD700; padding:2px 6px; border-radius:4px; color:black;">Diagramme de classe</span>               | Matthieu CALESSE, Alex MARESCAUX |
| <span style="background-color:#90EE90; padding:2px 6px; border-radius:4px; color:black;">Test de logique code</span>              | Emile CAMARD                     |


### Semaine du 13 octobre

<span style="background-color:#eef2f7; padding:6px 10px; border-radius:6px; display:block; color:black;">
<ul style="color:black">
<li>Correction arborescence du projet</li>  
<li>pom.xml changé et déplacé à la racine</li>  
<li>création des classes principales de l'uml</li>  
<li>création du fichier csv pour le mode progression</li>
<li>Création de test</li>
li>Intégration de la maquette figma en front</li>
li>Intégration d'une javadoc</li>
</ul>
</span>

---

### Tâches attribuées

| Tâche                                                                                                                            | Membre du groupe                          |
|----------------------------------------------------------------------------------------------------------------------------------|-------------------------------------------|
| <span style="background-color:#FFB6C1; padding:2px 6px; border-radius:4px; color:black;">Implementer le modele + MVC</span>      | Alex MARESCAUX, Emile CAMARD, Enzo DEWAME | 
| <span style="background-color:#FFB6C1; padding:2px 6px; border-radius:4px; color:black;">pom.xml + organisation dossier</span>   | Alex MARESCAUX, Matthieu Calesse          |
| <span style="background-color:#FFB6C1; padding:2px 6px; border-radius:4px; color:black;">Csv mode progression</span>             | Alex MARESCAUX                            |
| <span style="background-color:#FFD700; padding:2px 6px; border-radius:4px; color:black;">Création de la première vue test</span> | Matthieu Calesse                          |
| <span style="background-color:#FFB6C1; padding:2px 6px; border-radius:4px; color:black;">Création Vue Jeu</span>                 | Alex Marescaux                            |
| <span style="background-color:#FFB6C1; padding:2px 6px; border-radius:4px; color:black;">Test</span>                             | Enzo DEWAME                               |
| <span style="background-color:#FFB6C1; padding:2px 6px; border-radius:4px; color:black;">Integration de la maquette</span>       | Aliocha DEFLOU                            |
| <span style="background-color:#FFB6C1; padding:2px 6px; border-radius:4px; color:black;">Intégration d'une java doc</span>       | Emile Camard                              |





### Sur quoi avons-nous bloqué

<span style="background-color:#f5f5f5; padding:6px 10px; border-radius:6px; display:block; color:black;">
Nous avons un peu de mal à organiser nos branches mais avec de la communication, cela rend le projet plus facile à gérer et rend tout cela plus propre.
</span>

### Qu'allons-nous faire la semaine prochaine

<span style="background-color:#f5f5f5; padding:6px 10px; border-radius:6px; display:block; color:black;">
<ul>
<li>Continuer la java dox</li>  
<li>Continuer l'intégration de la maquette et la corriger la logique</li>
<li>Implémenter la possibiliter de charger une partie</li>
li>Améliorer les tests</li>
</ul>
</span>


### Semaine du 20 octobre

<span style="background-color:#eef2f7; padding:6px 10px; border-radius:6px; display:block; color:black;">
<ul style="color:black">
<li>Finir toutes les fonctionnalités demandées au jalon 1</li>  
<li>Mettre en place une sauvegarde efficace</li>  
<li>Finaliser le mode progression</li>  
<li>Poursuivre les tests</li>  
<li>Améliorer le visuel</li>  
<li>Maintenir une Javadoc à jour</li>
</ul>
</span>


---

### Tâches attribuées

| Tâche                                                                                                                                                                | Membre du groupe                 |
|----------------------------------------------------------------------------------------------------------------------------------------------------------------------|----------------------------------|
| <span style="background-color:#FFB6C1; padding:2px 6px; border-radius:4px; color:black;">Mise en place d’une sauvegarde efficace</span>                              | Alex MARESCAUX, Matthieu CALESSE |
| <span style="background-color:#FFB6C1; padding:2px 6px; border-radius:4px; color:black;">Amélioration du mode progression</span>                                     | Alex MARESCAUX                   |
| <span style="background-color:#FFB6C1; padding:2px 6px; border-radius:4px; color:black;">Amélioration de la couverture des tests et ajouts de nouveaux tests.</span> | Enzo DEWAME                      |
| <span style="background-color:#FFB6C1; padding:2px 6px; border-radius:4px; color:black;">Amélioration du visuel</span>                                               | Aliocha DEFLOU                   |
| <span style="background-color:#FFB6C1; padding:2px 6px; border-radius:4px; color:black;">Maintien d’une Javadoc à jour</span>                                        | Emile CAMARD                     |



### Sur quoi avons-nous bloqué

<span style="background-color:#f5f5f5; padding:6px 10px; border-radius:6px; display:block; color:black;">
Nous rencontrons quelques difficultés dans l’organisation et l’attribution des tâches ; nous devons améliorer notre communication afin d’être plus efficaces et de mieux répartir le travail. </span>

### Qu'allons-nous faire la semaine prochaine

<span style="background-color:#000000; padding:6px 10px; border-radius:6px; display:block; color:#000000;">
<ul>
<li>Régler les bugs potentiels</li>  
<li>Préparer la suite et le jalon 2</li>
<li>Améliorer la documentation</li>
<li>Optimiser le code</li>
<li>Deplacement avec touches du clavier</li>
<li>Améliorer l'affichage pour un rendu agreable et fluide</li>
<li>Reflechir et implemter la gestion du score</li>
<li>Gerer l'accesibilité au labyrinthe dans le mode progression</li>

</ul>
</span>








