/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ihm;

import javax.swing.JOptionPane;

/**
 *
 * @author maironeangelina
 */
public class MainGraphique {
   public static void main(String[] args) {
       javax.swing.SwingUtilities.invokeLater(
               () -> new FenetreJeu().setVisible(true));
    
   CarteGraphique C1 = new CarteGraphique();
   C1.afficher(null, "Rouge ", true, true);
 
}
}
