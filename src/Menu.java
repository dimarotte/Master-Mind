public class Menu {

    public static enum DIFFICULTE {
        FACILE,
        DIFFICILE;
    }

    public static enum MODE_JEU {
        SOLO,
        MULTI;
    }

    public static int NB_PIONS_MIN = AbstractCombinaison.NB_PIONS_MIN;
    public static int NB_PIONS_MAX = AbstractCombinaison.NB_PIONS_MAX;

    public static int NB_COULEURS_MIN = 6;
    public static int NB_COULEURS_MAX = 8;

    public static int NB_TENTATIVES_MAX = 10;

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

    public static DIFFICULTE menuDifficulte() {
        System.out.println("Choisissez la difficulté :");
        System.out.println("1 - Facile");
        System.out.println("2 - Difficile");
        int choix = saisirEntier(1, 2);
        return choix == 1 ? DIFFICULTE.FACILE : DIFFICULTE.DIFFICILE;
    }

    public static MODE_JEU menuModeJeu() {
        System.out.println("Choisissez le mode de jeu :");
        System.out.println("1 - Solo");
        System.out.println("2 - Multijoueur");
        int choix = saisirEntier(1, 2);
        return choix == 1 ? MODE_JEU.SOLO : MODE_JEU.MULTI;
    }

    public static int menuNbPions() {
        System.out.println("Choisissez le nombre de pions :");
        System.out.println("4 - 4 pions");
        System.out.println("5 - 5 pions");
        System.out.println("6 - 6 pions");
        System.out.println("7 - 7 pions");
        System.out.println("8 - 8 pions");
        return saisirEntier(NB_PIONS_MIN, NB_PIONS_MAX);
    }

    public static int menuNbCouleurs() {
        System.out.println("Choisissez le nombre de couleurs :");
        System.out.println("6 - 6 couleurs");
        System.out.println("7 - 7 couleurs");
        System.out.println("8 - 8 couleurs");
        return saisirEntier(NB_COULEURS_MIN, NB_COULEURS_MAX);
    }

    public static int menuNbTentatives() {
        System.out.println("Choisissez le nombre de tentatives :");
        return saisirEntier(1, NB_TENTATIVES_MAX);
    }

    public static int afficherMenu() {
        System.out.println("Bienvenue dans le jeu Mastermind !");
        System.out.println("====================================");
        System.out.println("1 - Jouer");
        System.out.println("2 - Règles du jeu");
        System.out.println("3 - Quitter");

        int choix = saisirEntier(1, 3);
        return choix;
    }

}
