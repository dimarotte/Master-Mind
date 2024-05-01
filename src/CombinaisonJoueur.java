public class CombinaisonJoueur extends AbstractCombinaison {

    public CombinaisonJoueur(Couleur[] couleurs) {
        super(couleurs.length);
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
