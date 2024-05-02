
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
            } else if (contientPion(combinaisonJoueur,i)) {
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
            } else if (contientPion(combinaisonJoueur,i)) {
                resultats[i] = ResultatFacile.RESULTAT_PION.MAL_PLACE;
            } else {
                resultats[i] = ResultatFacile.RESULTAT_PION.NON_PLACE;
            }
        }
        return new ResultatFacile(resultats);
    }

    public Resultat comparer(CombinaisonJoueur combinaisonJoueur, Menu.DIFFICULTE difficulte) {
        if (difficulte == Menu.DIFFICULTE.FACILE) {
            return comparerFacile(combinaisonJoueur);
        }
        else {
            return comparerDifficile(combinaisonJoueur);
        }
    }

    // public boolean contientPion(Pion pion) {
    //     for (Pion p : pions) {
    //         if (p != null && p.equals(pion)) {
    //             return true;
    //         }
    //     }
    //     return false;
    // }

    public boolean contientPion(CombinaisonJoueur combinaisonJoueur, int index) {
        for (int i = 0; i < pions.length; i++) {
            if (pions[i] != null && pions[i].equals(combinaisonJoueur.getPion(index)) && !pions[i].equals(combinaisonJoueur.getPion(i)) ) {
                for (int j = 0; j < index; j++) {
                    if(combinaisonJoueur.getPion(index).getCouleur() == combinaisonJoueur.getPion(j).getCouleur() && contientPion(combinaisonJoueur, j)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }
}