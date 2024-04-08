public enum Couleur {
    ROUGE,
    VERT,
    BLEU,
    JAUNE,
    NOIR,
    BLANC;

    


    // Affichage avec les couleurs ANSI
    // https://en.wikipedia.org/wiki/ANSI_escape_code
    @Override
    public String toString() {
        switch (this) {
            case ROUGE:
                return "\u001B[31m" + "ROUGE" + "\u001B[0m";
            case VERT:
                return "\u001B[32m" + "VERT" + "\u001B[0m";
            case BLEU:
                return "\u001B[34m" + "BLEU" + "\u001B[0m";
            case JAUNE:
                return "\u001B[33m" + "JAUNE" + "\u001B[0m";
            case NOIR:
                return "\u001B[30m" + "NOIR" + "\u001B[0m";
            case BLANC:
                return "\u001B[37m" + "BLANC" + "\u001B[0m";
            default:
                return "ERREUR";
        }
    }

    public String getAnsiString() {
        switch (this) {
            case ROUGE:
                return "\u001B[31m";
            case VERT:
                return "\u001B[32m";
            case BLEU:
                return "\u001B[34m";
            case JAUNE:
                return "\u001B[33m";
            case NOIR:
                return "\u001B[30m";
            case BLANC:
                return "\u001B[37m";
            default:
                throw new IllegalArgumentException("Couleur non gérée");
        }
    }

    public String getResetAnsiString() {
        return "\u001B[0m";
    }

}
