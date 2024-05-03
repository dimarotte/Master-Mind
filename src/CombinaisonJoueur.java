import static java.util.Objects.requireNonNull;

public class CombinaisonJoueur extends AbstractCombinaison {

    public CombinaisonJoueur(Couleur[] couleurs) {
        super(requireNonNull(couleurs).length);
        for (int i = 0; i < couleurs.length; i++) {
            pions[i] = new Pion(couleurs[i]);
        }
    }


    // TODO : peut on le supprimer ou le mettre dans AbstractCombinaison ?
    public Pion getPion(int position) {
        verifierPosition(position);
        return pions[position];
    }
}
