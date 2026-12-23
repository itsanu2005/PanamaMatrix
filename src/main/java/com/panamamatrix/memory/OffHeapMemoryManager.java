package com.panamamatrix.memory;
import java.lang.foreign.*;
public final class OffHeapMemoryManager implements AutoCloseable {
 private final Arena arena; private final MemorySegment segment; private final long capacity;
 public OffHeapMemoryManager(long n) {
  if(n<=0) throw new IllegalArgumentException("Capacity must be positive");
  capacity=n; long bytes=Math.multiplyExact(n,(long)Float.BYTES);
  arena=Arena.ofConfined();
  try { segment=arena.allocate(bytes,Float.BYTES); }
  catch(RuntimeException|Error e){arena.close();throw e;}
 }
 public void writeFloat(long i,float v){check(i);segment.set(ValueLayout.JAVA_FLOAT,Math.multiplyExact(i,(long)Float.BYTES),v);}
 public float readFloat(long i){check(i);return segment.get(ValueLayout.JAVA_FLOAT,Math.multiplyExact(i,(long)Float.BYTES));}
 public long getCapacity(){return capacity;} public long getAllocatedBytes(){return segment.byteSize();}
 private void check(long i){if(i<0||i>=capacity)throw new IndexOutOfBoundsException("Index: "+i);}
 public void close(){arena.close();}
}