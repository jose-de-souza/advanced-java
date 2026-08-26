# Concurrency

## Intent

Protect invariants with ownership, confinement, locks, atomics, or concurrent collections while minimizing shared mutable state.

```mermaid
flowchart LR
    T1[Thread 1] --> M[ConcurrentHashMap]
    T2[Thread 2] --> M
    M --> A[LongAdder cells]
    A --> S[Aggregate sum]
```

## Mechanics and Experiment

Locks protect multi-variable invariants; atomics support single-value linearizable transitions; concurrent collections compose thread-safe operations. `LongAdder` spreads hot updates but `sum()` is not an atomic snapshot. Run `ConcurrencyExample`.

## Responsibilities and Flow

The map safely installs counters, adders absorb contention, and joining threads establishes completion before the final read. The application defines whether an approximate intermediate sum is acceptable.

## Failure Modes

Check-then-act sequences remain unsafe across individually thread-safe calls. Inconsistent lock ordering deadlocks. Blocking while holding locks amplifies contention. Unbounded executors convert overload into memory pressure.

## Interview Clinic

**Senior question:** `AtomicLong` or `LongAdder`? **Answer:** `AtomicLong` provides linearizable reads and updates; `LongAdder` favors high-contention statistics where exact instantaneous reads are unnecessary.

**Staff question:** How do you reduce contention in a shared subsystem? **Answer:** Measure first, then consider partitioned ownership, batching, immutable snapshots, reduced critical sections, or eliminating sharing before introducing exotic synchronization.

**Weak answer:** "Concurrent collections make compound workflows safe." Only their specified individual and compound methods are atomic.

**Evaluation signals:** Senior candidates preserve invariants; Staff candidates connect contention, capacity, fairness, and operational behavior.
