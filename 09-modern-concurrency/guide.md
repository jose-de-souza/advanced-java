# Modern Concurrency

## Intent

Use virtual threads for abundant blocking tasks while bounding scarce downstream resources and preserving cancellation and failure structure.

```mermaid
flowchart LR
    R[Many requests] --> V[Virtual thread per task]
    V --> S[Semaphore admission]
    S --> D[Scarce downstream]
```

## Mechanics and Experiment

Virtual threads reduce the cost of waiting; they do not increase database connections, remote capacity, CPU, or memory budgets. Run `ModernConcurrencyExample`: five tasks use virtual threads while only two may enter the bounded section.

## Responsibilities and Flow

The executor owns task lifecycles. Admission control protects scarce capacity. Each task releases permits in `finally`. Callers propagate interruption rather than treating it as an ordinary failure.

## Failure Modes

Unbounded fan-out overloads dependencies. Long CPU-bound work gains little from virtual threads. Pinning can reduce scalability when blocking inside `synchronized` or native regions. `CompletableFuture` chains can lose cancellation context.

## Interview Clinic

**Senior question:** Do virtual threads remove the need for pools? **Answer:** They remove the need to pool threads as scarce resources, but downstream concurrency still needs explicit limits.

**Staff question:** How would you migrate a thread-pool service? **Answer:** Measure waiting versus CPU work, replace thread scarcity with resource-specific admission controls, preserve context/cancellation, load test dependencies, and watch pinning and tail latency.

**Weak answer:** "Virtual threads make everything faster." They primarily improve scalable blocking concurrency, not per-task CPU speed.

**Evaluation signals:** Senior candidates distinguish threads from resources; Staff candidates design overload, cancellation, observability, and migration strategy.
