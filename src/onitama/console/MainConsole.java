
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

        // Melange et distribution des cartes
        ArrayList<Carte> liste = CatalogueCartes.creer();

        Random hasard = new Random();
        Collections.shuffle(liste, hasard);

        Carte[] tirage = new Carte[5];

        for (int i = 0; i < 5; i++) {
            tirage[i] = liste.get(i);
        }

        // Creation de la partie
        Partie partie = new Partie(nomR, nomB, tirage);

        jouerPartie(partie, clavier);

        clavier.close();
    }

    // Boucle principale du jeu
    public static void jouerPartie(Partie partie, Scanner clavier) {

        while (!partie.estTerminee()) {

            System.out.println("\n========================");
            afficherPlateau(partie.getPlateau());
            afficherCartes(partie);

            Joueur courant = partie.getCourant();

            System.out.println("\nAu tour de "
                    + courant.getNom()
                    + " (" + courant.getCouleur() + ")");

            // Affichage des motifs
            System.out.println("Carte 1 :");
            afficherMotif(courant.getCarte(0),
                    courant.getCouleur());

            System.out.println("Carte 2 :");
            afficherMotif(courant.getCarte(1),
                    courant.getCouleur());

            // Choix de la carte
            System.out.print("Choisissez une carte (1 ou 2) : ");

            String choix = clavier.nextLine().trim();

            while (!choix.equals("1") && !choix.equals("2")) {

                System.out.print("Choix incorrect. Saisissez 1 ou 2 : ");
                choix = clavier.nextLine().trim();
            }

            int index = Integer.parseInt(choix) - 1;

            System.out.println("Carte choisie : "
                    + courant.getCarte(index).getNom());

            // Passage force
            if (!partie.aUnCoup()) {

                System.out.println("Aucun coup possible.");
                System.out.println("Passage du tour et echange de carte.");

                partie.passer(index);

                continue;
            }

            // Choix du pion
            System.out.print("Choisissez le pion a deplacer : ");

            int[] origine = lireCase(clavier);

            int l = origine[0];
            int c = origine[1];

            // Verification du pion
            Pion pion = partie.getPlateau().getPion(l, c);

            if (pion == null) {

                System.out.println("Cette case est vide.");
                continue;
            }

            if (!pion.getCouleur().equals(courant.getCouleur())) {

                System.out.println("Ce pion ne vous appartient pas.");
                continue;
            }

            // Calcul des destinations autorisees
            boolean[][] masque = partie.destinations(index, l, c);

            if (!afficherDestinations(masque)) {

                System.out.println("Aucun deplacement possible avec ce pion.");
                System.out.println("Revenez au choix de la carte.");

                continue;
            }

            // Choix de la destination
            System.out.print("Choisissez la case d'arrivee : ");

            int[] destination = lireCase(clavier);

            int ld = destination[0];
            int cd = destination[1];

            while (!masque[ld][cd]) {

                System.out.print("Destination interdite. Recommencez : ");

                destination = lireCase(clavier);

                ld = destination[0];
                cd = destination[1];
            }

            // Memorisation du pion eventuellement capture
            Pion capture = partie.getPlateau().getPion(ld, cd);

            // Execution du deplacement
            if (partie.jouer(index, l, c, ld, cd)) {

                System.out.println("Deplacement effectue !");

                if (capture != null) {

                    if (capture.estMaitre()) {
                        System.out.println("Maitre adverse capture !");
                    } else {
                        System.out.println("Disciple adverse capture !");
                    }
                }

            } else {

                System.out.println("Deplacement refuse.");
            }
        }

        // Fin de la partie
        System.out.println("\n===== FIN DE LA PARTIE =====");

        afficherPlateau(partie.getPlateau());
        afficherCartes(partie);

        System.out.println(partie.getGagnant().getNom()
                + " gagne par "
                + (partie.getMotifVictoire().equals("temple")
                ? "le temple" : "capture"));
    }

    // Affichage du plateau
    public static void afficherPlateau(Plateau p) {

        System.out.println();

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
        System.out.println();
    }

    // Affichage des cartes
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

    // Affichage du motif d'une carte
    public static void afficherMotif(Carte carte, String couleur) {

        System.out.println(carte.getNom());
        System.out.println("Motif oriente sur le plateau :");

        for (int dl = 2; dl >= -2; dl--) {

            for (int dc = -2; dc <= 2; dc++) {

                if (dl == 0 && dc == 0) {

                    System.out.print("O  ");

                } else if (carte.autorise(couleur, dl, dc)) {

                    System.out.print("X  ");

                } else {

                    System.out.print(".  ");
                }
            }

            System.out.println();
        }
    }

    // Lecture des coordonnees
    public static int[] lireCase(Scanner clavier) {

        while (true) {

            String saisie = clavier.nextLine().trim().toUpperCase();

            if (saisie.length() == 2) {

                char lettre = saisie.charAt(0);
                char chiffre = saisie.charAt(1);

                if (lettre >= 'A' && lettre <= 'E'
                        && chiffre >= '1' && chiffre <= '5') {

                    int c = lettre - 'A';
                    int l = chiffre - '1';

                    return new int[]{l, c};
                }
            }

            System.out.print("Case incorrecte. Recommencez : ");
        }
    }

    // Affichage des destinations possibles
    public static boolean afficherDestinations(boolean[][] masque) {

        boolean possible = false;

        System.out.println("Destinations autorisees :");

        for (int l = 4; l >= 0; l--) {

            for (int c = 0; c < 5; c++) {

                if (masque[l][c]) {

                    char lettre = (char) ('A' + c);

                    System.out.println("" + lettre + (l + 1));

                    possible = true;
                }
            }
        }

        return possible;
    }
}
