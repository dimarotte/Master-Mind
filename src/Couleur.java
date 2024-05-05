import java.util.EnumMap;

/**
 * Représente les couleurs possibles pour les pions
 */
public enum Couleur {
    ROUGE, VERT, BLEU, JAUNE, NOIR, BLANC, MAGENTA, CYAN;


    // Affichage avec les couleurs ANSI
    // https://en.wikipedia.org/wiki/ANSI_escape_code

    private static final EnumMap<Couleur, String> ansiMap = new EnumMap<>(Couleur.class);
    private static final String ANSI_RESET = "\u001B[0m";

    static {
        ansiMap.put(ROUGE, "\u001B[31m");
        ansiMap.put(VERT, "\u001B[32m");
        ansiMap.put(BLEU, "\u001B[34m");
        ansiMap.put(JAUNE, "\u001B[33m");
        ansiMap.put(NOIR, "\u001B[30m");
        ansiMap.put(BLANC, "\u001B[37m");
        ansiMap.put(MAGENTA, "\u001B[35m");
        ansiMap.put(CYAN, "\u001B[1;36m");
    }

    private static final EnumMap<Couleur, String> representationMap = new EnumMap<>(Couleur.class);

    static {
        representationMap.put(ROUGE, "R");
        representationMap.put(VERT, "V");
        representationMap.put(BLEU, "B");
        representationMap.put(JAUNE, "J");
        representationMap.put(NOIR, "N");
        representationMap.put(BLANC, "L");
        representationMap.put(MAGENTA, "M");
        representationMap.put(CYAN, "C");
    }

    private static final EnumMap<Couleur, String> representationNomMap = new EnumMap<>(Couleur.class);

    static {
        representationNomMap.put(ROUGE, "Rouge");
        representationNomMap.put(VERT, "Vert");
        representationNomMap.put(BLEU, "Bleu");
        representationNomMap.put(JAUNE, "Jaune");
        representationNomMap.put(NOIR, "Noir");
        representationNomMap.put(BLANC, "Blanc");
        representationNomMap.put(MAGENTA, "Magenta");
        representationNomMap.put(CYAN, "Cyan");
    }

    public String getAnsiString() {
        return ansiMap.get(this);
    }

    public String getResetAnsiString() {
        return ANSI_RESET;
    }

    public String getShortRepresentation() {
        return representationMap.get(this);
    }

    public String getNom() {
        return representationNomMap.get(this);
    }

    public static Couleur fromShortRepresentation(String shortRepresentation) {
        for (Couleur couleur : values()) {
            if (couleur.getShortRepresentation().equals(shortRepresentation)) {
                return couleur;
            }
        }
        return null;
    }
}
