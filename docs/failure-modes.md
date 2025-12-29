# Failure Modes

| Failure | Impact | Mitigation |
|------|------|------|
| OOM | Crash | LRU eviction |
| Concurrent access | Corruption | Locks |
| Hot keys | Latency | Sharding (future) |
