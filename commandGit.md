# Mémo Git - Commandes essentielles

## Configuration
git config --global user.name "Nom"
git config --global user.email "email@example.com"
git config --list

## Initialisation d’un dépôt
git init           # Crée un dépôt local
git clone <url>    # Clone un dépôt distant

## Gestion des fichiers
git status         # État des fichiers
git add <fichier>  # Prépare un fichier pour commit
git add .          # Prépare tous les fichiers modifiés
git rm <fichier>   # Supprime un fichier suivi

## Commits
git commit -m "message"     # Crée un commit avec message
git commit -am "message"    # Ajoute + commit pour fichiers suivis
git log                     # Historique des commits
git log --oneline           # Historique condensé
git show <commit>           # Détails d’un commit

## Branches
git branch                  # Liste les branches locales
git branch <nom>            # Crée une nouvelle branche
git checkout <nom>          # Change de branche
git switch <nom>            # Alternative à checkout
git merge <branche>         # Fusionne une branche dans la courante
git branch -d <branche>     # Supprime une branche locale

## Travail avec le dépôt distant
git remote -v               # Liste les dépôts distants
git remote add origin <url> # Ajouter un dépôt distant
git fetch                   # Récupère les modifications sans fusion
git pull                    # Récupère et fusionne
git push -u origin <branche> # Envoie les commits locaux
git push                    # Pousse les commits après setup initial

## Revert / Reset
git revert <commit>          # Annule un commit sans supprimer l’historique
git reset --hard <commit>    # Annule tous les commits après <commit>
git checkout -- <fichier>    # Restaure un fichier depuis le dernier commit

## Stash (mise de côté temporaire)
git stash                   # Met de côté les changements
git stash apply             # Récupère les changements sans supprimer le stash
git stash pop               # Récupère et supprime le stash
git stash list              # Liste les stashes

## Comparaison
git diff                   # Différences non indexées
git diff --staged           # Différences entre index et dernier commit
git diff <branche1> <branche2> # Différences entre branches

## Tagging
git tag                    # Liste les tags
git tag <nom>               # Crée un tag
git push origin <tag>       # Pousse un tag sur le dépôt distant
"""
