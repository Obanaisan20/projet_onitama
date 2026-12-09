/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package onitama.modele;

/**
 *
 * @author adrie
 */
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

        if (couleur == "bleu") {
            dl = (-1) * dl;
            dc = (-1) * dc;
        }

        for (int i = 0; i < 5; i++) {
            if(dl==this.motifs[0][i] && dc==this.motifs[1][i])
            {return true;}

        }
        return false;

    }

}
