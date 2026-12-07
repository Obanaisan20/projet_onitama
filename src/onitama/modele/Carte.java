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
    
    public boolean autorise(String couleur,int dl,int dc)
        {return true;}//pas encore finis
    
}
