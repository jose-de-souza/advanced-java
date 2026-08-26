import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

public final class ModernConcurrencyExample {
    public static void main(String[] args) throws Exception {
        var admission = new Semaphore(2);
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            var tasks = java.util.stream.IntStream.rangeClosed(1, 5)
                    .mapToObj(id -> executor.submit(() -> {
                        admission.acquire();
                        try { return "event-" + id; }
                        finally { admission.release(); }
                    })).toList();
            for (var task : tasks) System.out.println(task.get());
        }
    }
}
