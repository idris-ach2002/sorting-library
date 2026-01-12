package algorithms;

import core.SortAlgorithm;

public class HeapSort implements SortAlgorithm {

    @Override
    public String name() {
        return "HeapSort";
    }

    @Override
    public void sort(int[] array) {
        int n = array.length;

        // Construction du tas max
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(array, n, i);
        }

        // Extraction des éléments
        for (int i = n - 1; i > 0; i--) {
            swap(array, 0, i);
            heapify(array, i, 0);
        }
    }

    private void heapify(int[] t, int size, int root) {
        int largest = root;
        int left = 2 * root + 1;
        int right = 2 * root + 2;

        if (left < size && t[left] > t[largest]) largest = left;
        if (right < size && t[right] > t[largest]) largest = right;

        if (largest != root) {
            swap(t, root, largest);
            heapify(t, size, largest);
        }
    }

    private void swap(int[] t, int i, int j) {
        int tmp = t[i];
        t[i] = t[j];
        t[j] = tmp;
    }
}
