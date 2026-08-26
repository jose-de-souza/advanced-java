# Memory and Garbage Collection

## Intent

Reason from reachability and allocation behavior, then use measurements to select or tune a collector for throughput, latency, and footprint goals.

```mermaid
flowchart TD
    R[GC roots] --> L[Live object graph]
    L --> Y[Young survivors]
    Y --> O[Old generation]
    U[Unreachable objects] --> C[Collector reclaims]
```

## Core Mechanics

An object is collectible when unreachable from GC roots, not when a method ends. Young-generation collection exploits generational behavior. G1 balances regions and pauses; ZGC and Shenandoah move more work concurrently for low pauses. Escape analysis may eliminate allocations, but it is an optimization rather than a language guarantee.

## Experiment

Run `MemoryExample`. The first result is guaranteed by strong reachability; the second deliberately demonstrates that eligibility does not imply immediate collection. Use JFR or `jcmd` for real allocation evidence.

## Responsibilities and Flow

Application references determine liveness. The allocator supplies memory quickly, usually through thread-local buffers. The collector traces roots, reclaims space, and sometimes relocates live objects.

## Interview Clinic

**Senior question:** Can Java have memory leaks?

**Answer:** Yes. A leak is unwanted retention of reachable objects, often through caches, listeners, thread locals, queues, or class loaders.

**Staff question:** How do you choose a collector?

**Answer:** Start from measured pause, throughput, footprint, heap-size, and operational constraints; reproduce representative load and compare tail distributions rather than folklore.

**Weak answer:** "Call `System.gc()` to free memory." It is only a request and often masks retention or capacity problems.

**Evaluation signals:** Senior candidates reason about roots and retention. Staff candidates connect collector choice to SLOs, deployment limits, and evidence.
