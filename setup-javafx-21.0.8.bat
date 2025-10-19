@echo off
echo Configuration de JavaFX 21.0.8...

REM Créer le répertoire lib s'il n'existe pas
if not exist "lib" mkdir lib

REM Télécharger JavaFX 21.0.8 SDK
echo Téléchargement de JavaFX 21.0.8 SDK...
powershell -Command "Invoke-WebRequest -Uri 'https://download2.gluonhq.com/openjfx/21.0.8/openjfx-21.0.8_windows-x64_bin-sdk.zip' -OutFile 'lib\javafx-21.0.8-sdk.zip'"

if %ERRORLEVEL% neq 0 (
    echo Erreur lors du téléchargement
    pause
    exit /b 1
)

echo Téléchargement réussi !
echo Extraction de JavaFX...

REM Extraire JavaFX
powershell -Command "Expand-Archive -Path 'lib\javafx-21.0.8-sdk.zip' -DestinationPath 'lib\' -Force"

REM Supprimer le fichier ZIP
del "lib\javafx-21.0.8-sdk.zip"

echo JavaFX 21.0.8 configuré avec succès !
echo Le SDK est maintenant disponible dans lib\javafx-sdk-21.0.8\
