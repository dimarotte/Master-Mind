import java.io.Serializable;

/**
 * Cette classe représente le résultat d'une comparaison entre deux combinaisons de pions.
 * La difficulté est difficile : on affiche le nombre de pions bien placés et le nombre de pions mal placés.
 */
public class ResultatDifficile implements Resultat, Serializable {
    private final int nbBienPlace;
    private final int nbMalPlace;

    public ResultatDifficile(int nbBienPlace, int nbMalPlace) {
        this.nbBienPlace = nbBienPlace;
        this.nbMalPlace = nbMalPlace;
    }

    public String afficher() {
        return "B : " + nbBienPlace + " M : " + nbMalPlace; //TODO : améliorer l'affichage
    }

    public int longueurTexte() {
        return 2 * 5 + 1;
    }
}
