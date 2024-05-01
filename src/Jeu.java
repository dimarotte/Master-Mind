import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.HashMap;


public class Jeu {

    private String[] joueurs;
    private HashMap<String, Integer> scores;
    private Menu.DIFFICULTE difficulte = Menu.DIFFICULTE.FACILE;
    private int nbPions = 4;
    private int nbCouleurs = 6;
    private int nbTentatives = 10;


    public Jeu() {
        scores = new HashMap<>();
    }

    private void updateScores(HashMap<String, Integer> scores) {
        for (String joueur : scores.keySet()) {
            if (this.scores.containsKey(joueur)) {
                this.scores.put(joueur, this.scores.get(joueur) + scores.get(joueur));
            } else {
                this.scores.put(joueur, scores.get(joueur));
            }
        }
    }

    public void jouer() {

        boolean continuer = true;

        while (continuer) {
            Menu.afficherScore(scores);
            switch (Menu.afficherMenu()) {
                case 1: // Nouvelle partie
                    if (joueurs == null) {
                        joueurs = Menu.menuNomsJoueurs();
                    }

                    // Nouvelle partie
                    Partie partie = new Partie(joueurs, difficulte, nbPions, nbCouleurs, nbTentatives);
                    HashMap<String,Integer> score = partie.jouer();
                    updateScores(score);
                    break;
                case 2: // Charger une partie
                    break;
                case 3: // Sauvegarder la partie actuelle
                    break;
                case 4: // Paramètres de jeu
                    parametrer();
                    break;
                case 5: // Quitter
                    continuer = false;
                    break;
            }
        }
    }

    private void parametrer() {
        difficulte = Menu.menuDifficulte();
        nbPions = Menu.menuNbPions();
        nbCouleurs = Menu.menuNbCouleurs();
        nbTentatives = Menu.menuNbTentatives();
    }


//    public void sauvegarder(String nomSauvegarde) {
//        // sauvegarder le plateau dans un fichier
//
//        try {
//            FileOutputStream f = new FileOutputStream(new File(nomSauvegarde + ".txt"));
//            ObjectOutputStream o = new ObjectOutputStream(f);
//
//            // Write objects to file
//            o.writeObject(plateaux);
//
//            o.close();
//            f.close();
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }

    public void charger(String nomSauvegarde) {
        // charger le plateau depuis un fichier
    }


    public static void main(String[] args) {
        new Jeu().jouer();
    }
}
