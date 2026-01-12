package util;

public final class Timer {

    private Timer() {}

    public static long measure(Runnable task) {
        long start = System.nanoTime();
        task.run();
        return System.nanoTime() - start;
    }
}
