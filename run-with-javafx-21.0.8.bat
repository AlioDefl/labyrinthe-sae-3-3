@echo off
echo Compilation du projet Labyrinthe avec JavaFX 21.0.8...

REM Vérifier que JavaFX est installé
if not exist "lib\javafx-sdk-21.0.8" (
    echo JavaFX 21.0.8 non trouvé. Exécutez d'abord setup-javafx-21.0.8.bat
    pause
    exit /b 1
)

REM Créer le répertoire de sortie s'il n'existe pas
if not exist "target\classes" mkdir target\classes

REM Compiler tous les fichiers Java avec JavaFX dans le classpath
javac -d target\classes -cp "lib\javafx-sdk-21.0.8\lib\*" labyrinthe\src\main\java\fr\univlille\iut\SAE\labyrinthe\*.java labyrinthe\src\main\java\fr\univlille\iut\SAE\labyrinthe\controleur\*.java labyrinthe\src\main\java\fr\univlille\iut\SAE\labyrinthe\modele\*.java labyrinthe\src\main\java\fr\univlille\iut\SAE\labyrinthe\vue\*.java

if %ERRORLEVEL% neq 0 (
    echo Erreur de compilation
    pause
    exit /b 1
)

echo Compilation réussie !
echo Lancement de l'application avec JavaFX 21.0.8...

REM Lancer l'application avec JavaFX
java -cp "target\classes;lib\javafx-sdk-21.0.8\lib\*" --module-path "lib\javafx-sdk-21.0.8\lib" --add-modules javafx.controls,javafx.fxml fr.univlille.iut.SAE.labyrinthe.App

pause
