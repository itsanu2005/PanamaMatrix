package com.panamamatrix;
import com.panamamatrix.memory.OffHeapMemoryManager;
public class Main {
 public static void main(String[] args){
  try(var m=new OffHeapMemoryManager(10)){float sum=0;for(int i=0;i<10;i++)m.writeFloat(i,i+1);
   for(int i=0;i<10;i++){float v=m.readFloat(i);System.out.println("Index "+i+" = "+v);sum+=v;}
   System.out.println("Sum = "+sum);System.out.println("Allocated bytes = "+m.getAllocatedBytes());
  } System.out.println("Arena closed.");
 }
}