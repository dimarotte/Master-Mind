import java.util.Random;
import static java.util.Objects.requireNonNull;

public class Pion {
    private Couleur couleur;
    private static Random random = new Random();

    private static final String REPRESENTATION = "●";

    public Pion(Couleur couleur) {
        this.couleur = requireNonNull(couleur);
    }

    public static Pion aleatoire() {
        Couleur randomColor = Couleur.values()[random.nextInt(Couleur.values().length)];
        return new Pion(randomColor);
    }

    public Couleur getCouleur() {
        return couleur;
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
}
