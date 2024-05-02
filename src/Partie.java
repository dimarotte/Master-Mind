import java.util.HashMap;

import static java.util.Objects.requireNonNull;



public class Partie {

    private CombinaisonSecrete combinaisonSecrete;
    private Menu.DIFFICULTE difficulte;
    private String[] joueurs;
    private int nbPions;
    private int nbCouleurs;
    private int nbTentatives;


    public Partie(String[] joueurs, Menu.DIFFICULTE difficulte, int nbPions, int nbCouleurs, int nbTentatives) {
        this.difficulte = requireNonNull(difficulte);
        this.joueurs = joueurs;
        this.nbPions = nbPions;
        this.nbCouleurs = nbCouleurs;
        this.nbTentatives = nbTentatives;

        combinaisonSecrete = new CombinaisonSecrete(nbPions, nbCouleurs);
    }

    public HashMap<String, Integer> jouer() {
        HashMap<String, Integer> scores = new HashMap<>();
        for (String joueur : joueurs) {
            Plateau plateau = new Plateau(difficulte, combinaisonSecrete);


            while (plateau.getNbTentatives() < nbTentatives && !plateau.estGagne()) {
                Menu.resetTerminal();
                if (joueurs.length > 1) {
                    System.out.println("C'est au tour de " + joueur);
                }
                System.out.println("Il vous reste " + (nbTentatives - plateau.getNbTentatives()) + " tentatives"); // TODO : refactor
                plateau.afficherPlateau();


                Couleur[] combinaison = Menu.choisirCombinaison(nbCouleurs, nbPions);
                if (combinaison == null) {
                    System.out.println("La solutions était : " + plateau.solution());
                    scores.put(joueur, 0);
                    try {
                        Thread.sleep(3000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    return scores;
                }
                plateau.ajouterCombinaisonJoueur(new CombinaisonJoueur(combinaison));
            }

            // TODO : move to Menu or Gui class
            if (plateau.estGagne()) {
                System.out.println("Felicitations, vous avez trouvé la solution !");
            } else {
                System.out.println("Dommage la solutions était : " + plateau.solution());
            }
            System.out.println("Vous gagnez " + plateau.getScore() + " points");

            scores.put(joueur, plateau.getScore());
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        return scores;
    }
}