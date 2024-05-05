import static java.util.Objects.requireNonNull;

/**
 * Classe représentant une combinaison d'un joueur
 */
public class CombinaisonJoueur extends AbstractCombinaison {

    /**
     * Constructeur de la combinaison du joueur
     *
     * @param couleurs les couleurs des pions
     */
    public CombinaisonJoueur(Couleur[] couleurs) {
        super(requireNonNull(couleurs).length);
        for (int i = 0; i < couleurs.length; i++) {
            pions[i] = new Pion(couleurs[i]);
        }
    }
}
