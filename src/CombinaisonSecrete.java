import static java.util.Objects.requireNonNull;

/**
 * Classe représentant la combinaison secrète
 */
public class CombinaisonSecrete extends AbstractCombinaison {

    /**
     * Constructeur de la combinaison secrète
     *
     * @param longueur   la longueur de la combinaison
     * @param nbCouleurs le nombre de couleurs possibles
     */
    public CombinaisonSecrete(int longueur, int nbCouleurs) {
        super(longueur);
        for (int i = 0; i < pions.length; i++) {
            pions[i] = Pion.aleatoire(nbCouleurs);
        }
    }

    /**
     * Compare la combinaison du joueur avec la combinaison secrète
     * et renvoie le résultat de la comparaison
     *
     * @param combinaisonJoueur la combinaison du joueur à comparer avec la combinaison secrète
     * @return le résultat de la comparaison
     */
    private ResultatDifficile comparerDifficile(CombinaisonJoueur combinaisonJoueur) {
        int nbBienPlace = 0;
        int nbMalPlace = 0;
        for (int i = 0; i < pions.length; i++) {
            if (pions[i].equals(combinaisonJoueur.getPion(i))) {
                nbBienPlace++;
            } else if (contientPion(combinaisonJoueur, i)) {
                nbMalPlace++;
            }
        }
        return new ResultatDifficile(nbBienPlace, nbMalPlace);
    }

    /**
     * Compare la combinaison du joueur avec la combinaison secrète
     * et renvoie le résultat de la comparaison
     *
     * @param combinaisonJoueur la combinaison du joueur à comparer avec la combinaison secrète
     * @return le résultat de la comparaison
     */
    private ResultatFacile comparerFacile(CombinaisonJoueur combinaisonJoueur) {
        ResultatFacile.RESULTAT_PION[] resultats = new ResultatFacile.RESULTAT_PION[pions.length];
        for (int i = 0; i < pions.length; i++) {
            if (pions[i].equals(combinaisonJoueur.getPion(i))) {
                resultats[i] = ResultatFacile.RESULTAT_PION.BIEN_PLACE;
            } else if (contientPion(combinaisonJoueur, i)) {
                resultats[i] = ResultatFacile.RESULTAT_PION.MAL_PLACE;
            } else {
                resultats[i] = ResultatFacile.RESULTAT_PION.NON_PLACE;
            }
        }
        return new ResultatFacile(resultats);
    }

    /**
     * Compare la combinaison du joueur avec la combinaison secrète
     * et renvoie le résultat de la comparaison
     * en fonction de la difficulté de la partie
     *
     * @param combinaisonJoueur la combinaison du joueur à comparer avec la combinaison secrète
     * @param difficulte        la difficulté de la partie
     * @return le résultat de la comparaison
     */
    public Resultat comparer(CombinaisonJoueur combinaisonJoueur, Menu.DIFFICULTE difficulte) {
        requireNonNull(combinaisonJoueur);
        if (difficulte == Menu.DIFFICULTE.FACILE) {
            return comparerFacile(combinaisonJoueur);
        } else {
            return comparerDifficile(combinaisonJoueur);
        }
    }

    /**
     * Vérifie si la combinaison du joueur contient le pion à l'index donné
     * en tenant compte des pions déjà bien placés
     *
     * @param combinaisonJoueur la combinaison du joueur
     * @param index             l'index du pion à vérifier
     * @return true si la combinaison contient le pion à l'index donné, false sinon
     */
    public boolean contientPion(CombinaisonJoueur combinaisonJoueur, int index) {
        for (int i = 0; i < pions.length; i++) {
            if (getPion(i) != null && getPion(i).equals(combinaisonJoueur.getPion(index)) && !getPion(i).equals(combinaisonJoueur.getPion(i))) { // On vérifie que ce pion n'est pas deja bien placé
                int nbrApparu = 0;
                for (int j = 0; j < index; j++) { // On parcourt les pions déjà comparés
                    if (combinaisonJoueur.getPion(index).getCouleur() == combinaisonJoueur.getPion(j).getCouleur() && contientPion(combinaisonJoueur, j)) {
                        nbrApparu++; // On compte le nombre de fois que le pion est apparu avant
                        if (nbrApparu >= nbrApparition(combinaisonJoueur.getPion(index))) {
                            return false;  // Si le nombre d'apparitions du pion est atteint, on ne le compte pas
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    /**
     * Renvoie le nombre d'apparitions d'un pion dans la combinaison
     *
     * @param pion le pion à compter
     * @return le nombre d'apparitions du pion
     */
    public int nbrApparition(Pion pion) {
        int nbrApparition = 0;
        for (Pion p : pions) {
            if (p.equals(pion)) {
                nbrApparition++;
            }
        }
        return nbrApparition;
    }
}