# Performance Engineering

## Intent

Turn performance work into hypothesis, representative measurement, profile evidence, controlled change, and regression protection.

```mermaid
flowchart LR
    S[SLO and workload] --> B[Baseline]
    B --> P[Profile CPU allocation locks]
    P --> H[Hypothesis]
    H --> C[One change]
    C --> V[Validate distributions]
```

## Mechanics and Experiment

JIT warmup, dead-code elimination, constant folding, GC, CPU frequency, and contention invalidate naive timing. Run `PerformanceExample` only to inspect instrumentation; use JMH for microbenchmarks and JFR/async-profiler for application evidence.

## Responsibilities and Flow

SLOs define relevant latency and throughput. Benchmarks model workloads and consume results. Profilers identify where resources go. Production telemetry verifies that local gains matter end to end.

## Failure Modes

Averages hide tail latency. Optimizing cold code wastes effort. Allocation reduction can increase retained memory. Microbenchmarks omit queues, caches, networks, and coordinated omission.

## Interview Clinic

**Senior question:** Why is a `nanoTime` loop not a reliable benchmark? **Answer:** It may omit warmup/forks, permit dead-code elimination, and mix JIT, GC, and environmental noise with measured work.

**Staff question:** A release raises p99 but lowers mean latency; what next? **Answer:** Segment by endpoint and instance, correlate queues/GC/CPU/downstreams, compare distributions and load, form a causal hypothesis, and roll back if the SLO risk exceeds diagnostic value.

**Weak answer:** "Streams are slower than loops." Performance depends on pipeline, boxing, optimization, data size, and workload; measure the relevant case.

**Evaluation signals:** Senior candidates use JMH and profiles correctly; Staff candidates tie performance decisions to SLOs, capacity, rollout, and cost.
