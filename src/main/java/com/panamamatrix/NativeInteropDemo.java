package com.panamamatrix;
import java.lang.foreign.*;import java.nio.file.Path;
public class NativeInteropDemo {
 public static void main(String[]args){String p=System.getProperty("panamamatrix.native");if(p==null)throw new IllegalArgumentException("Set -Dpanamamatrix.native=path/to/library");
  double[] values={1.5,2.5,3,4,5};
  try(var data=Arena.ofConfined();var lib=new NativeCInterop(Path.of(p))){var seg=data.allocate((long)values.length*Double.BYTES,Double.BYTES);
   for(int i=0;i<values.length;i++)seg.set(ValueLayout.JAVA_DOUBLE,(long)i*Double.BYTES,values[i]);
   System.out.println("C library sum: "+lib.sum(seg,values.length)+" (expected 16.0)");
  }
 }
}