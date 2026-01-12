package benchmark;

public record BenchmarkResult(
        String algorithm,
        String dataType,
        int size,
        double averageTimeMs
) {
    public String toCSV() {
        return algorithm + "," + dataType + "," + size + "," + averageTimeMs;
    }
}
