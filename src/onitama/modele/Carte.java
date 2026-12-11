
package onitama.modele;

public class Carte {

    private String nom;
    private String sceau;
    private int[][] motifs;

    public Carte(String nom, String sceau, int[][] motifs) {
        this.nom = nom;
        this.sceau = sceau;
        this.motifs = motifs;
    }

    public String getNom() {
        return nom;
    }

    public String getSceau() {
        return sceau;
    }

    public boolean autorise(String couleur, int dl, int dc) {

        if (couleur.equals("bleu")) {
            dl = (-1) * dl;
            dc = (-1) * dc;
        }

        for (int i = 0; i < motifs.length; i++) {
            if (dl == motifs[i][0] && dc == motifs[i][1]) {
                return true;
            }
        }

        return false;
    }
}
