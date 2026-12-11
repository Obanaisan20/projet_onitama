/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ihm;

import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import onitama.modele.Carte;
import onitama.modele.CatalogueCartes;

/**
 *
 * @author maironeangelina
 */
public class MainGraphique {

    public static void main(String[] args) {
         javax.swing.SwingUtilities.invokeLater(
               () -> new FenetreJeu().setVisible(true));
         
/* test affichage 
        javax.swing.SwingUtilities.invokeLater(
                () -> {
                    ArrayList<Carte> listeCartes = CatalogueCartes.creer();
                    /*
                    Carte tigre = listeCartes.get(0);
                    JPanel j = new JPanel();
                    j.show();
                    CarteGraphique C1 = new CarteGraphique();
                    C1.afficher(tigre, "bleu", true, true);
                    j.add(C1);
                    JOptionPane.showMessageDialog(null,j, "test", JOptionPane.PLAIN_MESSAGE);
                });
*/
    }
}
