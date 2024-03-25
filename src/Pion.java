import java.util.Random;

public class Pion {
    private Couleur couleur;
    private static Random random = new Random();

    public Pion(Couleur couleur) {
        this.couleur = couleur;
    }

    public static Pion random() {
        return  new Pion(Couleur.values()[random.nextInt(Couleur.values().length)]);
    }

    public Couleur getCouleur() {
        return couleur;
    }

    public void afficher() {
        System.out.println(couleur);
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
