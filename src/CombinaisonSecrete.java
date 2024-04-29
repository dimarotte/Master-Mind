
public class CombinaisonSecrete extends AbstractCombinaison {

    public CombinaisonSecrete() {
        super();
        for (int i = 0; i < pions.length; i++) {
            pions[i] = Pion.aleatoire();
        }
    }

    public ResultatDifficile comparerDifficile(CombinaisonJoueur combinaisonJoueur) {
        int nbBienPlace = 0;
        int nbMalPlace = 0;
        for (int i = 0; i < pions.length; i++) {
            if (pions[i].equals(combinaisonJoueur.getPion(i))) {
                nbBienPlace++;
            } else if (contientPion(combinaisonJoueur.getPion(i))) {
                nbMalPlace++;
            }
        }
        return new ResultatDifficile(nbBienPlace, nbMalPlace);
    }

    public ResultatFacile comparerFacile(CombinaisonJoueur combinaisonJoueur) {
        ResultatFacile.RESULTAT_PION[] resultats = new ResultatFacile.RESULTAT_PION[pions.length];
        for (int i = 0; i < pions.length; i++) {
            if (pions[i].equals(combinaisonJoueur.getPion(i))) {
                resultats[i] = ResultatFacile.RESULTAT_PION.BIEN_PLACE;
            } else if (contientPion(combinaisonJoueur.getPion(i))) {
                resultats[i] = ResultatFacile.RESULTAT_PION.MAL_PLACE;
            } else {
                resultats[i] = ResultatFacile.RESULTAT_PION.NON_PLACE;
            }
        }
        return new ResultatFacile(resultats);
    }

    public boolean contientPion(Pion pion) {
        for (Pion p : pions) {
            if (p != null && p.equals(pion)) {
                return true;
            }
        }
        return false;
    }
}