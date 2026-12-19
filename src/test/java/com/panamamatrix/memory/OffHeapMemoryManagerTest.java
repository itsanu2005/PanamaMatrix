package com.panamamatrix.memory;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OffHeapMemoryManagerTest {

    @Test
    void writesAndReadsFloatValues() {
        try (OffHeapMemoryManager memory = new OffHeapMemoryManager(3)) {
            memory.writeFloat(0, 1.25f);
            memory.writeFloat(1, -2.5f);
            memory.writeFloat(2, 99.0f);

            assertEquals(1.25f, memory.readFloat(0));
            assertEquals(-2.5f, memory.readFloat(1));
            assertEquals(99.0f, memory.readFloat(2));
            assertEquals(12L, memory.getAllocatedBytes());
        }
    }

    @Test
    void rejectsInvalidIndexes() {
        try (OffHeapMemoryManager memory = new OffHeapMemoryManager(2)) {
            assertThrows(IndexOutOfBoundsException.class,
                    () -> memory.readFloat(-1));
            assertThrows(IndexOutOfBoundsException.class,
                    () -> memory.writeFloat(2, 3.0f));
        }
    }

    @Test
    void rejectsNonPositiveCapacity() {
        assertThrows(IllegalArgumentException.class,
                () -> new OffHeapMemoryManager(0));
    }
}
