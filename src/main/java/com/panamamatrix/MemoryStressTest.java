package com.panamamatrix;

import com.panamamatrix.memory.OffHeapMemoryManager;

/**
 * Conservative allocation smoke test. Defaults to 1 MiB.
 * Increase only after checking available system memory.
 */
public final class MemoryStressTest {
    private MemoryStressTest() {}

    public static void main(String[] args) {
        long mebibytes = args.length > 0 ? Long.parseLong(args[0]) : 1L;
        if (mebibytes <= 0) {
            throw new IllegalArgumentException("MiB must be positive");
        }

        long bytes = Math.multiplyExact(mebibytes, 1024L * 1024L);
        if (bytes % Float.BYTES != 0) {
            throw new IllegalArgumentException("Allocation must be divisible by 4");
        }
        long floatCount = bytes / Float.BYTES;

        long start = System.nanoTime();
        try (OffHeapMemoryManager memory = new OffHeapMemoryManager(floatCount)) {
            // Touch one float in each 4 KiB page, plus the final float.
            // This helps ensure the allocation is actually backed as pages are touched.
            long floatsPerPage = 4096L / Float.BYTES;
            for (long i = 0; i < floatCount; i += floatsPerPage) {
                memory.writeFloat(i, 1.0f);
            }
            memory.writeFloat(floatCount - 1, 2.0f);

            System.out.println("Requested MiB: " + mebibytes);
            System.out.println("Allocated bytes: " + memory.getAllocatedBytes());
            System.out.println("First touched value: " + memory.readFloat(0));
            System.out.println("Last value: " + memory.readFloat(floatCount - 1));
        }

        System.out.printf("Elapsed: %.3f ms%n",
                (System.nanoTime() - start) / 1_000_000.0);
        System.out.println("Arena closed.");
    }
}
