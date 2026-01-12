package benchmark;

import algorithms.*;
import core.SortAlgorithm;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ExperimentLauncher {

    private static final String OUTPUT_CSV = "out/results.csv";

    public static void main(String[] args) throws IOException {

        BenchmarkConfig fastConfig = new BenchmarkConfig(
            new int[]{
                100_000, 200_000, 300_000, 500_000,
                1_000_000, 2_000_000, 5_000_000
            },
            7,  // répétitions (moins, mais suffisant)
            5,  // warm-up
            5_000_000
        );

        BenchmarkConfig slowConfig = new BenchmarkConfig(
            new int[]{
                1_000, 2_000, 5_000, 10_000, 15_000, 20_000, 25_000, 30_000, 40_000, 50_000, 60_000, 70_000, 80_000, 90_000, 100_000
            },
            5,
            3,
            100_000
        );

        List<SortAlgorithm> fastAlgorithms = List.of(
            new QuickSortHybrid(),
            new MergeSort(),
            new HeapSort(),
            new CountingSort(),
            new RadixSort(),
            new BucketSort(10)
        );

        List<SortAlgorithm> slowAlgorithms = List.of(
            new InsertionSort(),
            new SelectionSort(),
            new BubbleSortOptimized()
        );

        System.out.println(">> Lancement des expérimentations...");

        BenchmarkRunner fastRunner = new BenchmarkRunner(fastConfig);
        BenchmarkRunner slowRunner = new BenchmarkRunner(slowConfig);

        List<BenchmarkResult> results = new ArrayList<>();

        results.addAll(fastRunner.run(fastAlgorithms));
        results.addAll(slowRunner.run(slowAlgorithms));

        saveCSV(results);

        System.out.println(">> Résultats enregistrés dans " + OUTPUT_CSV);
    }

    private static void saveCSV(List<BenchmarkResult> results) throws IOException {
        try (FileWriter writer = new FileWriter(OUTPUT_CSV)) {
            writer.write("algorithm,dataType,size,averageTimeMs\n");
            for (BenchmarkResult r : results) {
                writer.write(r.toCSV() + "\n");
            }
        }
    }
}
