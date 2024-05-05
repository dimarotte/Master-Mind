import java.io.Serializable;
import java.util.EnumMap;

/**
 * Cette classe représente le résultat d'une comparaison entre deux combinaisons de pions.
 * La difficulté est facile : on affiche un symbole pour chaque pion bien/mal/non placé.
 */
public class ResultatFacile implements Resultat, Serializable {

    private static final String stringSeparteur = "  ";

    public enum RESULTAT_PION {
        BIEN_PLACE, MAL_PLACE, NON_PLACE
    }

    private static final EnumMap<RESULTAT_PION, String> affichage = new EnumMap<>(RESULTAT_PION.class);

    static {
        affichage.put(RESULTAT_PION.BIEN_PLACE, "✔");
        affichage.put(RESULTAT_PION.MAL_PLACE, "≈");
        affichage.put(RESULTAT_PION.NON_PLACE, "✘");
    }

    private static final EnumMap<RESULTAT_PION, String> couleur = new EnumMap<>(RESULTAT_PION.class);

    static {
        couleur.put(RESULTAT_PION.BIEN_PLACE, "\033[1;32m");
        couleur.put(RESULTAT_PION.MAL_PLACE, "\033[1;33m");
        couleur.put(RESULTAT_PION.NON_PLACE, "\033[1;31m");
    }

    private static final String ANSI_RESET = "\u001B[0m"; //TODO : à mettre dans Couleur

    private final RESULTAT_PION[] resultats;

    public ResultatFacile(RESULTAT_PION[] resultats) {
        this.resultats = resultats;
    }

    public String afficher() {
        StringBuilder sb = new StringBuilder();
        for (RESULTAT_PION resultat : resultats) {
            sb.append(couleur.get(resultat));
            sb.append(affichage.get(resultat));
            sb.append(ANSI_RESET);
            sb.append(stringSeparteur);
        }
        // Supprimer le dernier séparateur
        sb.delete(sb.length() - stringSeparteur.length(), sb.length());
        return sb.toString();
    }

    public int longueurTexte() {
        return resultats.length * (stringSeparteur.length() + 1) - stringSeparteur.length();
    }
}
