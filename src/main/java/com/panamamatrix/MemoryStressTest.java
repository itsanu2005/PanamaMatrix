package com.panamamatrix;
import com.panamamatrix.memory.OffHeapMemoryManager;
public class MemoryStressTest {
 public static void main(String[] args){long mib=args.length>0?Long.parseLong(args[0]):1;if(mib<=0)throw new IllegalArgumentException("MiB must be positive");
  long count=Math.multiplyExact(mib,1024L*1024L)/Float.BYTES;long start=System.nanoTime();
  try(var m=new OffHeapMemoryManager(count)){for(long i=0;i<count;i+=1024)m.writeFloat(i,1);m.writeFloat(count-1,2);
   System.out.println("Allocated bytes: "+m.getAllocatedBytes()+"; first: "+m.readFloat(0)+"; last: "+m.readFloat(count-1));
  }System.out.printf("Elapsed: %.3f ms%n",(System.nanoTime()-start)/1e6);
 }
}