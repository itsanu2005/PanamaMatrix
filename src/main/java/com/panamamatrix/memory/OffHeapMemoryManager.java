package com.panamamatrix.memory;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;

/**
 * Owns a confined Arena and a native-memory segment containing float values.
 * This class is thread-confined: use it only from the thread that creates it.
 */
public final class OffHeapMemoryManager implements AutoCloseable {
    private final Arena arena;
    private final MemorySegment segment;
    private final long capacity;

    public OffHeapMemoryManager(long floatCapacity) {
        if (floatCapacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }

        this.capacity = floatCapacity;
        long byteSize = Math.multiplyExact(floatCapacity, (long) Float.BYTES);
        this.arena = Arena.ofConfined();
        try {
            this.segment = arena.allocate(byteSize, Float.BYTES);
        } catch (RuntimeException | Error exception) {
            arena.close();
            throw exception;
        }
    }

    public void writeFloat(long index, float value) {
        checkIndex(index);
        segment.set(ValueLayout.JAVA_FLOAT, Math.multiplyExact(index, (long) Float.BYTES), value);
    }

    public float readFloat(long index) {
        checkIndex(index);
        return segment.get(ValueLayout.JAVA_FLOAT, Math.multiplyExact(index, (long) Float.BYTES));
    }

    public long getCapacity() {
        return capacity;
    }

    public long getAllocatedBytes() {
        return segment.byteSize();
    }

    private void checkIndex(long index) {
        if (index < 0 || index >= capacity) {
            throw new IndexOutOfBoundsException("Invalid float index: " + index);
        }
    }

    @Override
    public void close() {
        arena.close();
    }
}
