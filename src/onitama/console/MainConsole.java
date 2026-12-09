package onitama.console;

import ihm.FenetreJeu;
import onitama.modele.Pion;
import onitama.modele.Plateau;

public class MainConsole {

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(
                () -> new FenetreJeu().setVisible(true));
    }

    public static void afficherPlateau(Plateau p) {

        for (int l = 4; l >= 0; l--) {

            System.out.print((l + 1) + "  ");

            for (int c = 0; c < 5; c++) {

                Pion pion = p.getPion(l, c);

                if (pion == null) {
                    System.out.print(".  ");
                } else if (pion.getCouleur().equals("rouge")) {
                    if (pion.estMaitre()) {
                        System.out.print("R  ");
                    } else {
                        System.out.print("r  ");
                    }
                } else {
                    if (pion.estMaitre()) {
                        System.out.print("B  ");
                    } else {
                        System.out.print("b  ");
                    }
                }
            }

            System.out.println();
        }

        System.out.println("   A  B  C  D  E");
    }
}
