public class Main {

    public static void main(String[] args) {

        // Affichage des regles du jeu
        System.out.println("\033[1mBienvenue dans le jeu Mastermind !\033[0m ✨");
        System.out.println("Le but du jeu est de \033[1mtrouver la combinaison secrète\033[0m de couleurs. 🎯");
        System.out.println("\nLe jeu se joue en deux étapes : ");
        System.out.println("  \033[1;34m1.\033[0m L'ordinateur choisit une combinaison secrète de couleurs. 🔒");
        System.out.println("  \033[1;34m2.\033[0m Le joueur propose une combinaison de couleurs. 🎨");
        System.out.println(
                "L'ordinateur indique pour chaque pion de la combinaison proposée par le joueur s'il est bien placé, mal placé ou non placé. 🔎");
        System.out.println("Le joueur a droit à \033[1m12 essais\033[0m pour trouver la combinaison secrète.");

        System.out.println("\nPour choisir les couleurs, utilisez les lettres suivantes : ");
        System.out.print("\033[1;31mR\033[0m pour ROUGE");
        System.out.println("   \033[1;32mV\033[0m pour VERT");
        System.out.print("\033[1;34mB\033[0m pour BLEU");
        System.out.println("    \033[1;33mJ\033[0m pour JAUNE");
        System.out.print("\033[1;30mN\033[0m pour NOIR");
        System.out.println("    \033[1;37mL\033[0m pour BLANC");

        // Initialisation du jeu

        AbstractCombinaison.setDefaultNbPion(4);
        CombinaisonJoueur combinaisonJoueur = new CombinaisonJoueur();
        combinaisonJoueur.ajouterPion(new Pion(Couleur.BLEU));
        combinaisonJoueur.ajouterPion(new Pion(Couleur.JAUNE));
        combinaisonJoueur.ajouterPion(new Pion(Couleur.ROUGE));
        combinaisonJoueur.ajouterPion(new Pion(Couleur.VERT));

        // reset terminal
        System.out.print("\033[H\033[2J");

        String asciiVert = "\033[1;32m";
        String asciiOrange = "\033[1;33m";
        String asciiRouge = "\033[1;31m";
        String asciiReset = "\033[0m";

        String r1 = asciiOrange + "≈" + " " + asciiReset + " " + asciiOrange + "≈" + " " + asciiReset + " "
                + asciiOrange + "≈" + " " + asciiReset + " " + asciiVert + "✔" + asciiReset;
        String r2 = asciiOrange + "≈" + " " + asciiReset + " " + asciiRouge + "✘" + " " + asciiReset + " " + asciiRouge
                + "✘" + " " + asciiReset + " " + asciiOrange + "≈" + asciiReset;

        System.out.println("╭─ Tentatives ───┬─ Résultats ──╮");
        String s = combinaisonJoueur.afficher();
        System.out.println("│ 1  " + s + "  │  " + r1 + "  │");
        System.out.println("│ 2  " + s + "  │  " + r2 + "  │");
        System.out.println("│ 3  " + s + "  │  " + r1 + "  │");
        System.out.println("│ 4  " + s + "  │  " + r2 + "  │");
        System.out.println("│ 5  " + s + "  │  " + r1 + "  │");
        System.out.println("│ 6  " + s + "  │  " + r2 + "  │");
        System.out.println("╰────────────────┴──────────────╯");

        System.out.println("A vous de jouer:");
        System.out.print("\033[1;31mR\033[0m pour ROUGE");
        System.out.print("   \033[1;32mV\033[0m pour VERT");
        System.out.println("   \033[1;34mB\033[0m pour BLEU");
        System.out.print("\033[1;33mJ\033[0m pour JAUNE");
        System.out.print("   \033[1;30mN\033[0m pour NOIR");
        System.out.println("   \033[1;37mL\033[0m pour BLANC");

        System.out.print("Entrez votre combinaison (par exemple: RVBJ)>");
        String combi = System.console().readLine();
        System.out.println("Vous avez entré: " + combi);
    }
}