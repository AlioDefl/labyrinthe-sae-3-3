# Les ressources
Les ressources sont des données annexées au code de votre application qui se présentent généralement sous la forme de fichiers.
Ces fichiers peuvent représenter des données multimédia (image, audio, ...), des icônes, des descriptionis de menu, des polices de caractères ou simplement des données de configuration.

La différence essentielle par rapport aux fichiers standard est que l'utilisateur n'a pas à connaître leur existence et leur emplacement. Ces fichiers sont installés et deséinstallés en même temps que l'application qui les héberge.

## Les ressources en java

Les ressources java utilisent les mémes mécanismes que les chargement des classes (stockées dans les fichiers .class)
elles s'inscrivent dans les même packages. Pour utiliser une ressource (qui sera vu en java comme un objet InputStream),
une classe fera appel à son classLoader. Le plus étant alors que la ressource se trouve dans le même package de la classe utilisatrice.

## Pratiquement

Au niveau du code source, on créera un dossier de nom `resource` un seul s en anglais !.
On marquera ce dossier comme `Resources root`, puis on y dupliquera la même structure de package que pour les sources.
Le fichier ressource sera placé dans le même package que sa classe utilisatrice.

Dans le code source, on n'a plus besoin de spécifier ou faire spécifier par l'utilisateur un chemin. Il suffira d'invoquer le classLoader
et de lui donner le nom de la ressource pour en obtenir un Stream.
Les décorateurs habituel permettront de faire de ce stream une image, un son, ou fichier csv.

# Dans IntelliJ
Créer le dossier resource (selon la structure, soit à coté du dossier source soit avec Maven à coté du main/java ou du test/java)
Marquer comme ResourceRoot ou Test Resource Root.
Y placer les fichiers ressource.

#Dans le code

La méthode `getClass` désigne la classe de l'objet courant - donc indirectement son `classLoader`.
`getResourceAsStream`permet d'ouvrir la ressource et d'en faire un flux. qui pourra être vu comme `InputStreamReader`

```java
        Reader reader = new InputStreamReader(getClass().getResourceAsStream("personnes.csv"));
        List<FormatDonneeBrut> l = ChargementDonneesUtil.charger(reader);
```

Note:
* le fichier n'est pas disponible en écriture !
* On peux avoir un jeu de fichiers ressources pour les tests un autre jeu pour la production.
* Les fichier fxml peuvent être des ressource et peuvent utiliser des ressource(pour afficher un logo par exemple)

## Avantages

* ces fichiers arrivent à l installation (ou quand on clone le projet)
* Le programme marche de la même façon quelque soit l'endroit ou est déployé l'application
* Ces ressources sont automatiquement embarquées dans le fichier jar exécutable quand celui-ci est créé
* Sa construction est indépendante de l'OS hête à l'exécution (Linux, Windows, MacOs)