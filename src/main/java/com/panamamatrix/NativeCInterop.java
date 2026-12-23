package com.panamamatrix;
import java.lang.foreign.*;import java.lang.invoke.MethodHandle;import java.nio.file.Path;
public final class NativeCInterop implements AutoCloseable {
 private final Arena libraryArena;private final MethodHandle sum;
 public NativeCInterop(Path path){
  libraryArena=Arena.ofShared();
  try{var lookup=SymbolLookup.libraryLookup(path,libraryArena);var symbol=lookup.find("pm_sum").orElseThrow(()->new IllegalStateException("pm_sum not found"));
   var fd=FunctionDescriptor.of(ValueLayout.JAVA_DOUBLE,ValueLayout.ADDRESS,ValueLayout.JAVA_LONG);
   sum=Linker.nativeLinker().downcallHandle(symbol,fd);
  }catch(RuntimeException|Error e){libraryArena.close();throw e;}
 }
 public double sum(MemorySegment data,long count){try{return (double)sum.invokeExact(data,count);}catch(Throwable t){throw new RuntimeException("Native call failed",t);}}
 public void close(){libraryArena.close();}
}