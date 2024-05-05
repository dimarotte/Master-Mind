import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Classe Menu
 * <p>
 * Cette classe contient les méthodes pour afficher les menus et récupérer les
 * choix de l'utilisateur.
 * <p>
 * Elle contient également les constantes pour les paramètres de jeu.
 */
public class Menu {

    public enum DIFFICULTE {
        FACILE, DIFFICILE;
    }

    public static int NB_PIONS_MIN = AbstractCombinaison.NB_PIONS_MIN;
    public static int NB_PIONS_MAX = AbstractCombinaison.NB_PIONS_MAX;

    public static int NB_COULEURS_MIN = 6;
    public static int NB_COULEURS_MAX = Couleur.values().length;

    public static int NB_TENTATIVES_MAX_MIN = 1;
    public static int NB_TENTATIVES_MAX_MAX = 20;

    /**
     * Affiche un menu pour choisir un entier entre min et max.
     *
     * @param min La valeur minimale
     * @param max La valeur maximale
     * @return L'entier choisi par l'utilisateur
     */
    private static int saisirEntier(int min, int max) {
        int choix = -1;
        while (choix < min || choix > max) {
            System.out.print("Votre choix : ");
            String raw = System.console().readLine();
            try {
                choix = Integer.parseInt(raw);
            } catch (NumberFormatException e) {
                System.out.println("Veuillez saisir un nombre entier.");
            }
        }
        return choix;
    }

    /**
     * Affiche un menu pour choisir une chaîne non vide.
     *
     * @return La chaîne saisie par l'utilisateur
     */
    public static String saisirChaineNonVide() {
        String chaine = "";
        while (chaine.isEmpty()) {
            chaine = System.console().readLine();
        }
        return chaine;
    }

    /**
     * Réinitialise le terminal
     */
    public static void resetTerminal() {
        System.out.println("\n\n\n");
        System.out.print("\033[H\033[2J");
    }

    public static DIFFICULTE menuDifficulte() {
        System.out.println("Choisissez la difficulté :");
        System.out.println("1 - Facile");
        System.out.println("2 - Difficile");
        int choix = saisirEntier(1, 2);
        return choix == 1 ? DIFFICULTE.FACILE : DIFFICULTE.DIFFICILE;
    }

    public static int menuNbPions() {
        System.out.println("Choisissez le nombre de pions :");
        for (int i = NB_PIONS_MIN; i <= NB_PIONS_MAX; i++) {
            System.out.println(i + " - " + i + " pions");
        }
        return saisirEntier(NB_PIONS_MIN, NB_PIONS_MAX);
    }

    public static int menuNbCouleurs() {
        System.out.println("Choisissez le nombre de couleurs :");
        for (int i = NB_COULEURS_MIN; i <= NB_COULEURS_MAX; i++) {
            System.out.println(i + " - " + i + " couleurs");
        }
        return saisirEntier(NB_COULEURS_MIN, NB_COULEURS_MAX);
    }

    public static int menuNbTentatives() {
        System.out.println("Choisissez le nombre de tentatives maximum :");
        return saisirEntier(NB_TENTATIVES_MAX_MIN, NB_TENTATIVES_MAX_MAX);
    }

    public static int afficherMenu() {
        System.out.println("================ Mastermind ====================");
        System.out.println("1 - Jouer");
        System.out.println("2 - Charger une partie");
        System.out.println("3 - Sauvegarder la partie actuelle");
        System.out.println("4 - Paramètres de jeu");
        System.out.println("5 - Quitter");

        int choix = saisirEntier(1, 5);
        return choix;
    }

    public static void afficherScore(HashMap<String, Integer> scores) {

        if (scores.isEmpty()) {
            return;
        }

        Menu.resetTerminal();
        System.out.println("================ Score =========================");
        for (String joueur : scores.keySet()) {
            System.out.println(joueur + " : " + scores.get(joueur) + " points");
        }
    }

