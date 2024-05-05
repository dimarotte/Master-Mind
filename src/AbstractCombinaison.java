import java.io.Serializable;
import java.util.Arrays;

/**
 * Classe abstraite représentant une combinaison
 */
public abstract class AbstractCombinaison implements Serializable {
    public static final int NB_PIONS_MIN = 4;
    public static final int NB_PIONS_MAX = 5;

    protected Pion[] pions;

    /**
     * Constructeur
     *
     * @param longueur le nombre de pions de la combinaison
     */
    public AbstractCombinaison(int longueur) {
        verifierLongueur(longueur);
        pions = new Pion[longueur];
    }

    /**
     * Vérifie que la longueur est comprise entre NB_PIONS_MIN et NB_PIONS_MAX
     *
     * @param longueur la longueur à vérifier
     */
    private static void verifierLongueur(int longueur) {
        if (longueur < NB_PIONS_MIN || longueur > NB_PIONS_MAX) {
            throw new IllegalArgumentException(
                    "La longueur doit être comprise entre " + NB_PIONS_MIN + " et " + NB_PIONS_MAX);
        }
    }

    /**
     * Vérifie que la position est valide dans le tableau de pions
     *
     * @param position la position à vérifier
     */
    protected void verifierPosition(int position) {
        if (position < 0 || position >= pions.length) {
            throw new IllegalArgumentException("La position doit être comprise entre 0 et " + (pions.length - 1));
        }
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
        for (Pion p : pions) {
            sb.append(p.afficher());
            sb.append(separteur);
        }

        // Supprimer le dernier séparateur
        sb.delete(sb.length() - separteur.length(), sb.length());

        return sb.toString();

    }

    public Pion getPion(int position) {
        verifierPosition(position);
        return pions[position];
    }
}
