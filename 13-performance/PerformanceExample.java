import java.util.stream.IntStream;

public final class PerformanceExample {
    static long sumLoop(int limit) {
        long result = 0;
        for (int index = 0; index < limit; index++) result += index;
        return result;
    }

    public static void main(String[] args) {
        for (int iteration = 0; iteration < 10_000; iteration++) sumLoop(1_000);
        long started = System.nanoTime();
        long result = IntStream.range(0, 100).mapToLong(ignored -> sumLoop(10_000)).sum();
        long elapsed = System.nanoTime() - started;
        System.out.println("result=" + result);
        System.out.println("elapsed-positive=" + (elapsed > 0));
        System.out.println("Use JMH for conclusions; this is only instrumentation practice.");
    }
}
