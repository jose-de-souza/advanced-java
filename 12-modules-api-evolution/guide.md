# Modules and API Evolution

## Intent

Encapsulate implementation, express dependencies, and evolve public contracts with explicit source, binary, behavioral, and serialization compatibility decisions.

```mermaid
flowchart LR
    A[Consumer module] -->|requires| P[Public API package]
    P --> I[Unexported implementation]
    N[New API version] --> C[Compatibility analysis]
```

## Mechanics and Experiment

JPMS modules declare `requires`, `exports`, `opens`, `uses`, and `provides`. Export controls compilation and ordinary access; open controls deep reflection. Run `ApiEvolutionExample`: a default interface method can add behavior without forcing an existing implementation to define a method, though semantic compatibility still requires review.

## Responsibilities and Flow

Module descriptors define architectural visibility. API owners preserve documented contracts. Consumers depend on exported abstractions, while adapters absorb migrations and deprecated paths.

## Failure Modes

Adding abstract interface methods breaks implementers. Changing return types, generic signatures, defaults, exceptions, or timing can break source or behavior even if binaries link. Split packages and automatic modules complicate migration.

## Interview Clinic

**Senior question:** `exports` versus `opens`? **Answer:** `exports` allows compile-time and ordinary runtime access to public types; `opens` allows reflective access, optionally to selected modules.

**Staff question:** How do you retire a shared API? **Answer:** Inventory consumers, publish replacement semantics, provide adapters and telemetry, deprecate with a deadline, test binary compatibility, stage rollout, then remove in a major compatibility boundary.

**Weak answer:** "Semantic versioning guarantees compatibility." It communicates intent; tooling, tests, and consumer evidence verify reality.

**Evaluation signals:** Senior candidates distinguish compatibility dimensions; Staff candidates design migrations across organizational and deployment boundaries.
