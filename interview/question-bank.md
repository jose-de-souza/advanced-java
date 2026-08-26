# Question Bank and Model Answers

## Language and APIs

**Senior:** Why are generic collections invariant?

**Model answer:** Allowing `List<Integer>` as `List<Number>` would permit insertion of a `Double`. Wildcards provide constrained use-site variance: producers extend and consumers super.

**Staff:** A public API returns `List<ConcreteEvent>`. How would you evolve it?

**Model answer:** First clarify whether callers mutate, depend on order, or serialize the concrete type. Introduce an abstraction or immutable projection compatibly, instrument adoption, support adapters, and remove the concrete contract only at an explicit compatibility boundary.

## JVM and Memory

**Senior:** What makes an object eligible for garbage collection?

**Model answer:** It is unreachable from GC roots through strong references. Scope exit and assigning `null` are neither necessary nor sufficient by themselves.

**Staff:** Latency regressed after doubling heap size. Why?

**Model answer:** A larger heap can reduce collection frequency but increase live-set scan or relocation work and hide retention. Compare allocation rate, live set, pause phases, collector telemetry, container limits, and p99 under equivalent load.

## Java Memory Model

**Senior:** What does happens-before guarantee?

**Model answer:** Writes before one synchronization action become visible to reads after its matching action, with specified ordering. It does not imply wall-clock scheduling order.

**Staff:** Would you approve a custom lock-free queue?

**Model answer:** Only with a demonstrated need unavailable in proven libraries, a linearizability and progress argument, reclamation/ABA analysis, stress testing, benchmarks, and named long-term ownership.

## Concurrency

**Senior:** Why can `ConcurrentHashMap.get` followed by `put` race?

**Model answer:** Each operation is thread-safe, but their composition is not atomic. Use `compute`, `putIfAbsent`, or external synchronization according to side-effect constraints.

**Staff:** How should virtual-thread services handle overload?

**Model answer:** Bound each scarce resource independently, propagate deadlines and cancellation, reject or shed work before queues become unbounded, and expose saturation metrics. Cheap threads do not create downstream capacity.

## Performance and Operations

**Senior:** JFR versus heap dump?

**Model answer:** JFR is continuous/event-oriented evidence for CPU, allocation, locks, GC, and I/O at manageable overhead. A heap dump is a heavyweight object-graph snapshot for retention analysis and may pause the process and expose secrets.

**Staff:** A benchmark shows a 20% local gain but production is unchanged. Why?

**Model answer:** The optimized code may not dominate end-to-end latency, workload distributions may differ, or queues/network/downstreams may mask it. Validate profile share, production path coverage, tail behavior, and capacity cost.

## Security

**Senior:** Why is deserializing untrusted Java objects dangerous?

**Model answer:** Object construction and gadget chains can execute behavior before validation. Prefer constrained formats and strict schemas; filter legacy streams and minimize reachable classes.

**Staff:** A critical library vulnerability has no patch. What do you do?

**Model answer:** Establish exploitability and exposure, contain the path with configuration or compensating controls, monitor attempts, evaluate replacement/fork risk, communicate residual risk, and define an owned removal timeline.
