import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.LongAdder;
import java.util.stream.IntStream;

public final class ConcurrencyExample {
    public static void main(String[] args) throws InterruptedException {
        var counts = new ConcurrentHashMap<String, LongAdder>();
        var threads = IntStream.range(0, 4)
                .mapToObj(index -> Thread.ofPlatform().start(() ->
                        IntStream.range(0, 1_000).forEach(ignored ->
                                counts.computeIfAbsent("orders", key -> new LongAdder()).increment())))
                .toList();
        for (var thread : threads) thread.join();
        System.out.println("orders=" + counts.get("orders").sum());
    }
}
