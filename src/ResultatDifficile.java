import java.io.Serializable;

public class ResultatDifficile implements Resultat, Serializable {
    private final int nbBienPlace;
    private final int nbMalPlace;

    public ResultatDifficile(int nbBienPlace, int nbMalPlace) {
        this.nbBienPlace = nbBienPlace;
        this.nbMalPlace = nbMalPlace;
    }

    public String afficher() {
        return "B : " + nbBienPlace + " M : " + nbMalPlace;
    }

    public int longueurTexte() {
        return 2 * 5 + 1;
    }
}
