
public class CombinaisonSecrete extends AbstractCombinaison {

    public CombinaisonSecrete() {
        super();
        for (int i = 0; i < pions.length; i++) {
            pions[i] = Pion.random();
        }
    }

    public ResultatDifficile comparerDifficile(CombinaisonJoueur combinaisonJoueur) {
        int nbBienPlace = 0;
        int nbMalPlace = 0;
        for (int i = 0; i < pions.length; i++) {
            if (pions[i].equals(combinaisonJoueur.getPion(i))) {
                nbBienPlace++;
            } else if (combinaisonJoueur.contientPion(pions[i])) {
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
            } else if (combinaisonJoueur.contientPion(pions[i])) {
                resultats[i] = ResultatFacile.RESULTAT_PION.MAL_PLACE;
            } else {
                resultats[i] = ResultatFacile.RESULTAT_PION.NON_PLACE;
            }
        }
        return new ResultatFacile(resultats);
    }
}