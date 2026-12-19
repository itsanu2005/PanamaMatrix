# PanamaMatrix — Week 1

This is the **Week 1 implementation package** for the PanamaMatrix internship assignment:
1. Off-heap memory allocation/read/write/release using the Java Foreign Function & Memory (FFM) API.
2. A scalar Java Monte Carlo baseline for a European call option.
3. Basic tests and a benchmark runner.

This is not yet the complete four-week assignment. Vector API/SIMD, native C linking,
market-data ring buffer, Greeks, ZGC experiments, and final integration are later milestones.

## Requirements
- JDK 25 (the FFM API used here is finalized in Java 25)
- Maven 3.9+
- macOS Apple Silicon / ARM64 is supported; the code is platform-neutral.

Check:
```bash
java -version
mvn -version
```

## Build and test
```bash
mvn clean test
```

## Run the demos
```bash
mvn -q exec:java -Dexec.mainClass="com.panamamatrix.Main"
mvn -q exec:java -Dexec.mainClass="com.panamamatrix.PricingDemo"
mvn -q exec:java -Dexec.mainClass="com.panamamatrix.MemoryStressTest"
```

If the `exec:java` goal is unavailable in your Maven setup, use:
```bash
mvn package
java -cp target/classes com.panamamatrix.Main
java -cp target/classes com.panamamatrix.PricingDemo
java -cp target/classes com.panamamatrix.MemoryStressTest
```

## Project layout
```text
src/main/java/com/panamamatrix/
  Main.java
  PricingDemo.java
  MemoryStressTest.java
  memory/OffHeapMemoryManager.java
  pricing/MonteCarloEngine.java
  benchmark/MonteCarloBenchmark.java
src/test/java/com/panamamatrix/
  memory/OffHeapMemoryManagerTest.java
  pricing/MonteCarloEngineTest.java
reports/week1-results-template.md
```

## Safety and measurement notes
- `OffHeapMemoryManager` owns a confined Arena and is intended to be used by its creating thread.
- Closing the manager closes the Arena and invalidates its segment. Do not use it afterward.
- Start memory stress tests with small sizes. A successful native allocation can still create memory pressure when pages are touched.
- The included stress test defaults to 1 MiB. Increase it gradually only after checking available RAM.
- Monte Carlo output is an estimate. A fixed seed makes runs reproducible.
- The simple benchmark is an initial baseline, not a rigorous microbenchmark. For final performance claims,
  use JMH, warm up the JVM, run multiple forks/iterations, and compare identical workloads.
- Do not claim a 4x–8x speedup unless your measurements demonstrate it on the target hardware.

## Suggested Week 1 completion criteria
- `mvn clean test` passes.
- Off-heap float values round-trip correctly.
- Invalid indexes are rejected.
- Arena is closed at the end of the try-with-resources block.
- Monte Carlo price is plausible and reproducible for a fixed seed.
- Record actual timing and machine details in `reports/week1-results-template.md`.
