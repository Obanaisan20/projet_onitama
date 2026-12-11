package onitama.modele;

public class test_class {

    public static void main(String[] args) {

        // Test de la carte Grenouille

        Carte grenouille = new Carte(
            "Grenouille", "rouge",
            new int[][] {{0,-2}, {1,-1}, {-1,1}}
        );

        System.out.println("Test Grenouille :");

        System.out.println(grenouille.autorise("rouge", 0, -2));
        System.out.println(grenouille.autorise("rouge", 0, 2));
        System.out.println(grenouille.autorise("bleu", 0, -2));
        System.out.println(grenouille.autorise("bleu", 0, 2));


        // Test de la carte Dragon

        Carte dragon = new Carte(
            "Dragon", "rouge",
            new int[][] {{1,-2}, {1,2}, {-1,-1}, {-1,1}}
        );

        System.out.println("Test Dragon :");

        System.out.println(dragon.autorise("rouge", 1, 2));
        System.out.println(dragon.autorise("rouge", -1, -2));
        System.out.println(dragon.autorise("bleu", 1, 2));
        System.out.println(dragon.autorise("bleu", -1, -2));
    }
}