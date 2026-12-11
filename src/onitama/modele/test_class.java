
package onitama.modele;

import java.util.ArrayList;

public class test_class {

    public static void main(String[] args) {

        ArrayList<Carte> jeu = CatalogueCartes.creer();

        Carte[] tirage = {
            jeu.get(0),
            jeu.get(2),
            jeu.get(1),
            jeu.get(4),
            jeu.get(10)
        };

        Partie partie = new Partie("Alice", "Bilal", tirage);

        System.out.println("Joueur courant :");
        System.out.println(partie.getCourant().getNom());

        System.out.println("Test Tigre depuis C1 :");
        afficherMasque(partie.destinations(0, 0, 2));

        System.out.println("Test Grenouille depuis C1 :");
        afficherMasque(partie.destinations(1, 0, 2));
        System.out.println("Test pion adverse :");
afficherMasque(partie.destinations(0, 4, 2));

System.out.println("Test case vide :");
afficherMasque(partie.destinations(0, 2, 2));

System.out.println("Test hors plateau :");
afficherMasque(partie.destinations(0, 5, 2));

System.out.println("Test carte inexistante :");
afficherMasque(partie.destinations(2, 0, 2));
Plateau p = partie.getPlateau();

Pion bleu1 = new Pion("bleu", "disciple");
Pion bleu2 = new Pion("bleu", "disciple");

p.placer(1, 2, bleu1);
p.placer(2, 2, bleu2);

System.out.println("Test saut et capture :");

afficherMasque(partie.destinations(0, 0, 2));

Pion capture = p.deplacer(0, 2, 2, 2);

System.out.println(capture == bleu2);
System.out.println(p.getPion(0, 2) == null);
System.out.println(p.getPion(1, 2) == bleu1);
System.out.println(p.getPion(2, 2).estMaitre());
    }

    public static void afficherMasque(boolean[][] masque) {

        for (int l = 4; l >= 0; l--) {
            System.out.print((l + 1) + "  ");

            for (int c = 0; c < 5; c++) {
                if (masque[l][c]) {
                    System.out.print("X  ");
                } else {
                    System.out.print(".  ");
                }
            }

            System.out.println();
        }

        System.out.println("   A  B  C  D  E");
    }
}
