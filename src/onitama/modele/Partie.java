/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package onitama.modele;

/**
 *
 * @author adrie
 */
public class Partie {

    private Plateau plateau;
    private Joueur rouge;
    private Joueur bleu;
    private Joueur courant;
    private Joueur gagnant;
    private Carte attente;
    private String motifVictoire;

    public Partie(String nomR, String nomB, Carte[] tirage) {
        this.rouge = new Joueur(nomR, "rouge", tirage[0], tirage[1]);
        this.bleu = new Joueur(nomB, "bleu", tirage[2], tirage[3]);
        this.attente = tirage[4];

        this.plateau = new Plateau();
        this.plateau.initialiser();

        // Le sceau de la carte d'attente désigne le premier joueur
        if ("rouge".equals(this.attente.getSceau())) {
            this.courant = this.rouge;
        } else {
            this.courant = this.bleu;
        }

        this.gagnant = null;
        this.motifVictoire = "";
    }

    public Plateau getPlateau() {
        return plateau;
    }

    public Joueur getJoueur(String couleur) {
        if ("rouge".equals(couleur)) {
            return rouge;
        }
        if ("bleu".equals(couleur)) {
            return bleu;
        }
        return null;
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
        boolean[][] masque = new boolean[plateau.TAILLE][plateau.TAILLE];

        
        if (estTerminee() || (i != 0 && i != 1) || !plateau.estDansPlateau(l, c)) {
            return masque;
        }

        // 2. Vérifier qu'il y a un pion à l'origine et qu'il appartient au joueur courant
        Pion depart = plateau.getPion(l, c);
        if (depart == null || !courant.getCouleur().equals(depart.getCouleur())) {
            return masque;
        }

        Carte carte = courant.getCarte(i);
        String couleurCourante = courant.getCouleur();

        // 3. Parcourir toutes les cases d'arrivée possibles du plateau
        for (int ld = 0; ld < plateau.TAILLE; ld++) {
            for (int cd = 0; cd < plateau.TAILLE; cd++) {
                int dl = ld - l;
                int dc = cd - c;

                if (carte.autorise(couleurCourante, dl, dc)) {
                    Pion arrivee = plateau.getPion(ld, cd);
                    // Légal si la case d'arrivée est vide ou occupée par un pion adverse
                    if (arrivee == null || !couleurCourante.equals(arrivee.getCouleur())) {
                        masque[ld][cd] = true;
                    }
                }
            }
        }

        return masque;
    }

    public boolean aUnCoup() {
        if (estTerminee()) {
            return false;
        }

        // Parcourir les 2 cartes du joueur courant et toutes les cases du plateau
        for (int i = 0; i < 2; i++) {
            for (int l = 0; l < plateau.TAILLE; l++) {
                for (int c = 0; c < plateau.TAILLE; c++) {
                    boolean[][] masque = destinations(i, l, c);
                    for (int ld = 0; ld < plateau.TAILLE; ld++) {
                        for (int cd = 0; cd < plateau.TAILLE; cd++) {
                            if (masque[ld][cd]) {
                                return true;
                            }
                        }
                    }
                }
            }
        }

        return false;
    }
        public boolean jouer(int i, int l, int c, int ld, int cd) {
       
        if (!plateau.estDansPlateau(ld, cd)) {
            return false;
        }

        
        boolean[][] masque = destinations(i, l, c);
        if (!masque[ld][cd]) {
            return false;
        }

        Pion pionDeplace = plateau.getPion(l, c);
        Pion pionCapture = plateau.deplacer(l, c, ld, cd);

        if (pionCapture != null && pionCapture.estMaitre()) {
            this.gagnant = this.courant;
            this.motifVictoire = "capture";
        } else if (pionDeplace.estMaitre() && plateau.estTempleAdverse(courant.getCouleur(), ld, cd)) {
            this.gagnant = this.courant;
            this.motifVictoire = "temple";
        } else {
            
            finirTour(i);
        }

        return true;
    }

    public boolean passer(int i) {
        
        if (estTerminee() || (i != 0 && i != 1) || aUnCoup()) {
            return false;
        }

        finirTour(i);
        return true;
    }

    private void finirTour(int i) {
        // Échanger la carte i du joueur courant avec la carte d'attente
        this.attente = this.courant.remplacerCarte(i, this.attente);

        // Changer de joueur courant
        if (this.courant == this.rouge) {
            this.courant = this.bleu;
        } else {
            this.courant = this.rouge;
        }
    }

}

