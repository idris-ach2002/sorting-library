package algorithms;

import core.SortAlgorithm;

public class CountingSort implements SortAlgorithm {

    @Override
    public String name() {
        return "CountingSort (Adaptive)";
    }

    @Override
    public void sort(int[] array) {
        if (array == null || array.length <= 1) return;

        int min = array[0];
        int max = array[0];

        // Recherche min / max
        for (int v : array) {
            if (v < min) min = v;
            else if (v > max) max = v;
        }

        int range = max - min + 1;

        // Sécurité : on refuse les cas pathologiques
        if (range > array.length * 2) {
            throw new IllegalArgumentException(
                "CountingSort requires value range O(n), range=" + range
            );
        }

        // Comptage
        int[] count = new int[range];
        for (int v : array) {
            count[v - min]++;
        }

        // Reconstruction
        int index = 0;
        for (int i = 0; i < range; i++) {
            while (count[i]-- > 0) {
                array[index++] = i + min;
            }
        }
    }
}
