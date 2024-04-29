import java.util.ArrayList;
import java.util.List;

public class Plateau {

    private CombinaisonSecrete combinaisonSecrete;
    private List<CombinaisonJoueur> combinaisonsJoueur;
    private List<Resultat> resultats;
    private Menu.DIFFICULTE difficulte ;

    public Plateau(Menu.DIFFICULTE difficulte) {
        combinaisonSecrete = new CombinaisonSecrete();
        combinaisonsJoueur = new ArrayList<>(); // TODO : LinkedList ou ArrayList ? justifier
        resultats = new ArrayList<>();
        this.difficulte = difficulte;
    }

    public void ajouterCombinaisonJoueur(CombinaisonJoueur combinaisonJoueur) {
        combinaisonsJoueur.add(combinaisonJoueur);
        resultats.add(combinaisonSecrete.comparer(combinaisonJoueur,difficulte));
    }

    public void afficherPlateau() {
        System.out.println("╭─ Tentatives ───┬─ Résultats ──╮");
        for (int i = 0; i < combinaisonsJoueur.size(); i++) {
            System.out.println(String.format("│ %d %s │ %s │", (i + 1), combinaisonsJoueur.get(i).afficher(),
                    resultats.get(i).afficher()));
        }
        System.out.println("╰────────────────┴──────────────╯");
    }

    public boolean estGagne(){
        return combinaisonsJoueur.get(combinaisonsJoueur.size()-1).equals(combinaisonSecrete);
    }

    public String solution(){
        return combinaisonSecrete.afficher();
    }
}
