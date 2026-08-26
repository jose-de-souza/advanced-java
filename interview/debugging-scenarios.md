# JVM and Concurrency Debugging Scenarios

## Scenario 1: CPU Spike

Traffic is flat, CPU reaches 95%, and latency rises. Three thread dumps show the same threads in a regex matcher.

**Senior answer:** Capture a CPU profile, identify input and pattern, test catastrophic backtracking, constrain input, and replace or bound the regex. Thread dumps suggest a hypothesis; repeated profiles establish resource share.

**Staff answer:** Mitigate through rate/input limits or rollback, assess abuse, add pattern safety checks and CPU budgets, and improve endpoint-level saturation telemetry.

## Scenario 2: Heap Growth

Old generation grows after each deployment. Histogram growth is dominated by application class metadata and loader-owned caches.

**Senior answer:** Suspect class-loader retention; use a heap dump and dominator paths to find GC roots such as threads, thread locals, static registries, or unde-registered drivers.

**Staff answer:** Stop repeated redeploy amplification, define component lifecycle cleanup, test unloadability, and decide whether process replacement is the safer deployment model.

## Scenario 3: Stalled Virtual Threads

Thread count is high, CPU is low, database latency rises, and the pool is exhausted.

**Senior answer:** Virtual threads are waiting on a scarce connection pool. Inspect acquisition stacks and pool metrics; bound admission and fix connection duration/leaks.

**Staff answer:** Set deadlines and capacity budgets, align admission with database throughput, shed load, and prevent retries from multiplying pressure.

## Scenario 4: Deadlock

`ThreadMXBean.findDeadlockedThreads()` returns two IDs.

**Senior answer:** Inspect owned/waited monitors, establish the lock-order cycle, and enforce one global acquisition order or remove nested ownership.

**Staff answer:** Mitigate affected instances, assess data consistency, redesign the ownership boundary, add stress coverage and lock-wait telemetry, and document the invariant.
