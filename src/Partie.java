import java.io.Serializable;
import java.util.HashMap;

import static java.util.Objects.requireNonNull;

/**
 * Cette classe contient les méthodes pour jouer une partie.
 */
public class Partie implements Serializable {

    private final String[] joueurs;
    private final Menu.DIFFICULTE difficulte;
    private final int nbPions;
    private final int nbCouleurs;
    private final int nbTentatives;

    private final CombinaisonSecrete combinaisonSecrete;
    private final HashMap<String, Integer> scores;
    private final HashMap<String, Plateau> plateaux;

    /**
     * Enumération des différents états d'une partie.
     */
    public enum Status {
        TERMINEE, QUITTEE, DEMANDE_SAUVEGARDE
    }

    /**
     * Constructeur de la classe Partie.
     *
     * @param joueurs      Les joueurs de la partie
     * @param difficulte   La difficulté de la partie
     * @param nbPions      Le nombre de pions de la combinaison
     * @param nbCouleurs   Le nombre de couleurs de la combinaison
     * @param nbTentatives Le nombre de tentatives maximum
     */
    public Partie(String[] joueurs, Menu.DIFFICULTE difficulte, int nbPions, int nbCouleurs, int nbTentatives) {
        this.difficulte = requireNonNull(difficulte);
        this.joueurs = requireNonNull(joueurs);
        this.nbPions = nbPions;
        this.nbCouleurs = nbCouleurs;
        this.nbTentatives = nbTentatives;

        this.combinaisonSecrete = new CombinaisonSecrete(nbPions, nbCouleurs);
        this.scores = new HashMap<>();
        this.plateaux = new HashMap<>();
    }

    /**
     * Méthode pour jouer une partie.
     *
     * @return L'état de la partie
     */
    public Status jouer() {
        for (String joueur : joueurs) {
            Plateau plateau;
            if (plateaux.containsKey(joueur)) {
                // Le joueur a déjà joué
                plateau = plateaux.get(joueur);
                if (plateau.estGagne()) {
                    System.out.println(joueur + " a déjà gagné");
                    continue;
                }
            } else {
                // Le joueur n'a pas encore joué
                plateau = new Plateau(difficulte, combinaisonSecrete);
                plateaux.put(joueur, plateau);
            }

            while (plateau.getNbTentatives() < nbTentatives && !plateau.estGagne()) {
                Menu.resetTerminal();
                if (joueurs.length > 1) {
                    System.out.println("C'est au tour de " + joueur);
                }
                System.out.println("Il vous reste " + (nbTentatives - plateau.getNbTentatives()) + " tentatives"); // TODO : refactor
                plateau.afficherPlateau();

                RetourChoisirCombinaison retour = Menu.choisirCombinaison(nbCouleurs, nbPions);
                if (retour.isQuitter()) {
                    return Status.QUITTEE;
                } else if (retour.isSauvegarder()) {
                    return Status.DEMANDE_SAUVEGARDE;
                }

                plateau.ajouterCombinaisonJoueur(retour.getCombinaisonJoueur());
            }

            // TODO : move to Menu or Gui class
            if (plateau.estGagne()) {
                System.out.println("Felicitations, vous avez trouvé la solution !");
            } else {
                System.out.println("Dommage la solutions était : " + plateau.solution());
            }
            System.out.println("Vous gagnez " + plateau.getScore(nbTentatives) + " points");

            scores.put(joueur, plateau.getScore(nbTentatives));
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        return Status.TERMINEE;
    }

    /**
     * Méthode pour récupérer les scores des joueurs.
     *
     * @return Les scores des joueurs
     */
    public HashMap<String, Integer> getScores() {
        return scores;
    }
}