
package onitama.modele;

public class Partie {

    private Plateau plateau;
    private Joueur rouge;
    private Joueur bleu;
    private Joueur courant;
    private Joueur gagnant;
    private Carte attente;
    private String motifVictoire;

    public Partie(String nomR, String nomB, Carte[] tirage) {

        rouge = new Joueur(nomR, "rouge", tirage[0], tirage[1]);
        bleu = new Joueur(nomB, "bleu", tirage[2], tirage[3]);

        attente = tirage[4];

        plateau = new Plateau();
        plateau.initialiser();

        if (attente.getSceau().equals("rouge")) {
            courant = rouge;
        } else {
            courant = bleu;
        }

        gagnant = null;
        motifVictoire = "";
    }

    public Plateau getPlateau() {
        return plateau;
    }

    public Joueur getJoueur(String couleur) {
        if (couleur.equals("rouge")) {
            return rouge;
        }
        return bleu;
    }

    public Joueur getCourant() {
        return courant;
    }

    public Carte getAttente() {
        return attente;
    }

    public Joueur getGagnant() {
        return gagnant;
    }

    public String getMotifVictoire() {
        return motifVictoire;
    }

    public boolean estTerminee() {
        return gagnant != null;
    }
    public boolean[][] destinations(int i, int l, int c) {

    boolean[][] masque = new boolean[5][5];

    if (estTerminee() || i < 0 || i > 1) {
        return masque;
    }

    if (!plateau.estDansPlateau(l, c)) {
        return masque;
    }

    Pion pion = plateau.getPion(l, c);

    if (pion == null) {
        return masque;
    }

    if (!pion.getCouleur().equals(courant.getCouleur())) {
        return masque;
    }

    Carte carte = courant.getCarte(i);

    for (int ld = 0; ld < 5; ld++) {
        for (int cd = 0; cd < 5; cd++) {

            int dl = ld - l;
            int dc = cd - c;

            Pion arrivee = plateau.getPion(ld, cd);

            if (carte.autorise(courant.getCouleur(), dl, dc)) {

                if (arrivee == null ||
                    !arrivee.getCouleur().equals(courant.getCouleur())) {

                    masque[ld][cd] = true;
                }
            }
        }
    }

    return masque;
}
}
