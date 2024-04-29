import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.HashMap;


public class Jeu {

    private HashMap<String, Plateau> plateaux;


    public Jeu() {
        plateaux = new HashMap<>();
    }


    public void sauvegarder(String nomSauvegarde) {
        // sauvegarder le plateau dans un fichier

        try {
            FileOutputStream f = new FileOutputStream(new File(nomSauvegarde + ".txt"));
            ObjectOutputStream o = new ObjectOutputStream(f);

            // Write objects to file
            o.writeObject(plateaux);

            o.close();
            f.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
