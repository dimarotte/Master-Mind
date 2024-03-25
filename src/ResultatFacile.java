public class ResultatFacile implements Resultat{
    public enum RESULTAT_PION {
        BIEN_PLACE,
        MAL_PLACE,
        NON_PLACE
    }
    
    private RESULTAT_PION[] resultats;

    public ResultatFacile(RESULTAT_PION[] resultats) {
        this.resultats = resultats;
    }

    public void afficherResultat() {
        for (RESULTAT_PION resultat : resultats) {
            switch (resultat) {
                case BIEN_PLACE:
                    System.out.print("B");
                    break;
                case MAL_PLACE:
                    System.out.print("M");
                    break;
                case NON_PLACE:
                    System.out.print(".");
                    break;
            }
        }
        System.out.println();
    }
}
