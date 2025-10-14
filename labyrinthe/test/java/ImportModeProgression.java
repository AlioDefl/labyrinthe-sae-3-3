import fr.univlille.iut.SAE.labyrinthe.modele.Defi;
import fr.univlille.iut.SAE.labyrinthe.modele.Etape;
import fr.univlille.iut.SAE.labyrinthe.modele.ModeProgression;

public class ImportModeProgression {

    public static void main(String[] args) {
        ModeProgression modeProgression = new ModeProgression();

        modeProgression.chargerDepuisCSV("labyrinthe/docs/ressources/mode_progression.csv");

        for(Etape e : modeProgression.getEtapes()){
            for(Defi d : e.getDefis()){
                System.out.println(d);
            }
        }
    }
}
