# Evaluation Rubric

Score each dimension from 0 to 3.

| Dimension | 0 | 1 | 2: Senior | 3: Staff |
|---|---|---|---|---|
| Correctness | Materially wrong | Partly correct | Precise mechanism | Precise plus edge cases |
| Problem framing | Assumes solution | Asks basic context | Identifies requirements | Reframes around risk/SLOs |
| Tradeoffs | None | Generic pros/cons | Workload-specific | System and organizational consequences |
| Evidence | Guesses | Names a tool | Chooses validating evidence | Designs staged, causal validation |
| Failure handling | Happy path only | Mentions errors | Preserves invariants | Designs overload and incident behavior |
| Evolution | Breaking rewrite | Vague migration | Compatible staged change | Reversible cross-team migration |
| Communication | Rambling | Understandable | Concise then deep | Decision, uncertainty, and ownership clear |

## Interpretation

- **0–7:** Foundational gaps materially affect correctness.
- **8–13:** Productive intermediate engineer; needs support on mechanisms or production consequences.
- **14–17:** Senior signal: independently correct implementation and diagnosis.
- **18–21:** Staff signal: shapes constraints, migration, operations, and organizational execution.

A Staff result requires no zero in correctness or failure handling. Vocabulary alone does not earn points; answers must connect mechanisms to decisions.
