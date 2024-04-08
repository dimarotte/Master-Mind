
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

    public boolean contientPion(Pion pion) {
        for (Pion p : pions) {
            if (p != null && p.equals(pion)) {
                return true;
            }
        }
        return false;
    }

    public String afficher() {
        String separteur = "  ";
        // pas de séparateur après le dernier élément
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < pions.length; i++) {
            sb.append(pions[i].getStringAffichage());
            if (i < pions.length - 1) {
                sb.append(separteur);
            }
        }
        return sb.toString();



        
    }
}
