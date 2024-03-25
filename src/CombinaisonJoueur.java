
public class CombinaisonJoueur extends AbstractCombinaison{

    public CombinaisonJoueur() {
        super();
    }

    public void ajouterPion(Pion pion, int index) {
        if (index < 0 || index >= pions.length) {
            throw new IllegalArgumentException("L'index doit être compris entre 0 et " + (pions.length - 1));
        }
        pions[index] = pion;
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

    public void retirerPion(int index) {
        if (index < 0 || index >= pions.length) {
            throw new IllegalArgumentException("L'index doit être compris entre 0 et " + (pions.length - 1));
        }
        pions[index] = null;
    }

    public Pion getPion(int index) {
        if (index < 0 || index >= pions.length) {
            throw new IllegalArgumentException("L'index doit être compris entre 0 et " + (pions.length - 1));
        }
        return pions[index];
    }

    public boolean contientPion(Pion pion) {
        for (Pion p : pions) {
            if (p != null && p.equals(pion)) {
                return true;
            }
        }
        return false;
    }

}
