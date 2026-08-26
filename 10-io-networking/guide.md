# I/O and Networking

## Intent

Handle bytes, text, files, channels, partial operations, timeouts, and resource ownership without corrupting data or blocking unbounded work.

```mermaid
flowchart LR
    F[FileChannel] --> B[ByteBuffer write mode]
    B --> X[flip]
    X --> R[ByteBuffer read mode]
    R --> D[UTF-8 decoder]
```

## Mechanics and Experiment

Buffers have capacity, position, and limit; `flip()` changes from filling to draining. Channel reads and writes may be partial. Character encoding is an explicit transformation, not a platform-default detail. Run `IoExample`.

## Responsibilities and Flow

The channel owns the OS handle, the buffer owns byte state, the codec owns text conversion, and try-with-resources plus `finally` provide deterministic cleanup.

## Failure Modes

Assuming one read fills a message breaks protocols. Missing connect/read/write timeouts leaks capacity. Path traversal and symlink races cross security boundaries. Loading whole files creates avoidable memory spikes.

## Interview Clinic

**Senior question:** Why call `flip()` on a `ByteBuffer`? **Answer:** It sets the limit to the written position and resets position to zero so consumers read exactly the produced bytes.

**Staff question:** Blocking I/O with virtual threads or asynchronous NIO? **Answer:** Prefer the simplest model meeting scale and control needs; virtual-thread blocking code often improves maintainability, while event-driven APIs remain useful for specialized protocols and explicit multiplexing.

**Weak answer:** "NIO is always nonblocking." NIO includes blocking file and socket channels; nonblocking behavior requires specific channel configuration and coordination.

**Evaluation signals:** Senior candidates handle partial I/O and encoding; Staff candidates reason about backpressure, timeouts, zero-copy, and operational simplicity.
