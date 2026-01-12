package benchmark;

public class BenchmarkConfig {

    // Tailles des tableaux
    public final int[] sizes;

    // Nombre de répétitions par taille
    public final int repetitions;

    // Nombre d'exécutions de chauffe JVM
    public final int warmupRuns;

    // Domaine de valeurs (pour Counting / Radix / Bucket)
    public final int valueBound;

    public BenchmarkConfig(
            int[] sizes,
            int repetitions,
            int warmupRuns,
            int valueBound
    ) {
        this.sizes = sizes;
        this.repetitions = repetitions;
        this.warmupRuns = warmupRuns;
        this.valueBound = valueBound;
    }
}
