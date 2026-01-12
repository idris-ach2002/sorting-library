package experimentation;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartUtils;
import org.jfree.chart.JFreeChart;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;

import java.io.File;

/**
 * Graphe des complexités théoriques normalisées
 */
public class PlotTheoreticalComplexities {

    private static final String OUTPUT_PNG =
            "out/plots/theoretical_complexities.png";

    public static void main(String[] args) throws Exception {

        XYSeries linear = new XYSeries("O(n)");
        XYSeries nLogN = new XYSeries("O(n log n)");
        XYSeries quadratic = new XYSeries("O(n²)");

        int maxN = 100_000;

        double maxLinear = maxN;
        double maxNLogN = maxN * log2(maxN);
        double maxQuadratic = (double) maxN * maxN;

        for (int n = 1_000; n <= maxN; n += 1_000) {

            linear.add(n, n / maxLinear);
            nLogN.add(n, (n * log2(n)) / maxNLogN);
            quadratic.add(n, ((double) n * n) / maxQuadratic);
        }

        XYSeriesCollection dataset = new XYSeriesCollection();
        dataset.addSeries(linear);
        dataset.addSeries(nLogN);
        dataset.addSeries(quadratic);

        JFreeChart chart = ChartFactory.createXYLineChart(
                "Complexités théoriques normalisées",
                "Taille n",
                "Valeur normalisée",
                dataset
        );

        ChartUtils.saveChartAsPNG(
                new File(OUTPUT_PNG),
                chart,
                1000,
                700
        );

        System.out.println("Courbe théorique générée : " + OUTPUT_PNG);
    }

    private static double log2(double n) {
        return Math.log(n) / Math.log(2);
    }
}
