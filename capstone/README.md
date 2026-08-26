# Concurrent Event Processor Capstone

## Mission

Evolve `EventProcessorExample` into a production-shaped event processor with immutable messages, virtual-thread task isolation, bounded downstream concurrency, explicit retries, metrics, and graceful shutdown.

```mermaid
flowchart LR
    E[Events] --> V[Virtual thread tasks]
    V --> A[Admission semaphore]
    A --> H[Handler]
    H -->|transient failure| R[Bounded retry]
    H --> M[Metrics]
    H --> O[Results]
```

## Current Guarantees

- Three accepted events produce three results.
- Event `E-2` fails once and succeeds on its bounded retry.
- No more than two handlers enter the protected region.
- Closing the processor waits for submitted tasks and rejects future ownership ambiguity.

Run `EventProcessorExample`. The ordered `Future` collection makes displayed results deterministic even though execution is concurrent.

## Engineering Exercises

1. Extract `EventHandler`, `RetryPolicy`, and `MetricsSink` ports without losing ownership clarity.
2. Add deadlines and propagate interruption through every wait.
3. Replace immediate retry with injected scheduling and jitter that is deterministic in tests.
4. Add idempotency storage and define behavior for duplicate event IDs.
5. Add a bounded input queue or rejection policy and expose saturation metrics.
6. Record a JFR under load and identify allocation, parking, and pinning behavior.
7. Implement graceful shutdown states: accepting, draining, and terminated.

## Staff Interview

**Prompt:** Throughput doubles, the downstream payment system permits only 50 concurrent requests, and retries are amplifying an outage. Redesign and migrate this processor.

**Strong answer:** Separate cheap task concurrency from payment admission, apply deadlines and retry budgets, add jitter/circuit breaking only from measured failure semantics, shed work before memory grows, preserve idempotency, expose queue/admission/retry metrics, and stage the migration with canaries and rollback.

**Follow-ups:** Where is the linearization point for accepting an event? What is graceful shutdown after acceptance but before durable completion? Which metrics distinguish saturation from downstream latency? How do duplicate deliveries interact with retries?

## Completion Standard

Explain every happens-before edge, prove the concurrency bound, demonstrate cancellation, profile representative load, document failure semantics, and defend the migration using the interview rubric.
