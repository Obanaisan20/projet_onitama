/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ihm;

import javax.swing.*;
import java.awt.Color;
import onitama.modele.*; 

 /*
 * @author maironeangelina
 */
public class CelluleGraphique extends JButton {

    final int ligne, colonne;
    private static final ImageIcon[][] ICONES = {
        {icone("rouge_disciple"), icone("rouge_maitre")},
        {icone("bleu_disciple"), icone("bleu_maitre")}
    };

    private static ImageIcon icone(String nom) {
        java.net.URL url = CelluleGraphique.class.getResource(
                "/images/" + nom + ".png");
        if (url == null) {
            throw new IllegalStateException(nom);
        }
        return new ImageIcon(url);
    }

    public CelluleGraphique(int l, int c) {
        ligne = l;
        colonne = c;
        setPreferredSize(new java.awt.Dimension(76, 76));
        setMargin(new java.awt.Insets(0, 0, 0, 0));
        setOpaque(true);
    }

    public void afficher(Pion p, boolean origine, boolean cible,
            boolean actif) {
        ImageIcon image = null;
        if (p != null) {
            int camp = "rouge".equals(p.getCouleur()) ? 0 : 1;
            image = ICONES[camp][p.estMaitre() ? 1 : 0];
        }
        setIcon(image);
        setDisabledIcon(image);
        boolean temple = colonne == 2 && (ligne == 0 || ligne == 4);
        setBackground(temple ? new Color(236, 207, 153) : Color.WHITE);
        Color bord = origine ? Color.BLUE : cible ? new Color(0, 115, 75)
                : Color.GRAY;
        setBorder(BorderFactory.createLineBorder(bord, origine || cible ? 4 : 1));
        setEnabled(actif);
        setToolTipText("" + (char) ('A' + colonne) + (ligne + 1));
    }
}
