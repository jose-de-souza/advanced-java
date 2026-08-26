# Exceptions and Resource Safety

## Intent

Preserve the primary failure while releasing resources deterministically and translating exceptions only at meaningful boundaries.

```mermaid
sequenceDiagram
    participant W as Work
    participant R as Resource
    participant C as Catch boundary
    W->>W: throw primary
    W->>R: close()
    R-->>W: throw secondary
    W->>C: primary + suppressed secondary
```

## Mechanics and Experiment

Try-with-resources closes in reverse declaration order. If work and close both fail, the work failure remains primary and close failures are suppressed. Run `ResourceSafetyExample` to inspect both.

## Responsibilities and Flow

Resource owners close what they acquire. Domain boundaries translate technical failures into meaningful outcomes while retaining causes. Top-level handlers log once with context.

## Failure Modes

Catching `Exception` and continuing can violate invariants. Exceptions used for expected control flow obscure contracts. Cleanup in `finally` can accidentally replace the primary failure.

## Interview Clinic

**Senior question:** What happens when the body and `close()` both throw? **Short answer:** The body exception is propagated and the close exception is attached through `getSuppressed()`.

**Staff question:** Where should exception translation happen? **Answer:** At boundaries where vocabulary or recovery policy changes, such as infrastructure-to-application. Preserve causes, avoid duplicate logging, and classify retryability explicitly.

**Weak answer:** "Checked exceptions are bad." The useful question is whether callers can and should recover and whether the API communicates that obligation clearly.

**Evaluation signals:** Senior candidates know suppression and interruption; Staff candidates discuss failure taxonomy, observability, retries, and partial completion.
# Exceptions and Resource Safety

## Intent

Preserve causal failures, close resources deterministically, and translate exceptions only at boundaries that can add meaning.

```mermaid
sequenceDiagram
    participant C as Caller
    participant R as Resource
    C->>R: use()
    R-->>C: primary failure
    C->>R: close()
    R-->>C: suppressed failure
```

## Core Mechanics

Try-with-resources closes in reverse declaration order. If work and close both fail, the work failure remains primary and close failures are suppressed. Checked versus unchecked classification does not decide recoverability; boundary ownership does.

## Experiment

Run `ResourceSafetyExample` to inspect the primary and suppressed exceptions. Replace try-with-resources with a naive `finally` and see how easily the primary cause is lost.

## Responsibilities and Flow

The resource implements idempotent cleanup where practical. The use-case boundary adds domain context. The top-level handler logs the full causal and suppressed chain once.

## Interview Clinic

**Senior question:** Why does try-with-resources use suppressed exceptions?

**Answer:** Cleanup failure should be retained without replacing the failure that caused scope exit.

**Staff question:** Where should low-level exceptions be translated?

**Answer:** At the narrowest boundary that understands both the provider failure and the consumer contract, preserving the original cause and retry semantics.

**Weak answer:** "Catch `Exception` everywhere for safety." Broad catches often hide cancellation, corrupt context, and duplicate logging.

**Evaluation signals:** Senior candidates know close order and suppression. Staff candidates design stable failure taxonomies and observability boundaries.
