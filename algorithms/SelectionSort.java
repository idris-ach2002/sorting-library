package algorithms;

import core.SortAlgorithm;

public class SelectionSort implements SortAlgorithm {

    @Override
    public String name() {
        return "SelectionSort";
    }

    @Override
    public void sort(int[] t) {
        for (int i = 0; i < t.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < t.length; j++) {
                if (t[j] < t[min]) min = j;
            }
            int tmp = t[i];
            t[i] = t[min];
            t[min] = tmp;
        }
    }
}
