package experimentation;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartUtils;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.plot.XYPlot;
import org.jfree.chart.renderer.xy.XYLineAndShapeRenderer;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.awt.*;   // ✅ IMPORT MANQUANT


/**
 * Génération de courbes de performance pour les algorithmes de tri
 * Séparation FAST (<= n log n) / SLOW (n²)
 */
public class PlotSortingCurves {

    private static final String INPUT_CSV = "out/results.csv";
    private static final String OUTPUT_DIR = "out/plots/";

    // =========================
    // Groupes d'algorithmes
    // =========================

    private static final Set<String> FAST_ALGORITHMS = Set.of(
        "QuickSort Hybrid (Median of Three + Insertion)",
        "MergeSort",
        "HeapSort",
        "CountingSort (Adaptive)",
        "RadixSort (LSD, base 10)",
        "BucketSort"
    );

    private static final Set<String> SLOW_ALGORITHMS = Set.of(
        "InsertionSort",
        "SelectionSort",
        "BubbleSort (Optimized)"
    );

    // =========================

    public static void main(String[] args) throws Exception {
        Files.createDirectories(Paths.get(OUTPUT_DIR));

        Map<String, Map<String, XYSeries>> data = loadData();

        for (String dataType : data.keySet()) {
            generateChart(dataType, data.get(dataType), true);   // FAST
            generateChart(dataType, data.get(dataType), false);  // SLOW
        }
    }

    /**
     * Lecture du CSV et organisation :
     * dataType -> (algorithm -> XYSeries)
     */
    private static Map<String, Map<String, XYSeries>> loadData() throws IOException {

        Map<String, Map<String, XYSeries>> result = new HashMap<>();

        try (BufferedReader br = Files.newBufferedReader(Paths.get(INPUT_CSV))) {
            String line = br.readLine(); // skip header

            while ((line = br.readLine()) != null) {

                // Parsing robuste (algorithmes avec virgules)
                int lastComma = line.lastIndexOf(',');
                int secondLastComma = line.lastIndexOf(',', lastComma - 1);
                int thirdLastComma = line.lastIndexOf(',', secondLastComma - 1);

                String algorithm = line.substring(0, thirdLastComma);
                String dataType  = line.substring(thirdLastComma + 1, secondLastComma);
                int size         = Integer.parseInt(line.substring(secondLastComma + 1, lastComma));
                double time      = Double.parseDouble(line.substring(lastComma + 1));

                result
                    .computeIfAbsent(dataType, k -> new HashMap<>())
                    .computeIfAbsent(algorithm, k -> new XYSeries(algorithm))
                    .add(size, time);
            }
        }
        return result;
    }

    /**
     * Génère une courbe FAST ou SLOW pour un type de données
     */
    private static void generateChart(
            String dataType,
            Map<String, XYSeries> seriesMap,
            boolean fast
    ) throws IOException {

        XYSeriesCollection dataset = new XYSeriesCollection();

        for (Map.Entry<String, XYSeries> entry : seriesMap.entrySet()) {
            String algo = entry.getKey();

            if (fast && FAST_ALGORITHMS.contains(algo)) {
                dataset.addSeries(entry.getValue());
            }
            if (!fast && SLOW_ALGORITHMS.contains(algo)) {
                dataset.addSeries(entry.getValue());
            }
        }

        // Rien à tracer
        if (dataset.getSeriesCount() == 0) return;

        String category = fast ? "FAST (≤ O(n log n))" : "SLOW (O(n²))";

        JFreeChart chart = ChartFactory.createXYLineChart(
                "Performance des tris " + category + " (" + dataType + ")",
                "Taille du tableau",
                "Temps moyen (ms)",
                dataset
        );

        NumberAxis xAxis = (NumberAxis) chart.getXYPlot().getDomainAxis();
        xAxis.setStandardTickUnits(NumberAxis.createIntegerTickUnits());

        NumberAxis yAxis = (NumberAxis) chart.getXYPlot().getRangeAxis();
        yAxis.setAutoRangeIncludesZero(true);
        yAxis.setStandardTickUnits(NumberAxis.createStandardTickUnits());

        String fileName = "sorting_" + dataType + "_" + (fast ? "FAST" : "SLOW") + ".png";

        styleChart(chart, dataset);

        ChartUtils.saveChartAsPNG(
                new File(OUTPUT_DIR + fileName),
                chart,
                1100,
                750
        );

        System.out.println("Courbe générée : " + OUTPUT_DIR + fileName);
    }

    private static void styleChart(JFreeChart chart, XYSeriesCollection dataset) {

        XYPlot plot = chart.getXYPlot();
        XYLineAndShapeRenderer renderer = new XYLineAndShapeRenderer();

        // Fond
        plot.setBackgroundPaint(Color.WHITE);
        plot.setRangeGridlinePaint(Color.LIGHT_GRAY);
        plot.setDomainGridlinePaint(Color.LIGHT_GRAY);

        // Police
        chart.getTitle().setFont(new Font("SansSerif", Font.BOLD, 16));
        plot.getDomainAxis().setLabelFont(new Font("SansSerif", Font.BOLD, 13));
        plot.getRangeAxis().setLabelFont(new Font("SansSerif", Font.BOLD, 13));

        // Palette sombre
        Map<String, Color> colors = Map.of(
            "QuickSort Hybrid (Median of Three + Insertion)", Color.BLACK,
            "MergeSort", new Color(0, 0, 139),
            "HeapSort", new Color(139, 0, 0),
            "CountingSort (Adaptive)", new Color(0, 100, 0),
            "RadixSort (LSD, base 10)", new Color(75, 0, 130),
            "BucketSort", new Color(101, 67, 33),
            "InsertionSort", new Color(0, 51, 102),
            "SelectionSort", new Color(128, 0, 32),
            "BubbleSort (Optimized)", new Color(64, 64, 64)
        );

        for (int i = 0; i < dataset.getSeriesCount(); i++) {
            String name = dataset.getSeriesKey(i).toString();

            renderer.setSeriesPaint(i, colors.getOrDefault(name, Color.DARK_GRAY));
            renderer.setSeriesStroke(i, new BasicStroke(2.5f));

            // pas de points → courbes lisibles
            renderer.setSeriesShapesVisible(i, false);

        }

        plot.setRenderer(renderer);
    }

}
