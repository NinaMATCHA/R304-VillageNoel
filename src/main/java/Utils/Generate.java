package Utils;

import java.util.List;
import java.util.Random;

public final class Generate {
    private static final Random RANDOM = new Random();

    private Generate() {
    }

    /**
     * Pioche au hasard dans une liste
     *
     * @param liste liste source
     * @param <T> type d'el de la liste
     * @return un element choisi au hasard ou null si vide
     */
    public static <T> T choose(List<T> liste) {
        if (liste == null || liste.isEmpty()) {
            return null;
        }
        int index = RANDOM.nextInt(liste.size());
        return liste.get(index);
    }

    /**
     * Sort un succes avec de - en - de chance à chaque boucle
     *
     * @param chance niv initial de chance en pourcentage (0-100)
     * @param decay pourcentage retiré à chaque boucle
     * @param i iteration
     * @return vrai si l'évenement se produit
     */
    public static boolean tryChance(int chance, int decay, int i) {
        int newChance = Math.max(0, chance - (i * decay));
        return RANDOM.nextInt(100) < newChance;
    }

    /**
     * Genere un nb aleatoire sans devoir creer un objet Random à chaque fois et un nom court pratique
     *
     * @param max valeur max
     * @return nb aleatoire entre 0 et max-1
     */
    public static int rd(int max) {
        return RANDOM.nextInt(max);
    }

}