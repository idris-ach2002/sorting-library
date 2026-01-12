package algorithms;

import core.SortAlgorithm;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BucketSort implements SortAlgorithm {

    private final int bucketCount;

    public BucketSort(int bucketCount) {
        this.bucketCount = bucketCount;
    }

    @Override
    public String name() {
        return "BucketSort";
    }

    @Override
    public void sort(int[] array) {
        if (array.length <= 1) return;

        int min = array[0], max = array[0];
        for (int v : array) {
            min = Math.min(min, v);
            max = Math.max(max, v);
        }

        List<List<Integer>> buckets = new ArrayList<>();
        for (int i = 0; i < bucketCount; i++) {
            buckets.add(new ArrayList<>());
        }

        for (int v : array) {
            int index = (int)((long)(v - min) * bucketCount / (max - min + 1));
            buckets.get(index).add(v);
        }

        int k = 0;
        for (List<Integer> bucket : buckets) {
            Collections.sort(bucket); // insertion sort implicite
            for (int v : bucket) {
                array[k++] = v;
            }
        }
    }
}
