import javafx.*;

public class Menu extends Stage{
    public Menu(){
        VBox root = new Vbox();
        Label label = new Label("Labyrinthe");
        root.add(label);

        this.setScene(new Scene(root,300,300));
        this.setTitle("Labyrinthe");
        this.show();
    }
}