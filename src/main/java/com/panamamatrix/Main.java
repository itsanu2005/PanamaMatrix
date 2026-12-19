package com.panamamatrix;

import com.panamamatrix.memory.OffHeapMemoryManager;

public final class Main {
    private Main() {}

    public static void main(String[] args) {
        try (OffHeapMemoryManager memory = new OffHeapMemoryManager(10)) {
            for (int i = 0; i < 10; i++) {
                memory.writeFloat(i, i + 1.0f);
            }

            float sum = 0.0f;
            System.out.println("Reading off-heap values:");
            for (int i = 0; i < 10; i++) {
                float value = memory.readFloat(i);
                System.out.printf("Index %d = %.1f%n", i, value);
                sum += value;
            }

            System.out.printf("%nSum = %.1f%n", sum);
            System.out.println("Allocated bytes = " + memory.getAllocatedBytes());
        }

        System.out.println("Off-heap Arena closed.");
    }
}
