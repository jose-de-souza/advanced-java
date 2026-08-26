import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.LongAccumulator;
import java.util.concurrent.atomic.LongAdder;

public final class EventProcessorExample {
    record Event(String id, String payload) {}
    record Result(String id, String status, int attempts) {}

    static final class Metrics {
        final LongAdder accepted = new LongAdder();
        final LongAdder succeeded = new LongAdder();
        final LongAdder retried = new LongAdder();
        final LongAccumulator peakInFlight = new LongAccumulator(Long::max, 0);
    }

    static final class EventProcessor implements AutoCloseable {
        private final Semaphore admission;
        private final java.util.concurrent.ExecutorService executor;
        private final ConcurrentHashMap<String, Integer> attempts = new ConcurrentHashMap<>();
        private final LongAdder inFlight = new LongAdder();
        final Metrics metrics = new Metrics();

        EventProcessor(int maximumConcurrency) {
            admission = new Semaphore(maximumConcurrency);
            executor = Executors.newVirtualThreadPerTaskExecutor();
        }

        Future<Result> submit(Event event) {
            metrics.accepted.increment();
            return executor.submit(process(event));
        }

        private Callable<Result> process(Event event) {
            return () -> {
                admission.acquire();
                inFlight.increment();
                metrics.peakInFlight.accumulate(inFlight.sum());
                try {
                    for (int attempt = 1; attempt <= 2; attempt++) {
                        int observed = attempts.merge(event.id(), 1, Integer::sum);
                        if (!event.id().equals("E-2") || observed > 1) {
                            metrics.succeeded.increment();
                            return new Result(event.id(), "PROCESSED", attempt);
                        }
                        metrics.retried.increment();
                    }
                    return new Result(event.id(), "FAILED", 2);
                } finally {
                    inFlight.decrement();
                    admission.release();
                }
            };
        }

        @Override public void close() { executor.close(); }
    }

    public static void main(String[] args) throws Exception {
        List<Result> results = new ArrayList<>();
        try (var processor = new EventProcessor(2)) {
            var futures = List.of(
                    processor.submit(new Event("E-1", "order-created")),
                    processor.submit(new Event("E-2", "payment-authorized")),
                    processor.submit(new Event("E-3", "shipment-requested")));
            for (var future : futures) results.add(future.get());
            results.forEach(System.out::println);
            System.out.printf("accepted=%d succeeded=%d retries=%d peak<=2=%s%n",
                    processor.metrics.accepted.sum(), processor.metrics.succeeded.sum(),
                    processor.metrics.retried.sum(), processor.metrics.peakInFlight.get() <= 2);
        }
    }
}
