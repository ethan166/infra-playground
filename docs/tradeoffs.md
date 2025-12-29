# Tradeoffs

- In-memory cache only (no persistence) to optimize latency and simplicity
- LRU eviction for predictable behavior
- Thread safety prioritized over raw throughput
