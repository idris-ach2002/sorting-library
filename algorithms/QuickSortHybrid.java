package algorithms;
import core.SortAlgorithm;

public class QuickSortHybrid implements SortAlgorithm {

    private static final int INSERTION_SORT_THRESHOLD = 10;

    @Override
    public String name() {
        return "QuickSort Hybrid (Median of Three + Insertion)";
    }

    @Override
    public void sort(int[] array) {
        if (array == null || array.length <= 1) return;
        quickSort(array, 0, array.length - 1);
    }

    private void quickSort(int[] t, int left, int right) {
        if (right - left + 1 <= INSERTION_SORT_THRESHOLD) {
            insertionSort(t, left, right);
            return;
        }

        if (left < right) {
            int pivot = medianOfThree(t, left, right);
            int pivotIndex = partition(t, left, right, pivot);
            quickSort(t, left, pivotIndex - 1);
            quickSort(t, pivotIndex + 1, right);
        }
    }

    private void insertionSort(int[] t, int left, int right) {
        for (int i = left + 1; i <= right; i++) {
            int key = t[i];
            int j = i - 1;
            while (j >= left && t[j] > key) {
                t[j + 1] = t[j];
                j--;
            }
            t[j + 1] = key;
        }
    }

    private int medianOfThree(int[] t, int left, int right) {
        int mid = (left + right) / 2;
        if (t[left] > t[mid]) swap(t, left, mid);
        if (t[left] > t[right]) swap(t, left, right);
        if (t[mid] > t[right]) swap(t, mid, right);
        swap(t, mid, right);
        return t[right];
    }

    private int partition(int[] t, int left, int right, int pivot) {
        int i = left;
        for (int j = left; j < right; j++) {
            if (t[j] < pivot) {
                swap(t, i, j);
                i++;
            }
        }
        swap(t, i, right);
        return i;
    }

    private void swap(int[] t, int i, int j) {
        int tmp = t[i];
        t[i] = t[j];
        t[j] = tmp;
    }
}
