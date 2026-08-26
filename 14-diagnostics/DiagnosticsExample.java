import java.lang.management.ManagementFactory;
import java.util.concurrent.CountDownLatch;

public final class DiagnosticsExample {
    public static void main(String[] args) throws Exception {
        Object left = new Object();
        Object right = new Object();
        var entered = new CountDownLatch(2);
        var proceed = new CountDownLatch(1);
        Thread first = deadlocker("deadlock-left", left, right, entered, proceed);
        Thread second = deadlocker("deadlock-right", right, left, entered, proceed);
        entered.await();
        proceed.countDown();
        long deadline = System.nanoTime() + 2_000_000_000L;
        long[] ids;
        do {
            ids = ManagementFactory.getThreadMXBean().findDeadlockedThreads();
            Thread.onSpinWait();
        } while (ids == null && System.nanoTime() < deadline);
        System.out.println("deadlocked-threads=" + (ids == null ? 0 : ids.length));
        System.exit(ids != null && ids.length == 2 ? 0 : 1);
    }

    private static Thread deadlocker(String name, Object first, Object second,
            CountDownLatch entered, CountDownLatch proceed) {
        var thread = Thread.ofPlatform().name(name).daemon().unstarted(() -> {
            synchronized (first) {
                entered.countDown();
                try { proceed.await(); } catch (InterruptedException failure) {
                    Thread.currentThread().interrupt();
                    return;
                }
                synchronized (second) { }
            }
        });
        thread.start();
        return thread;
    }
}
