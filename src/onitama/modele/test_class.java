/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package onitama.modele;

/**
 *
 * @author adrie
 */
public class test_class {

    public static void main(String[] args) {

        int[][] tableau = {
            {1, 2, 3, 4, 5},
            {6, 7, 8, 9, 10}
        };

        Carte carte1 = new Carte("tigre", "sceau", tableau);

        System.out.println(carte1.autorise("bleu", -1, -6));
    }

}
