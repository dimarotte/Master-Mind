public class ResultatDifficile implements Resultat{
    private int nbBienPlace;
    private int nbMalPlace;

    public ResultatDifficile(int nbBienPlace, int nbMalPlace) {
        this.nbBienPlace = nbBienPlace;
        this.nbMalPlace = nbMalPlace;
    }

    public void afficherResultat() {
        System.out.println("Bien placés : " + nbBienPlace + " - Mal placés : " + nbMalPlace);
    }
}
