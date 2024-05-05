public interface Resultat {

    /**
     * Affiche le résultat dans le terminal en ASCII.
     */
    String afficher();

    /**
     * Retourne la longueur du texte du résultat.
     *
     * @return La longueur du texte du résultat
     */
    int longueurTexte();
}