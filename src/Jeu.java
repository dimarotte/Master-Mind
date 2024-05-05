import java.io.*;
import java.util.HashMap;

import static java.util.Objects.requireNonNull;

/**
 * Classe principale du jeu
 */
public class Jeu {

    private String[] joueurs;
    private HashMap<String, Integer> scores;
    private Menu.DIFFICULTE difficulte = Menu.DIFFICULTE.FACILE;
    private int nbPions = 4;
    private int nbCouleurs = 6;
    private int nbTentatives = 10;

    private static final String CHEMIN_SAUVEGARDES = "sauvegardes/";


    public Jeu() {
        scores = new HashMap<>();
    }

    /**
     * Met à jour les scores des joueurs
     *
     * @param scores les scores à ajouter
     */
    private void updateScores(HashMap<String, Integer> scores) {
        for (String joueur : requireNonNull(scores).keySet()) {
            if (this.scores.containsKey(joueur)) {
                this.scores.put(joueur, this.scores.get(joueur) + scores.get(joueur));
            } else {
                this.scores.put(joueur, scores.get(joueur));
            }
        }
    }

    /**
     * Lance le jeu
     */
    public void jouer() {

        boolean continuer = true;
        Partie partie = null;
        int suivant = 0; //TODO utilse un flag pour reprendre la partie en cours
        int choix;

        while (continuer) {
            Menu.afficherScore(scores);

            // permet de reprendre la partie en cours
            if (suivant != 0) {
                choix = suivant;
                suivant = 0;
            } else {
                choix = Menu.afficherMenu();
            }
            switch (choix) {
                case 1: // Nouvelle partie
                    if (joueurs == null) {
                        joueurs = Menu.menuNomsJoueurs();
                        for (String joueur : joueurs) {
                            scores.put(joueur, 0);
                        }
                    }

                    // Nouvelle partie
                    if (partie == null) {
                        partie = new Partie(joueurs, difficulte, nbPions, nbCouleurs, nbTentatives);
                    }

                    Partie.Status retour = partie.jouer();

                    if (retour == Partie.Status.TERMINEE) {
                        updateScores(partie.getScores());
                        partie = null;
                    } else if (retour == Partie.Status.DEMANDE_SAUVEGARDE) {
                        sauvegarder(partie);

                    } else if (retour == Partie.Status.QUITTEE) {
                        // retour au menu
                    }
                    break;
                case 2: // Charger une partie
                    partie = charger();
                    if (partie != null) {
                        suivant = 1;
                    }
                    break;
                case 3: // Sauvegarder la partie actuelle
                    sauvegarder(null);
                    break;
                case 4: // Paramètres de jeu
                    parametrer();
                    break;
                case 5: // Quitter
                    continuer = false;
                    break;
                //TODO cas changer les joueurs
            }
        }
    }

    /**
     * Permet de paramétrer la partie
     */
    private void parametrer() {
        difficulte = Menu.menuDifficulte();
        nbPions = Menu.menuNbPions();
        nbCouleurs = Menu.menuNbCouleurs();
        nbTentatives = Menu.menuNbTentatives();
    }


    /**
     * Sauvegarde la partie dans un fichier
     *
     * @param partie la partie à sauvegarder
     */
    public void sauvegarder(Partie partie) {
        // sauvegarder le plateau dans un fichier

        System.out.print("Entrez le nom de la sauvegarde : ");
        String nomSauvegarde = Menu.saisirChaineNonVide();

        // Essayer creer le dossier sauvegardes
        File dossier = new File(CHEMIN_SAUVEGARDES);
        if (!dossier.exists()) {
            dossier.mkdir();
        }

        try {
            File file = new File(CHEMIN_SAUVEGARDES + nomSauvegarde);
            FileOutputStream f = new FileOutputStream(file);
            ObjectOutputStream o = new ObjectOutputStream(f);

            o.writeObject(joueurs);

            o.writeObject(difficulte);
            o.writeObject(nbPions);
            o.writeObject(nbCouleurs);
            o.writeObject(nbTentatives);

            o.writeObject(scores);
            o.writeObject(partie);

            o.close();
            f.close();
        } catch (IOException e) {
            System.out.println("Erreur lors de la sauvegarde");
            e.printStackTrace();
        }
    }

    /**
     * Charge une partie depuis un fichier
     *
     * @return la partie chargée
     */
    public Partie charger() {
        // charger le plateau depuis un fichier
        Menu.resetTerminal();
        System.out.println("Liste des sauvegardes : ");
        File dossier = new File(CHEMIN_SAUVEGARDES);
        File[] fichiers = dossier.listFiles();
        if (fichiers != null) {
            for (File fichier : fichiers) {
                System.out.printf("- %s%n", fichier.getName());
            }
        }

        System.out.print("Vous pouvez entrer le chemin complet du fichier si il n'est pas dans le dossier sauvegardes (ex : /home/dimitry/partie1) : ");
        System.out.println("Note: Entrez 'q' pour quitter");

        System.out.print("Entrez le nom de la sauvegarde : ");

        String nomSauvegarde = Menu.saisirChaineNonVide();
        if (nomSauvegarde.equals("q")) {
            return null;
        }

        Partie partie;

        try {
            File file = new File(CHEMIN_SAUVEGARDES + nomSauvegarde);
            if (!file.exists()) {
                // Essayer de charger le fichier depuis un chemin absolu
                file = new File(nomSauvegarde);
            }

            if (!file.exists()) {
                System.out.println("Fichier non trouvé");
                return null;
            }

            FileInputStream fi = new FileInputStream(file);
            ObjectInputStream oi = new ObjectInputStream(fi);

            joueurs = (String[]) oi.readObject();
            difficulte = (Menu.DIFFICULTE) oi.readObject();
            nbPions = (int) oi.readObject();
            nbCouleurs = (int) oi.readObject();
            nbTentatives = (int) oi.readObject();

            scores = (HashMap<String, Integer>) oi.readObject();
            partie = (Partie) oi.readObject();

            oi.close();
            fi.close();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Erreur lors du chargement de la sauvegarde");
            e.printStackTrace();
            return null;
        }

        System.out.println("Partie chargée");
        System.out.println(scores);
        return partie;
    }

    /**
     * Fonction principale
     */
    public static void main(String[] args) {
        new Jeu().jouer();
    }
}
