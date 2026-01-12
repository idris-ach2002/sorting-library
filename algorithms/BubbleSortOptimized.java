package algorithms;

import core.SortAlgorithm;

public class BubbleSortOptimized implements SortAlgorithm {

    @Override
    public String name() {
        return "BubbleSort (Optimized)";
    }

    @Override
    public void sort(int[] t) {
        boolean swapped;
        for (int i = 0; i < t.length - 1; i++) {
            swapped = false;
            for (int j = 0; j < t.length - i - 1; j++) {
                if (t[j] > t[j + 1]) {
                    int tmp = t[j];
                    t[j] = t[j + 1];
                    t[j + 1] = tmp;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }
}
