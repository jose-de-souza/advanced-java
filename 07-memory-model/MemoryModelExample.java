import java.util.concurrent.CountDownLatch;

public final class MemoryModelExample {
    private static int payload;
    private static volatile boolean ready;

    public static void main(String[] args) throws InterruptedException {
        var observed = new int[1];
        var done = new CountDownLatch(1);
        Thread reader = Thread.ofPlatform().start(() -> {
            while (!ready) Thread.onSpinWait();
            observed[0] = payload;
            done.countDown();
        });
        payload = 42;
        ready = true;
        done.await();
        reader.join();
        System.out.println("observed=" + observed[0]);
    }
}
