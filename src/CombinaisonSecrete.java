import static java.util.Objects.requireNonNull;

public class CombinaisonSecrete extends AbstractCombinaison {

    public CombinaisonSecrete(int longueur, int nbCouleurs) {
        super(longueur);
        for (int i = 0; i < pions.length; i++) {
            pions[i] = Pion.aleatoire(nbCouleurs);
        }
    }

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

    public Resultat comparer(CombinaisonJoueur combinaisonJoueur, Menu.DIFFICULTE difficulte) {
        requireNonNull(combinaisonJoueur);
        if (difficulte == Menu.DIFFICULTE.FACILE) {
            return comparerFacile(combinaisonJoueur);
        } else {
            return comparerDifficile(combinaisonJoueur);
        }
    }

    public boolean contientPion(CombinaisonJoueur combinaisonJoueur, int index) {
        for (int i = 0; i < pions.length; i++) {
            if (getPion(i) != null && getPion(i).equals(combinaisonJoueur.getPion(index)) && !getPion(i).equals(combinaisonJoueur.getPion(i))) { // On vérifie que ce pion n'est pas deja bien placé
                int nbrApparu = 0;
                for (int j = 0; j < index; j++) { // On parcourt les pions déjà comparés
                    if (combinaisonJoueur.getPion(index).getCouleur() == combinaisonJoueur.getPion(j).getCouleur() && contientPion(combinaisonJoueur, j)) {
                        nbrApparu++; // On compte le nombre de fois que le pion est apparu avant
                        if (nbrApparu >= nbrApparition(combinaisonJoueur.getPion(index))) {
                            return false;  // Si le nombre d'apparition du pion est atteint, on ne le compte pas
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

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