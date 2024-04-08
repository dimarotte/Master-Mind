import java.util.Random;

public class Pion {
    private Couleur couleur;
    private static Random random = new Random();

    private static final String REPRESENTATION = "■";

    public Pion(Couleur couleur) {
        this.couleur = couleur;
    }

    public static Pion random() {
        Couleur randomColor = Couleur.values()[random.nextInt(Couleur.values().length)];
        return new Pion(randomColor);
    }

    public Couleur getCouleur() {
        return couleur;
    }

    public String getStringAffichage() {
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
