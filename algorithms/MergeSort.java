package algorithms;

import core.SortAlgorithm;

public class MergeSort implements SortAlgorithm {

    @Override
    public String name() {
        return "MergeSort";
    }

    @Override
    public void sort(int[] array) {
        if (array == null || array.length <= 1) return;
        mergeSort(array, 0, array.length - 1);
    }

    private void mergeSort(int[] t, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(t, left, mid);
            mergeSort(t, mid + 1, right);
            merge(t, left, mid, right);
        }
    }

    private void merge(int[] t, int left, int mid, int right) {
        int[] temp = new int[right - left + 1];
        int i = left, j = mid + 1, k = 0;

        while (i <= mid && j <= right) {
            temp[k++] = (t[i] <= t[j]) ? t[i++] : t[j++];
        }

        while (i <= mid) temp[k++] = t[i++];
        while (j <= right) temp[k++] = t[j++];

        System.arraycopy(temp, 0, t, left, temp.length);
    }
}
