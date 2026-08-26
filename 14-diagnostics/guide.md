# Production Diagnostics

## Intent

Diagnose CPU, memory, lock, latency, and failure incidents from runtime evidence while preserving the system long enough to learn safely.

```mermaid
flowchart LR
    A[Alert and timeline] --> E[Low-risk evidence]
    E --> T[Thread dump JFR metrics]
    T --> H[Hypothesis]
    H --> M[Mitigate]
    M --> R[Reproduce and prevent]
```

## Mechanics and Experiment

Thread dumps expose states, stacks, and lock ownership; heap histograms and dumps expose retention; JFR correlates CPU, allocation, locks, GC, and I/O. Run `DiagnosticsExample`, which deliberately creates daemon-thread deadlock and detects it through `ThreadMXBean`.

## Responsibilities and Flow

Responders establish a timeline, preserve evidence, limit blast radius, and separate mitigation from root-cause claims. Runtime tools inspect the target with measured overhead.

## Failure Modes

One thread dump is a snapshot, not a trend. Heap dumps can pause services and contain secrets. CPU saturation may be useful work, spinning, GC, lock convoying, or native code. Restarting before evidence destroys causal clues.

## Interview Clinic

**Senior question:** How do you investigate high CPU? **Answer:** Confirm process and host metrics, capture repeated thread/CPU profiles, identify consistently hot stacks, correlate with traffic, GC, locks, and recent changes.

**Staff question:** What is your first priority during an incident? **Answer:** Protect users and contain blast radius while preserving enough low-risk evidence to guide mitigation; certainty can follow stabilization.

**Weak answer:** "Take a heap dump for any Java incident." Select evidence matching the symptom and understand collection cost and data sensitivity.

**Evaluation signals:** Senior candidates choose correct tools; Staff candidates manage risk, communication, evidence quality, and systemic prevention.
