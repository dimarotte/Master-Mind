import static java.util.Objects.requireNonNull;

public class CombinaisonJoueur extends AbstractCombinaison {

    public CombinaisonJoueur(Couleur[] couleurs) {
        super(requireNonNull(couleurs).length);
        for (int i = 0; i < couleurs.length; i++) {
            pions[i] = new Pion(couleurs[i]);
        }
    }
}
