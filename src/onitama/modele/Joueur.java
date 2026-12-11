/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package onitama.modele;

/**
 *
 * @author adrie
 */
public class Joueur {

    private String nom;
    private String couleur;
    private Carte[] main;

    public Joueur(String nom, String couleur, Carte a, Carte b) {
        this.nom = nom;
        this.couleur = couleur;
        this.main = new Carte[]{a, b};
    }

    public String getNom() {
        return nom;
    }

    public String getCouleur() {
        return couleur;
    }

    public Carte getCarte(int index) {
        if (index == 0 || index == 1) {
            return this.main[index];
        }
        System.out.println("error index");
        return null;

    }

    Carte remplacerCarte(int index, Carte nouvelle) {
    if (index == 0 || index == 1) {
        Carte ancienne = this.main[index];
        this.main[index] = nouvelle;
        return ancienne;
    }
    return null;
}

}
