package algorithms;

import core.SortAlgorithm;

public class InsertionSort implements SortAlgorithm {

    @Override
    public String name() {
        return "InsertionSort";
    }

    @Override
    public void sort(int[] t) {
        for (int i = 1; i < t.length; i++) {
            int key = t[i];
            int j = i - 1;
            while (j >= 0 && t[j] > key) {
                t[j + 1] = t[j];
                j--;
            }
            t[j + 1] = key;
        }
    }
}
