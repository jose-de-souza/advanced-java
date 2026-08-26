# JVM Execution Model

## Intent

Understand how source becomes bytecode, classes move through loading/linking/initialization, and hot methods are optimized and sometimes deoptimized.

```mermaid
flowchart LR
    S[Java source] --> B[Bytecode]
    B --> L[Load]
    L --> K[Link: verify prepare resolve]
    K --> I[Initialize]
    I --> J[Interpret and JIT]
    J --> D[Deoptimize if assumptions fail]
```

## Mechanics and Experiment

Loading creates a `Class` representation; linking verifies bytecode and prepares static storage; initialization executes static initializers on first active use. Run `JvmExecutionExample`, then inspect `javap -c -v JvmExecutionExample`.

## Responsibilities and Flow

Class loaders define namespaces and delegation. The verifier protects JVM invariants. The interpreter gathers profiles; tiered JIT compilers optimize hot paths using speculative assumptions.

## Failure Modes

Static initialization cycles produce surprising defaults or `ExceptionInInitializerError`. Loader leaks retain entire class graphs. Microbenchmarks can measure constant-folded or dead code rather than intended work.

## Interview Clinic

**Senior question:** What is the difference between loading and initialization? **Short answer:** Loading creates the runtime class representation; initialization executes class initialization methods and static assignments.

**Deep answer:** A class may be loaded and linked without initialization. Active uses such as constructing an instance or reading a non-constant static field trigger initialization with synchronization guarantees.

**Staff question:** Why can the JVM deoptimize compiled code? **Answer:** JIT compilation speculates from runtime profiles, such as monomorphic call sites. New classes or changed profiles can invalidate assumptions, returning execution to less optimized code.

**Weak answer:** "Java is interpreted" or "Java is compiled." HotSpot uses bytecode interpretation plus adaptive compilation.

**Evaluation signals:** Senior candidates explain lifecycle and bytecode; Staff candidates connect class loading and JIT behavior to startup, plugins, latency, and incidents.
# JVM Execution Model

## Intent

Understand class loading, linking, initialization, bytecode execution, JIT compilation, inlining, and deoptimization well enough to explain behavior and diagnose surprises.

```mermaid
flowchart LR
    S[Source] --> B[Bytecode]
    B --> L[Load]
    L --> K[Link]
    K --> I[Initialize]
    I --> T[Interpret]
    T --> J[JIT compile]
    J --> D[Deoptimize if assumptions fail]
```

## Core Mechanics

Loading creates a class representation; linking verifies, prepares, and may resolve symbolic references; initialization executes static initializers on first active use. HotSpot profiles execution and compiles hot paths under guarded assumptions, then deoptimizes if assumptions become invalid.

## Experiment

Run `JvmExecutionExample`; loading with initialization disabled produces no initializer output until active field access. Use `javap -c -v JvmExecutionExample` to inspect constant-pool references and bytecode.

## Responsibilities and Flow

Class loaders establish namespaces and delegation. The verifier enforces bytecode safety. The interpreter gathers profiles; tiered compilers optimize hot methods while preserving observable Java semantics.

## Interview Clinic

**Senior question:** Are classes initialized when loaded?

**Answer:** Not necessarily. Loading, linking, and initialization are distinct; initialization occurs on specified active uses.

**Staff question:** Why can a harmless deployment change alter latency?

**Answer:** Classpath shape, profile warmup, compilation thresholds, inlining decisions, code cache pressure, and changed call-site polymorphism can alter generated code.

**Weak answer:** "Java is interpreted" or "Java is compiled." It is compiled to bytecode and typically interpreted plus adaptively JIT-compiled.

**Evaluation signals:** Senior candidates explain initialization and JIT basics. Staff candidates connect runtime adaptation to cold starts and tail latency.