    public static String[] menuNomsJoueurs() {

        List<String> nomsJoueurs = new ArrayList<>();

        System.out.print("Entrez le nom du premier joueur : ");
        String joueur1 = saisirChaineNonVide();
        nomsJoueurs.add(joueur1);

        while (true) {
            System.out.print("Entrez le nom du " + (nomsJoueurs.size() + 1) + "e joueur (ou appuyez sur Entrée pour terminer) : ");
            String nomJoueur = System.console().readLine();
            if (nomJoueur.isEmpty()) {
                break;
            }
            nomsJoueurs.add(nomJoueur);
        }

        return nomsJoueurs.toArray(new String[0]);
    }

    public static RetourChoisirCombinaison choisirCombinaison(int nbCouleurs, int nbPions) {
        for (int i = 0; i < nbCouleurs; i++) {
            System.out.println(Couleur.values()[i].getShortRepresentation() + " - " + Couleur.values()[i].getAnsiString() + Couleur.values()[i].getNom() + Couleur.values()[i].getResetAnsiString());
        }

        System.out.println("S : Sauvegarder la partie");
        System.out.println("Q : Quitter la partie");

        // TODO : Améliorer l'affichage en faisant 2/3 colonnes

        System.out.print("Choisissez " + nbPions + " couleurs : ");

        String choix;
        while (true) {
            choix = System.console().readLine().toUpperCase();
            if (choix.equals("Q")) {
                return new RetourChoisirCombinaison(RetourChoisirCombinaison.Choix.QUITTER);
            } else if (choix.equals("S")) {
                return new RetourChoisirCombinaison(RetourChoisirCombinaison.Choix.SAUVEGARDER);
            } else if (choix.length() != nbPions) {
                System.out.println("Veuillez saisir " + nbPions + " couleurs.");
                System.out.print("Choisissez " + nbPions + " couleurs : ");
            } else if (!couleursValide(choix, nbCouleurs)) {
                System.out.println("Couleur non valide");
                System.out.print("Choisissez " + nbPions + " couleurs : ");
            } else {
                break;
            }
        }

        Couleur[] couleurs = new Couleur[nbPions];
        for (int i = 0; i < nbPions; i++) {
            couleurs[i] = Couleur.fromShortRepresentation(String.valueOf(choix.charAt(i)));
        }

        return new RetourChoisirCombinaison(couleurs);
    }

    private static boolean couleursValide(String combinaisonLettre, int nbCouleurs) {
        for (int i = 0; i < combinaisonLettre.length(); i++) {
            Couleur couleur = Couleur.fromShortRepresentation(String.valueOf(combinaisonLettre.charAt(i)));
            if (couleur == null || couleur.ordinal() >= nbCouleurs) {
                return false;
            }
        }
        return true;
    }
}

/**
 * Cette classe est utilisée pour retourner le choix de l'utilisateur lorsqu'il
 * doit choisir une combinaison.
 *
 * Elle peut contenir un choix de combinaison, ou indiquer que l'utilisateur veut
 * quitter ou sauvegarder la partie.
 */
class RetourChoisirCombinaison {
    Choix choix;
    CombinaisonJoueur combinaisonJoueur;

    enum Choix {
        QUITTER, SAUVEGARDER, COULEURS;
    }

    public RetourChoisirCombinaison(Choix choix) {
        this.choix = choix;
        this.combinaisonJoueur = null;
    }

    public RetourChoisirCombinaison(Couleur[] couleurs) {
        this.choix = Choix.COULEURS;
        this.combinaisonJoueur = new CombinaisonJoueur(couleurs);
    }

    public CombinaisonJoueur getCombinaisonJoueur() {
        return combinaisonJoueur;
    }

    public boolean isQuitter() {
        return choix == Choix.QUITTER;
    }

    public boolean isSauvegarder() {
        return choix == Choix.SAUVEGARDER;
    }
}
