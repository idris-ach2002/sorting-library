package benchmark;

import core.SortAlgorithm;
import util.ArrayGenerator;
import util.Timer;

import algorithms.*;

import java.util.ArrayList;
import java.util.List;

public class BenchmarkRunner {

    private final BenchmarkConfig config;

    public BenchmarkRunner(BenchmarkConfig config) {
        this.config = config;
    }

    public List<BenchmarkResult> run(List<SortAlgorithm> algorithms) {

        List<BenchmarkResult> results = new ArrayList<>();

        for (int size : config.sizes) {

            // 🔹 Données adaptées aux algorithmes linéaires
            int[] randomLinear = ArrayGenerator.random(size, size);
            int[] sortedLinear = ArrayGenerator.sorted(size);
            int[] reversedLinear = ArrayGenerator.reversed(size);
            int[] nearlySortedLinear = ArrayGenerator.nearlySorted(size, 0.05);

            // 🔹 Données générales (comparatifs)
            int[] randomGeneral = ArrayGenerator.random(size, config.valueBound);
            int[] sortedGeneral = ArrayGenerator.sorted(size);
            int[] reversedGeneral = ArrayGenerator.reversed(size);
            int[] nearlySortedGeneral = ArrayGenerator.nearlySorted(size, 0.05);

            for (SortAlgorithm algorithm : algorithms) {

                boolean isLinear =
                        algorithm instanceof CountingSort ||
                        algorithm instanceof RadixSort ||
                        algorithm instanceof BucketSort;

                if (isLinear) {
                    runForDataset("Random", randomLinear, size, algorithm, results);
                    runForDataset("Sorted", sortedLinear, size, algorithm, results);
                    runForDataset("Reversed", reversedLinear, size, algorithm, results);
                    runForDataset("NearlySorted", nearlySortedLinear, size, algorithm, results);
                } else {
                    runForDataset("Random", randomGeneral, size, algorithm, results);
                    runForDataset("Sorted", sortedGeneral, size, algorithm, results);
                    runForDataset("Reversed", reversedGeneral, size, algorithm, results);
                    runForDataset("NearlySorted", nearlySortedGeneral, size, algorithm, results);
                }
            }
        }

        return results;
    }

    private void runForDataset(
            String dataType,
            int[] baseArray,
            int size,
            SortAlgorithm algorithm,
            List<BenchmarkResult> results
    ) {

        // Warm-up JVM
        for (int i = 0; i < config.warmupRuns; i++) {
            int[] copy = ArrayGenerator.copy(baseArray);
            algorithm.sort(copy);
        }

        long totalTime = 0;

        // ⏱ Mesures réelles
        for (int i = 0; i < config.repetitions; i++) {
            int[] copy = ArrayGenerator.copy(baseArray);
            long time = Timer.measure(() -> algorithm.sort(copy));
            totalTime += time;
        }

        double avgMs = totalTime / 1_000_000.0 / config.repetitions;

        results.add(new BenchmarkResult(
                algorithm.name(),
                dataType,
                size,
                avgMs
        ));
    }
}
