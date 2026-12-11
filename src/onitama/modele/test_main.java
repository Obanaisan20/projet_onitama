/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package onitama.modele;

import java.util.List;

/**
 *
 * @author adrie
 */
public class test_main {
    public static void main(String[] args) {
        List<Carte> cartes = CatalogueCartes.creer();

        Carte[] tirage = {
            cartes.get(0), // Tigre
            cartes.get(2), // Grenouille
            cartes.get(1), // Dragon
            cartes.get(4), // Crabe
            cartes.get(10) // Cheval
        };

        Partie partie = new Partie("Alice", "Bilal", tirage);
        System.out.println(partie.jouer(0, 0, 2, 0, 1));
        System.out.println(partie.jouer(0, 0, 2, 2, 2));
        System.out.println(partie.jouer(0, 4, 2, 2, 1));
        System.out.println(partie.jouer(0, 0, 2, 2, 1));
    }
}