import java.io.Serializable;
import java.util.Random;

import static java.util.Objects.requireNonNull;

public class Pion implements Serializable {
    private Couleur couleur;
    private static Random random = new Random();

    private static final String REPRESENTATION = "●";

    public Pion(Couleur couleur) {
        this.couleur = requireNonNull(couleur);
    }

    public static Pion aleatoire(int nbCouleurs) {
        Couleur randomColor = Couleur.values()[random.nextInt(nbCouleurs)];
        return new Pion(randomColor);
    }

    public String afficher() {
        return couleur.getAnsiString() + REPRESENTATION + couleur.getResetAnsiString();
    }

    @Override
    public String toString() {
        return String.format("Pion(%s)", couleur);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Pion) {
            return couleur.equals(((Pion) obj).couleur);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return couleur.hashCode();
    }

    public Couleur getCouleur() {
        return couleur;
    }
}
