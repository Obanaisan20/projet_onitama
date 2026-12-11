package onitama.modele;
import java.util.ArrayList;

/** Décalages (ligne, colonne) dans le sens de Rouge. */
public final class CatalogueCartes {
    private CatalogueCartes() {}

    public static ArrayList<Carte> creer() {
        ArrayList<Carte> cartes = new ArrayList<>();
        cartes.add(new Carte("Tigre", "bleu", new int[][]{{2, 0}, {-1, 0}}));
        cartes.add(new Carte("Dragon", "rouge", new int[][]{{1, -2}, {1, 2}, {-1, -1}, {-1, 1}}));
        cartes.add(new Carte("Grenouille", "rouge", new int[][]{{0, -2}, {1, -1}, {-1, 1}}));
        cartes.add(new Carte("Lapin", "bleu", new int[][]{{0, 2}, {1, 1}, {-1, -1}}));
        cartes.add(new Carte("Crabe", "bleu", new int[][]{{0, -2}, {1, 0}, {0, 2}}));
        cartes.add(new Carte("Éléphant", "rouge", new int[][]{{0, -1}, {1, -1}, {1, 1}, {0, 1}}));
        cartes.add(new Carte("Oie", "bleu", new int[][]{{1, -1}, {0, -1}, {0, 1}, {-1, 1}}));
        cartes.add(new Carte("Coq", "rouge", new int[][]{{1, 1}, {0, -1}, {0, 1}, {-1, -1}}));
        cartes.add(new Carte("Singe", "bleu", new int[][]{{1, -1}, {1, 1}, {-1, -1}, {-1, 1}}));
        cartes.add(new Carte("Mante", "rouge", new int[][]{{1, -1}, {1, 1}, {-1, 0}}));
        cartes.add(new Carte("Cheval", "rouge", new int[][]{{1, 0}, {0, -1}, {-1, 0}}));
        cartes.add(new Carte("Bœuf", "bleu", new int[][]{{1, 0}, {0, 1}, {-1, 0}}));
        cartes.add(new Carte("Grue", "bleu", new int[][]{{1, 0}, {-1, -1}, {-1, 1}}));
        cartes.add(new Carte("Sanglier", "rouge", new int[][]{{1, 0}, {0, -1}, {0, 1}}));
        cartes.add(new Carte("Anguille", "bleu", new int[][]{{1, -1}, {0, 1}, {-1, -1}}));
        cartes.add(new Carte("Cobra", "rouge", new int[][]{{1, 1}, {0, -1}, {-1, 1}}));
        return cartes;
    }
}
