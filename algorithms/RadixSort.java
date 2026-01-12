package algorithms;

import core.SortAlgorithm;

public class RadixSort implements SortAlgorithm {

    @Override
    public String name() {
        return "RadixSort (LSD, base 10)";
    }

    @Override
    public void sort(int[] array) {
        if (array.length <= 1) return;

        int max = array[0];
        for (int v : array) max = Math.max(max, v);

        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingSortByDigit(array, exp);
        }
    }

    private void countingSortByDigit(int[] array, int exp) {
        int[] output = new int[array.length];
        int[] count = new int[10];

        for (int v : array) {
            count[(v / exp) % 10]++;
        }

        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        for (int i = array.length - 1; i >= 0; i--) {
            int digit = (array[i] / exp) % 10;
            output[--count[digit]] = array[i];
        }

        System.arraycopy(output, 0, array, 0, array.length);
    }
}
