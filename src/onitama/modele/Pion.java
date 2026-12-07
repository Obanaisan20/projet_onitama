/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package onitama.modele;

/**
 *
 * @author adrie
 */
public class Pion {
    
    private String couleur;
    
    private String role;

    public Pion(String couleur, String role) {
        this.couleur = couleur;
        this.role = role;
    }

    public String getCouleur() {
        return couleur;
    }
    
    public boolean estMaitre(String role)
        {return this.role=="maitre";}
    
    
    
    
    
}
