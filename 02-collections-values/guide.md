# Collections and Value Semantics

## Intent

Choose collections by contract and make keys stable through immutable, coherent equality, hashing, and ordering.

```mermaid
flowchart LR
    K[Immutable key] --> H[hashCode bucket]
    H --> E[equals match]
    K --> C[compareTo ordering]
    C --> S[Sorted collection]
```

## Mechanics and Experiment

`HashMap` offers expected constant-time lookup under a sound hash distribution; `TreeMap` and `TreeSet` offer ordered logarithmic operations. Run `CollectionsValueExample`: distinct `CustomerId` records compare by value, so lookup succeeds. Ensure `compareTo` is consistent with `equals` or sorted sets may appear to lose values.

## Responsibilities and Flow

Value objects own identity-free equality. Collections own storage and iteration guarantees. Callers select ordering, uniqueness, concurrency, and mutation semantics explicitly.

## Failure Modes

Mutable keys become unreachable after hash-relevant state changes. `HashMap` iteration order is unspecified. Unmodifiable views may still reflect mutations in backing collections; immutable copies do not.

## Interview Clinic

**Senior question:** What contract connects `equals` and `hashCode`? **Short answer:** Equal objects must have equal hashes; unequal objects may collide. Both must remain stable while used as keys.

**Deep answer:** Hashing finds a candidate bucket, then equality identifies the key. Java 8+ can treeify highly-collided buckets, but poor or adversarial hashes still harm performance.

**Staff question:** How do you select a collection for a public API? **Answer:** Start from ownership, mutation, ordering, cardinality, concurrency, and complexity guarantees. Return the weakest useful interface and document snapshot versus live-view semantics.

**Weak answer:** "Use `ArrayList` and `HashMap` because they are fastest." Workload and contract determine suitability.

**Evaluation signals:** Senior candidates know contracts and complexity; Staff candidates address memory layout, API ownership, contention, and adversarial inputs.
# Collections and Value Semantics

## Intent

Select collections by contract and make keys stable under equality, hashing, and ordering.

```mermaid
flowchart LR
    K[Immutable key] --> H[hashCode]
    H --> B[Hash bucket]
    K --> E[equals]
    E --> M[Matching entry]
```

## Core Mechanics

`HashMap` requires equal objects to share a hash code. `TreeSet` uses comparison and can treat values as duplicates even when `equals` disagrees. Records are strong value candidates when every component participates in identity. Unmodifiable views do not necessarily imply immutable backing data.

## Experiment

Run `CollectionsExample`; two separately constructed IDs address one map entry. Change `CustomerId` into a mutable class, mutate a key after insertion, and observe why lookup becomes unreliable.

## Responsibilities and Flow

The value type defines identity. The collection chooses indexing and ordering mechanics. Callers preserve key stability and avoid depending on unspecified iteration order.

## Interview Clinic

**Senior question:** What breaks when a hash-map key changes after insertion?

**Answer:** Its current hash may point to a different bucket, so lookup and removal can fail even though the object remains stored.

**Staff question:** How do you migrate a widely used identity model safely?

**Answer:** Define compatibility semantics, dual-read or translate at boundaries, measure collisions and cache effects, migrate persisted keys, and remove the old representation only after consumers converge.

**Weak answer:** "Use `HashMap` because it is always $O(1)$." Complexity is expected/amortized and depends on hashing, collisions, resizing, and workload.

**Evaluation signals:** Senior candidates connect `equals`, `hashCode`, and mutability. Staff candidates consider persistence, distribution, cache keys, and rollout compatibility.
