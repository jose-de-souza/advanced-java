# Java Type System

## Intent

Use generics to make invalid programs unrepresentable while understanding where erasure, variance, and runtime boundaries weaken guarantees.

```mermaid
classDiagram
    class List~Integer~
    class List~Number~
    class Producer~extends Number~
    class Consumer~super Integer~
    List~Integer~ --> Producer~extends Number~ : read
    List~Number~ --> Consumer~super Integer~ : write
```

## Core Mechanics

Java generics are invariant: `List<Integer>` is not a subtype of `List<Number>`. Use `? extends T` for producers and `? super T` for consumers (PECS). Erasure preserves source compatibility with older bytecode but removes most type arguments at runtime. The compiler may emit bridge methods to preserve polymorphism after erasure.

## Experiment

Run `TypeSystemExample`. `sum` reads from a covariant view while `copy` couples an extending source to a super destination. Inspect the bytecode with `javap -c -p TypeSystemExample` and locate inserted casts.

## Responsibilities and Flow

The caller owns concrete element types. Generic methods express legal movement of values. The compiler checks constraints, erases signatures, and the JVM executes ordinary references with casts where required.

## Failure Modes

Raw types and unchecked casts can cause delayed `ClassCastException`. Generic arrays are restricted because arrays are reified and covariant while generics are erased and invariant. Varargs of parameterized types can create heap pollution.

## Interview Clinic

**Senior question:** Why is `List<Integer>` not assignable to `List<Number>`?

**Short answer:** If it were, code could add a `Double` through the `List<Number>` reference and corrupt the original integer list.

**Deep answer:** Generic classes are invariant by default. Wildcards provide use-site variance while restricting unsafe reads or writes. Arrays make the opposite tradeoff: they are covariant and enforce their component type at runtime.

**Staff question:** When is an unchecked cast acceptable in a shared library?

**Answer:** Only behind a narrow, documented boundary whose invariant is established by construction or runtime validation. Centralize it, test adversarial inputs, and prevent the unchecked representation from escaping.

**Weak answer:** "Generics guarantee type safety at runtime." Most checks happen at compilation; erasure, reflection, raw types, and polluted heaps remain relevant.

**Evaluation signals:** Senior candidates explain PECS and erasure precisely. Staff candidates discuss API evolution, containment of unsafety, and diagnostics for failures far from their cause.
