import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Plateau implements Serializable {

    private final CombinaisonSecrete combinaisonSecrete;
    private final List<CombinaisonJoueur> combinaisonsJoueur;
    private final List<Resultat> resultats;
    private final Menu.DIFFICULTE difficulte;

    public Plateau(Menu.DIFFICULTE difficulte, CombinaisonSecrete combinaisonSecrete) {
        this.difficulte = difficulte;
        this.combinaisonSecrete = combinaisonSecrete;
        this.combinaisonsJoueur = new ArrayList<>(); // TODO : LinkedList ou ArrayList ? justifier or Array
        this.resultats = new ArrayList<>();
    }

    public void ajouterCombinaisonJoueur(CombinaisonJoueur combinaisonJoueur) {
        combinaisonsJoueur.add(combinaisonJoueur);
        resultats.add(combinaisonSecrete.comparer(combinaisonJoueur, difficulte));
    }

    public void afficherPlateau() {

        int longueurCombinaison;
        int longueurResultat;
        if (!combinaisonsJoueur.isEmpty()) {
            longueurCombinaison = 2 + combinaisonsJoueur.get(0).pions.length * 3 - 2;
            longueurResultat = resultats.get(0).longueurTexte();
        } else {
            longueurCombinaison = 14;
            longueurResultat = 12;
        }

        System.out.print("╭─ Tentatives ");
        for (int i = 0; i < longueurCombinaison - 12; i++) {
            System.out.print("─");
        }
        System.out.print("─┬─ Résultats ");
        for (int i = 0; i < longueurResultat - 10; i++) {
            System.out.print("─");
        }
        System.out.println("╮");

        for (int i = 0; i < combinaisonsJoueur.size(); i++) {
            System.out.printf("│ %d %s │ %s │%n", (i + 1), combinaisonsJoueur.get(i).afficher(),
                    resultats.get(i).afficher());
        }

        System.out.print("╰─");
        for (int i = 0; i < longueurCombinaison; i++) {
            System.out.print("─");
        }
        System.out.print("─┴─");
        for (int i = 0; i < longueurResultat; i++) {
            System.out.print("─");
        }
        System.out.println("─╯");
    }

    public boolean estGagne() {
        for (AbstractCombinaison combinaisonJoueur : combinaisonsJoueur) {
            if (combinaisonSecrete.equals(combinaisonJoueur)) {
                return true;
            }
        }
        return false;
    }

    public String solution() {
        return combinaisonSecrete.afficher();
    }

    public int getScore(int nbTentatives) {
        return nbTentatives-combinaisonsJoueur.size();
    }

    public int getNbTentatives() {
        return combinaisonsJoueur.size();
    }
}


