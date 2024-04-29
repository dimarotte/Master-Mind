import java.util.Arrays;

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
    private static int NB_PION = 4;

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
        if (longueur < NB_PIONS_MIN || longueur > NB_PIONS_MAX) {
            throw new IllegalArgumentException(
                    "La longueur doit être comprise entre " + NB_PIONS_MIN + " et " + NB_PIONS_MAX);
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

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + Arrays.hashCode(pions);
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (!(obj instanceof AbstractCombinaison))
            return false;
        AbstractCombinaison other = (AbstractCombinaison) obj;
        if (!Arrays.equals(pions, other.pions))
            return false;
        return true;
    }

    public String afficher() {
        String separteur = "  ";
        // pas de séparateur après le dernier élément
        StringBuilder sb = new StringBuilder();
        for(Pion p : pions) {
            sb.append(p.afficher());
            sb.append(separteur);
        }
        
        return sb.toString();

    }
}
