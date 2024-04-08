import java.util.EnumMap;

public enum Couleur {
    ROUGE,
    VERT,
    BLEU,
    JAUNE,
    NOIR,
    BLANC;


    private static EnumMap<Couleur, String> ansiMap = new EnumMap<>(Couleur.class);
    private static final String ANSI_RESET = "\u001B[0m";

    static {
        ansiMap.put(ROUGE, "\u001B[31m");
        ansiMap.put(VERT, "\u001B[32m");
        ansiMap.put(BLEU, "\u001B[34m");
        ansiMap.put(JAUNE, "\u001B[33m");
        ansiMap.put(NOIR, "\u001B[30m");
        ansiMap.put(BLANC, "\u001B[37m");
    }

    // Affichage avec les couleurs ANSI
    // https://en.wikipedia.org/wiki/ANSI_escape_code
    @Override
    public String toString() {
        return getAnsiString() + this + getResetAnsiString();
    }

    public String getAnsiString() {
        return ansiMap.get(this);
    }

    public String getResetAnsiString() {
        return ANSI_RESET;
    }

}
