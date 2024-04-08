// exception combinaison pleine
// impossible d'ajouter un nouveau pion
class CombinaisonPleineException extends RuntimeException {
    public CombinaisonPleineException(String message) {
        super(message);
    }

    public CombinaisonPleineException() {
        super("Impossible d'ajouter un nouveau pion");
    }
}

class positionCombinaisonException extends RuntimeException {
    public positionCombinaisonException(String message) {
        super(message);
    }

    public positionCombinaisonException() {
        super("La position doit être compris entre 0 et " + (AbstractCombinaison.getDefaultNbPion() - 1));
    }
}


public abstract class AbstractCombinaison {
    private static int NB_PION; //TODO : changer en private en passant par un getter
    
    public static final int NB_PIONS_MIN = 4;
    public static final int NB_PIONS_MAX = 5;

    protected Pion[] pions;

    /**
     * La classe AbstractCombinaison représente une combinaison abstraite de pions.
     * Elle sert de classe de base pour les types spécifiques de combinaisons.
     */
    public AbstractCombinaison() {
        pions = new Pion[NB_PION];
    }
    
    /**
     * Verifies the length of the combination.
     *
     * @param longueur the length of the combination
     * @throws IllegalArgumentException if the length is not within the valid range
     */
    private static void verifierLongueur(int longueur) {
        if (longueur <NB_PIONS_MIN || longueur > NB_PIONS_MAX) {
            throw new IllegalArgumentException("La longueur doit être comprise entre " + NB_PIONS_MIN + " et " + NB_PIONS_MAX);
        }
    }

    public static void setDefaultNbPion(int nbPion) {
        verifierLongueur(nbPion);
        NB_PION = nbPion;
    }

    public static int getDefaultNbPion() {
        return NB_PION;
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
