
package onitama.console;

import onitama.modele.*;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class MainConsole {

    public static void main(String[] args) {

        Scanner clavier = new Scanner(System.in);

        // Saisie des noms
        System.out.println("Bienvenue dans Onitama !");

        System.out.print("Nom du joueur rouge : ");
        String nomR = clavier.nextLine();

        System.out.print("Nom du joueur bleu : ");
        String nomB = clavier.nextLine();

        // Melange des cartes
        ArrayList<Carte> liste = CatalogueCartes.creer();

        Random hasard = new Random();
        Collections.shuffle(liste, hasard);

        Carte[] tirage = new Carte[5];

        for (int i = 0; i < 5; i++) {
            tirage[i] = liste.get(i);
        }

        // Creation de la partie
        Partie partie = new Partie(nomR, nomB, tirage);

        // Affichage du plateau
        afficherPlateau(partie.getPlateau());

        // Affichage des cartes
        afficherCartes(partie);

        System.out.println("Au tour de "
                + partie.getCourant().getNom());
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

    public static void afficherCartes(Partie partie) {

        Joueur rouge = partie.getJoueur("rouge");
        Joueur bleu = partie.getJoueur("bleu");

        System.out.println(rouge.getNom() + " (rouge) :");
        System.out.println("1 - " + rouge.getCarte(0).getNom());
        System.out.println("2 - " + rouge.getCarte(1).getNom());

        System.out.println(bleu.getNom() + " (bleu) :");
        System.out.println("1 - " + bleu.getCarte(0).getNom());
        System.out.println("2 - " + bleu.getCarte(1).getNom());

        System.out.println("Carte en attente : "
                + partie.getAttente().getNom());
    }
    
    
    
    
    
    
    
    
    
}
