# Modern Java Modeling

## Intent

Model closed alternatives with sealed types, immutable data with records, and exhaustive behavior with pattern-matching `switch`.

```mermaid
classDiagram
    class PaymentResult
    <<sealed>> PaymentResult
    class Approved
    class Declined
    PaymentResult <|.. Approved
    PaymentResult <|.. Declined
```

## Mechanics and Experiment

Records generate accessors, value equality, hashing, and display methods; they do not guarantee deep immutability. Sealed hierarchies constrain direct subtypes. Run `ModernModelingExample` and add a `Pending` subtype: compilation identifies every non-exhaustive decision.

## Responsibilities and Flow

The hierarchy defines possible states. Each record carries state-specific data. Exhaustive consumers translate each alternative without default branches that hide new cases.

## Failure Modes

Records containing mutable lists remain mutable through aliases. Large switches distributed across the system may indicate behavior belongs on polymorphic types. Sealing across module/package boundaries requires deliberate deployment structure.

## Interview Clinic

**Senior question:** Are records immutable? **Short answer:** Their fields are final and references cannot be reassigned, but referenced objects may remain mutable.

**Deep answer:** Defensive copies and immutable element types are required for deep immutability. Canonical constructors enforce invariants before instances escape.

**Staff question:** When would you choose a sealed algebraic model over classic polymorphism? **Answer:** Use it when alternatives are deliberately closed and consumers need exhaustive decisions. Prefer polymorphic dispatch when behavior evolves independently or third parties must extend the model.

**Weak answer:** "Records replace all POJOs." Entities, mutable lifecycle objects, framework proxies, and encapsulated behavior can require ordinary classes.

**Evaluation signals:** Senior candidates distinguish shallow and deep immutability; Staff candidates reason about evolution ownership and compatibility.
# Modern Java Modeling

## Intent

Use records, sealed hierarchies, and exhaustive pattern matching to encode closed alternatives and immutable values.

```mermaid
classDiagram
    class Payment
    class Card
    class BankTransfer
    class Rejected
    Payment <|.. Card
    Payment <|.. BankTransfer
    Payment <|.. Rejected
```

## Core Mechanics

Records provide transparent value carriers, not automatic deep immutability. Sealed types control direct implementations. Exhaustive switches turn a newly permitted subtype into a compile-time prompt at every decision point.

## Experiment

Run `ModelingExample`, then add a permitted `Cash` subtype without updating `describe`. The compiler identifies the incomplete decision.

## Responsibilities and Flow

Each subtype owns valid data for one state. The sealed root owns the universe of alternatives. Pattern matching deconstructs values and routes them through exhaustive behavior.

## Interview Clinic

**Senior question:** Is a record immutable?

**Answer:** Its component fields are final and references cannot be reassigned, but referenced objects may remain mutable unless defensively copied.

**Staff question:** When is sealing a public API harmful?

**Answer:** When external extension is intentional or unknown consumers need implementation freedom. Sealing is a compatibility commitment about who may participate.

**Weak answer:** "Records replace all entities." Entities with lifecycle identity, hidden mutable state, or framework constraints may need ordinary classes.

**Evaluation signals:** Senior candidates distinguish shallow and deep immutability. Staff candidates reason about domain closure and ecosystem compatibility.
