// exception combinaison pleine
class CombinaisonPleineException extends RuntimeException {
    public CombinaisonPleineException() {
        super("La combinaison est déjà pleine");
    }
}


public abstract class AbstractCombinaison {
    protected static int NB_PION;
    public static final int NB_PIONS_MIN = 4;
    public static final int NB_PIONS_MAX = 5;

    protected Pion[] pions;

    public AbstractCombinaison() {
        pions = new Pion[NB_PION];
    }

    private static void verifierLongueur(int longueur) {
        if (longueur <NB_PIONS_MIN || longueur > NB_PIONS_MAX) {
            throw new IllegalArgumentException("La longueur doit être comprise entre " + NB_PIONS_MIN + " et " + NB_PIONS_MAX);
        }
    }

    public static void setDefaultNbPion(int nbPion) {
        verifierLongueur(nbPion);
        NB_PION = nbPion;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Pion pion : pions) {
            sb.append(pion).append(" ");
        }
        return sb.toString();
    }

}
