# Security and Defensive Java

## Intent

Treat external data, filesystem paths, deserialization, reflection, secrets, and dependencies as trust boundaries with explicit validation and least privilege.

```mermaid
flowchart LR
    U[Untrusted input] --> V[Parse and validate]
    V --> N[Normalize]
    N --> A{Within allowed root?}
    A -->|yes| O[Operate]
    A -->|no| R[Reject and audit]
```

## Mechanics and Experiment

Canonicalization and authorization are distinct. Java native deserialization can instantiate dangerous object graphs; prefer constrained data formats and use serialization filters where legacy use remains. Run `SecurityExample` to reject lexical path traversal.

## Responsibilities and Flow

Boundary parsers constrain size and shape. Domain constructors enforce invariants. Authorization checks the authenticated principal and target resource. Secret providers control lifecycle; logs redact sensitive values.

## Failure Modes

Lexical normalization alone does not defeat symlink races; production file handling needs OS-aware containment and permissions. Regex denial of service, zip bombs, unsafe temporary files, overly broad module opens, and leaked credentials cross common Java boundaries.

## Interview Clinic

**Senior question:** Why is native Java deserialization risky? **Answer:** Untrusted streams can construct attacker-chosen object graphs and invoke gadget behavior before application validation.

**Staff question:** How do you reduce dependency supply-chain risk? **Answer:** Pin and verify artifacts, generate SBOMs, scan continuously, minimize dependencies, separate build credentials, define patch SLOs, and rehearse emergency upgrades.

**Weak answer:** "Validate input with a regex." Validation must include size, encoding, structure, semantics, authorization, and resource limits.

**Evaluation signals:** Senior candidates identify concrete trust boundaries; Staff candidates design layered controls, rollout, detection, and response.
