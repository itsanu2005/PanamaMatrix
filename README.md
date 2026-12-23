# PanamaMatrix — through Week 2

Requires JDK 25, Maven 3.9+, and a C compiler (Apple clang on macOS; GCC/Clang on Linux).

## Build
`mvn clean package`

## Week 1
`java --add-modules jdk.incubator.vector -cp target/classes com.panamamatrix.Main`
`java --add-modules jdk.incubator.vector -cp target/classes com.panamamatrix.PricingDemo`
`java --add-modules jdk.incubator.vector -cp target/classes com.panamamatrix.MemoryStressTest 1`

## Week 2: Vector API
`java --add-modules jdk.incubator.vector -cp target/classes com.panamamatrix.vector.VectorDemo`
`java --add-modules jdk.incubator.vector -cp target/classes com.panamamatrix.benchmark.VectorBenchmark`

## Week 2: Native C / FFM
Build native library: `make -C native`
macOS run:
`java --add-modules jdk.incubator.vector -Dpanamamatrix.native=native/libpanamamatrix.dylib -cp target/classes com.panamamatrix.NativeInteropDemo`
Linux run:
`java --add-modules jdk.incubator.vector -Dpanamamatrix.native=native/libpanamamatrix.so -cp target/classes com.panamamatrix.NativeInteropDemo`

The vector kernel uses FloatVector.SPECIES_256 for element-wise math/payoff operations. This teaching implementation still generates random numbers and evaluates exp() scalarly, so do not describe the entire Monte Carlo engine as fully vectorized. Benchmark results are hardware/JVM dependent; no speedup is guaranteed. Use JMH for rigorous performance claims.

The native C demo calls `double pm_sum(const double*, size_t)` through Java's FFM Linker. The Java Arena owns the off-heap data segment. The native library lookup Arena owns the loaded library. Do not close either while the call is in progress.

MemoryStressTest defaults to 1 MiB. Increase allocation sizes cautiously; check available RAM and memory pressure before testing large blocks.
