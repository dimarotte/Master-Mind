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

        resetTerminal();


        // Initialisation du jeu

        // Demander la difficulté
        Menu.DIFFICULTE difficulte = Menu.menuDifficulte();
        Menu.MODE_JEU menuModeJeu = Menu.menuModeJeu();
        int nbTentatives = Menu.menuNbTentatives();

        AbstractCombinaison.setDefaultNbPion(Menu.menuNbPions());
        Plateau plateau = new Plateau(difficulte);

        int tentativesEffectue = 0;
        boolean estGagne = false;
        while (tentativesEffectue < nbTentatives && !estGagne) {
            resetTerminal();

            plateau.afficherPlateau();
            System.out.println("Il vous reste " + Integer.toString(nbTentatives-tentativesEffectue) + " tentatives");
            System.out.println("A vous de jouer:");
            System.out.print("\033[1;31mR\033[0m pour ROUGE");
            System.out.print("   \033[1;32mV\033[0m pour VERT");
            System.out.println("   \033[1;34mB\033[0m pour BLEU");
            System.out.print("\033[1;33mJ\033[0m pour JAUNE");
            System.out.print("   \033[1;30mN\033[0m pour NOIR");
            System.out.println("   \033[1;37mL\033[0m pour BLANC");

            System.out.print("Entrez votre combinaison (par exemple: RVBJ)>");
            String combi = System.console().readLine();

            CombinaisonJoueur combinaisonJoueur2 = new CombinaisonJoueur();
            for (int i = 0; i < combi.length(); i++) {
                switch (combi.charAt(i)) {
                    case 'R':
                        combinaisonJoueur2.ajouterPion(new Pion(Couleur.ROUGE));
                        break;
                    case 'V':
                        combinaisonJoueur2.ajouterPion(new Pion(Couleur.VERT));
                        break;
                    case 'B':
                        combinaisonJoueur2.ajouterPion(new Pion(Couleur.BLEU));
                        break;
                    case 'J':
                        combinaisonJoueur2.ajouterPion(new Pion(Couleur.JAUNE));
                        break;
                    case 'N':
                        combinaisonJoueur2.ajouterPion(new Pion(Couleur.NOIR));
                        break;
                    case 'L':
                        combinaisonJoueur2.ajouterPion(new Pion(Couleur.BLANC));
                        break;
                    default:
                        System.out.println("Couleur non reconnue");
                        break;
                }
            }
            plateau.ajouterCombinaisonJoueur(combinaisonJoueur2);
            estGagne = plateau.estGagne();
            tentativesEffectue ++ ;
        }
        if (estGagne){
            System.out.println("Felicitations !");
        }
        else{
            System.out.println("Dommage la solutions était :" + plateau.solution());
        }
    }

    private static void resetTerminal(){
        System.out.println("\n\n\n");
        System.out.print("\033[H\033[2J");
    }

}