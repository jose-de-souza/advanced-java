# Reflection and Runtime Extensibility

## Intent

Build explicit runtime extension boundaries with annotations, reflection, method handles, proxies, or service providers while retaining encapsulation and diagnosability.

```mermaid
flowchart LR
    C[Caller] --> L[Lookup]
    L --> H[MethodHandle]
    H --> T[Typed target method]
```

## Mechanics and Experiment

Reflection describes and invokes members dynamically. Method handles provide typed, composable invocation primitives used by language runtimes. `ServiceLoader` discovers implementations declared through provider metadata. Run `RuntimeExtensibilityExample`.

## Responsibilities and Flow

The host defines a narrow extension contract. Lookup enforces access rules. Providers own implementation behavior and deployment metadata. The boundary validates types and reports discovery failures with context.

## Failure Modes

Deep reflection couples code to private structure and is constrained by modules. Class-loader mismatches make identical class names type-incompatible. Proxy exception wrapping and annotation retention are frequent surprises.

## Interview Clinic

**Senior question:** Reflection versus method handles? **Answer:** Reflection is object-oriented metadata and general invocation; method handles are strongly typed invocation objects designed for composition and JVM optimization.

**Staff question:** How do you design a plugin boundary? **Answer:** Version a minimal SPI, isolate loaders and failures, validate capabilities, define lifecycle and security constraints, and test compatibility across provider versions.

**Weak answer:** "Reflection bypasses access control." Modern Java access checks and module encapsulation apply unless explicitly opened.

**Evaluation signals:** Senior candidates know access and invocation mechanics; Staff candidates address isolation, compatibility, startup, security, and observability.
