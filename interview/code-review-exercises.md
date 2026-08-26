# Code Review Exercises

## Exercise 1: Unsafe Publication

```java
final class Registry {
    static Registry instance;
    final Map<String, String> values = new HashMap<>();
    Registry() { instance = this; values.put("mode", "live"); }
}
```

**Findings:** `this` escapes before construction completes; another thread may observe incomplete state. Mutable public state also violates ownership. Construct privately, publish through class initialization, locking, or a volatile handoff, and expose immutable/query operations.

## Exercise 2: Compound Race

```java
if (!cache.containsKey(key)) {
    cache.put(key, load(key));
}
```

**Findings:** A concurrent map does not make this sequence atomic. `computeIfAbsent` can help, but mapping functions may execute more than once or block map progress; external I/O may require futures, deduplication, and explicit failure eviction.

## Exercise 3: Lost Cancellation

```java
try {
    queue.take();
} catch (InterruptedException ignored) {
}
```

**Findings:** The code consumes cancellation and may prevent shutdown. Propagate the exception or restore interruption with `Thread.currentThread().interrupt()` and exit the operation.

## Staff Extension

For each review, state severity, user impact, a minimal correction, a long-term design improvement, validation strategy, and rollout risk. Avoid rewriting unrelated code.
