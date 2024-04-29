
public class CombinaisonJoueur extends AbstractCombinaison {

    public CombinaisonJoueur() {
        super();
    }

    protected static void verifierPosition(int position) {
        if (position < 0 || position >= getDefaultNbPion()) {
            throw new IllegalArgumentException("La position doit être comprise entre 0 et " + (getDefaultNbPion() - 1));
        }
    }

    public void ajouterPion(Pion pion, int position) {
        verifierPosition(position);
        pions[position] = pion;
    }

    public void ajouterPion(Pion pion) {
        for (int i = 0; i < pions.length; i++) {
            if (pions[i] == null) {
                pions[i] = pion;
                return;
            }
        }
        throw new CombinaisonPleineException();
    }

    public void retirerPion(int position) {
        verifierPosition(position);
        pions[position] = null;
    }

    public Pion getPion(int position) {
        verifierPosition(position);
        return pions[position];
    }

    public String afficher() {
        String separteur = "  ";
        // pas de séparateur après le dernier élément
        StringBuilder sb = new StringBuilder();
        for(Pion p : pions) {
            sb.append(p.afficher());
            sb.append(separteur);
        }
        
        return sb.toString();

    }
}
