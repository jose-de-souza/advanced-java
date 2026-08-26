# Java Memory Model

## Intent

Reason precisely about visibility, ordering, atomicity, safe publication, and happens-before rather than relying on timing or processor folklore.

```mermaid
sequenceDiagram
    participant W as Writer
    participant V as volatile ready
    participant R as Reader
    W->>W: payload = 42
    W->>V: write true
    R->>V: read true
    V-->>R: happens-before
    R->>R: observe payload 42
```

## Mechanics and Experiment

A volatile write happens-before a later read of that value, making prior writes visible. It does not make compound actions atomic. Run `MemoryModelExample`; remove `volatile` and recognize that any observed outcome is not a portable correctness argument.

## Responsibilities and Flow

Writers publish through a synchronization action. Readers acquire through its matching action. Thread start/join, monitor unlock/lock, volatile access, and concurrent utilities establish documented ordering.

## Failure Modes

Data races permit stale observations. `volatile count++` loses updates. Escaping `this` during construction undermines final-field publication guarantees. Double-checked locking requires a volatile field.

## Interview Clinic

**Senior question:** Does `volatile` make `count++` thread-safe? **Short answer:** No; visibility and ordering do not make the read-modify-write atomic.

**Staff question:** How do you review a lock-free algorithm? **Answer:** Identify linearization points, required happens-before edges, progress guarantee, ABA/reclamation risks, and prove behavior under every legal interleaving before benchmarking.

**Weak answer:** "Volatile writes go straight to RAM." The JMM specifies observable ordering, not a literal hardware storage path.

**Evaluation signals:** Senior candidates name happens-before edges; Staff candidates reason about proofs, ownership, and maintainability versus lock-free complexity.
