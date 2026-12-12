/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package onitama.modele;

import java.util.List;
import onitama.console.MainConsole;

/**
 *
 * @author adrie
 */
public class test_main {

    private static void viderPlateau(Plateau plateau) {
        for (int ligne = 0; ligne < 5; ligne++) {
            for (int colonne = 0; colonne < 5; colonne++) {
                plateau.placer(ligne, colonne, null);
            }
        }
    }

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

        // Alice essaie Tigre de C1 à B1.
        System.out.println(partie.jouer(0, 0, 2, 0, 1));
        System.out.println("Au tour de " + partie.getCourant().getNom());
        MainConsole.afficherCartes(partie);

        // Alice joue Tigre de C1 à C3.
        System.out.println(partie.jouer(0, 0, 2, 2, 2));
        System.out.println("Au tour de " + partie.getCourant().getNom());
        MainConsole.afficherCartes(partie);

        // Bilal joue Dragon de C5 à A4.
        System.out.println(partie.jouer(0, 4, 2, 3, 0));
        MainConsole.afficherCartes(partie);

        // Alice joue Cheval de C3 à B3.
        System.out.println(partie.jouer(0, 2, 2, 2, 1));
        System.out.println("Au tour de " + partie.getCourant().getNom());
        MainConsole.afficherCartes(partie);

        Partie capture = new Partie("Alice", "Bilal", tirage);
        Plateau plateauCapture = capture.getPlateau();

// Vider les 25 cases.
        for (int l = 0; l < 5; l++) {
            for (int c = 0; c < 5; c++) {
                plateauCapture.placer(l, c, null);
            }
        }

// Installer les trois pions du test.
        plateauCapture.placer(0, 0, new Pion("rouge", "maitre"));    // A1
        plateauCapture.placer(1, 2, new Pion("rouge", "disciple"));  // C2
        plateauCapture.placer(3, 2, new Pion("bleu", "maitre"));     // C4

        System.out.println(capture.jouer(0, 1, 2, 3, 2)); // Tigre, C2 → C4
        System.out.println(capture.getMotifVictoire());
        System.out.println(capture.getGagnant().getNom());

        System.out.println(capture.jouer(0, 3, 2, 2, 2)); // Essai après la victoire
        System.out.println(capture.passer(0));

        // Essai 1 : le maître rouge va au temple.
        Partie temple = new Partie("Alice", "Bilal", tirage); // Crée la partie avec les 5 cartes du tirage. Alice commence.
        Plateau plateauTemple = temple.getPlateau();          // Récupère le plateau de cette partie.
        viderPlateau(plateauTemple);                          // Enlève les 10 pions de départ en vidant les 25 cases.

        plateauTemple.placer(2, 2, new Pion("rouge", "maitre")); // Crée un maître rouge et le place en C3.
        plateauTemple.placer(4, 4, new Pion("bleu", "maitre"));  // Crée un maître bleu et le place en E5.

// Dans jouer(0, 2, 2, 4, 2), le 0 choisit Tigre, (2, 2) est C3 et (4, 2) est C5.
        System.out.println("Coup accepté : " + temple.jouer(0, 2, 2, 4, 2)); // Joue le coup et affiche true.
        System.out.println("Motif : " + temple.getMotifVictoire());           // Affiche "temple" car le maître arrive en C5.
        System.out.println("Gagnant : " + temple.getGagnant().getNom());      // Récupère le joueur gagnant, puis affiche son nom : Alice.

// Essai 2 : le disciple rouge fait le même trajet.
        temple = new Partie("Alice", "Bilal", tirage); // Réutilise la variable temple pour une nouvelle partie sans gagnant.
        plateauTemple = temple.getPlateau();           // Récupère le plateau de cette nouvelle partie.
        viderPlateau(plateauTemple);                   // Vide ce nouveau plateau avant de placer les pions.

        plateauTemple.placer(2, 2, new Pion("rouge", "disciple")); // Place cette fois un disciple rouge en C3.
        plateauTemple.placer(0, 0, new Pion("rouge", "maitre"));   // Place le maître rouge en A1. Il y reste pendant l'essai.
        plateauTemple.placer(4, 4, new Pion("bleu", "maitre"));   // Place le maître bleu en E5, comme au premier essai.

        System.out.println("Coup accepté : " + temple.jouer(0, 2, 2, 4, 2)); // Déplace le disciple de C3 à C5 et affiche true.
        System.out.println("Partie terminée : " + temple.estTerminee());     // Affiche false car la partie continue.

        // Tigre, Cheval, Dragon, Crabe, Sanglier.
        Carte[] tirageBloque = {
            cartes.get(0), cartes.get(10), cartes.get(1),
            cartes.get(4), cartes.get(13)
        };
        Partie blocage = new Partie("Alice", "Bilal", tirageBloque);
        Plateau plateauBloque = blocage.getPlateau();

// Vider les 25 cases.
        for (int l = 0; l < 5; l++) {
            for (int c = 0; c < 5; c++) {
                plateauBloque.placer(l, c, null);
            }
        }

// Placer les cinq rouges dans la colonne A et le maître bleu en E5.
        plateauBloque.placer(0, 0, new Pion("rouge", "maitre")); // A1
        for (int l = 1; l < 5; l++) {
            plateauBloque.placer(l, 0, new Pion("rouge", "disciple")); // A2 à A5
        }
        plateauBloque.placer(4, 4, new Pion("bleu", "maitre")); // E5

        System.out.println("\n=== Passage forcé ===");
        System.out.println("Un coup est possible : " + blocage.aUnCoup());
        System.out.println("Passage accepté : " + blocage.passer(1)); // Échange Cheval
        System.out.println("Au tour de " + blocage.getCourant().getNom());
        MainConsole.afficherCartes(blocage);

        // Tigre, Crabe, Dragon, Cheval, Sanglier.
        Carte[] tirageAvecCrabe = {
            cartes.get(0), cartes.get(4), cartes.get(1),
            cartes.get(10), cartes.get(13)
        };
        Partie avecCrabe = new Partie("Alice", "Bilal", tirageAvecCrabe);
        Plateau plateauAvecCrabe = avecCrabe.getPlateau();

// Reprendre la même position que dans l'essai précédent.
        for (int l = 0; l < 5; l++) {
            for (int c = 0; c < 5; c++) {
                plateauAvecCrabe.placer(l, c, plateauBloque.getPion(l, c));
            }
        }

        System.out.println("\n=== Une seule carte bloquée ===");
        System.out.println("Un coup est possible : " + avecCrabe.aUnCoup()); // true
        System.out.println("Passage accepté : " + avecCrabe.passer(0));       // false
        System.out.println("Au tour de " + avecCrabe.getCourant().getNom()); // Alice

    }
}
