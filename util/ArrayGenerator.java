package util;

import java.util.Random;

public final class ArrayGenerator {

    private static final Random RANDOM = new Random(42); // seed fixe

    private ArrayGenerator() {}

    /**
     * Tableau aléatoire uniforme [0, bound[
     */
    public static int[] random(int size, int bound) {
        int[] t = new int[size];
        for (int i = 0; i < size; i++) {
            t[i] = RANDOM.nextInt(bound);
        }
        return t;
    }

    /**
     * Tableau déjà trié
     */
    public static int[] sorted(int size) {
        int[] t = new int[size];
        for (int i = 0; i < size; i++) {
            t[i] = i;
        }
        return t;
    }

    /**
     * Tableau trié à l'envers
     */
    public static int[] reversed(int size) {
        int[] t = new int[size];
        for (int i = 0; i < size; i++) {
            t[i] = size - i;
        }
        return t;
    }

    /**
     * Tableau presque trié (p% d'éléments perturbés)
     */
    public static int[] nearlySorted(int size, double disorderRatio) {
        int[] t = sorted(size);
        int swaps = (int) (size * disorderRatio);

        for (int i = 0; i < swaps; i++) {
            int a = RANDOM.nextInt(size);
            int b = RANDOM.nextInt(size);
            int tmp = t[a];
            t[a] = t[b];
            t[b] = tmp;
        }
        return t;
    }

    /**
     * Copie défensive
     */
    public static int[] copy(int[] source) {
        int[] dest = new int[source.length];
        System.arraycopy(source, 0, dest, 0, source.length);
        return dest;
    }
}
