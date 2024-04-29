import java.util.ArrayList;
import java.util.List;

public class Plateau {

    private CombinaisonSecrete combinaisonSecrete;
    private List<CombinaisonJoueur> combinaisonsJoueur;
    private List<Resultat> resultats;

    public Plateau() {
        combinaisonSecrete = new CombinaisonSecrete();
        combinaisonsJoueur = new ArrayList<>(); // TODO : LinkedList ou ArrayList ? justifier
        resultats = new ArrayList<>();
    }

    public void ajouterCombinaisonJoueur(CombinaisonJoueur combinaisonJoueur) {
        combinaisonsJoueur.add(combinaisonJoueur);
        resultats.add(combinaisonSecrete.comparerDifficile(combinaisonJoueur));
    }

    public void afficherPlateau() {
        System.out.println("╭─ Tentatives ───┬─ Résultats ──╮");
        for (int i = 0; i < combinaisonsJoueur.size(); i++) {
            System.out.println(String.format("│ %d %s │ %s │", (i + 1), combinaisonsJoueur.get(i).afficher(),
                    resultats.get(i).afficher()));
        }
        System.out.println("╰────────────────┴──────────────╯");
    }
}
