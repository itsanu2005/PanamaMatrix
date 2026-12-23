package com.panamamatrix.benchmark;
import com.panamamatrix.vector.VectorMath;import java.util.Random;
public class VectorBenchmark {
 static void scalar(float[]a,float[]b,float f,float[]o){for(int i=0;i<a.length;i++)o[i]=a[i]*b[i]*f;}
 public static void main(String[]args){int n=args.length>0?Integer.parseInt(args[0]):2_000_000;if(n<=0)throw new IllegalArgumentException();
  float[]a=new float[n],b=new float[n],x=new float[n],y=new float[n];Random r=new Random(7);for(int i=0;i<n;i++){a[i]=r.nextFloat();b[i]=r.nextFloat();}
  for(int j=0;j<4;j++){scalar(a,b,1.25f,x);VectorMath.multiplyAdd(a,b,1.25f,y);}
  long s=System.nanoTime();scalar(a,b,1.25f,x);long st=System.nanoTime()-s;
  s=System.nanoTime();VectorMath.multiplyAdd(a,b,1.25f,y);long vt=System.nanoTime()-s;
  float err=0;for(int i=0;i<n;i++)err=Math.max(err,Math.abs(x[i]-y[i]));
  System.out.printf("Elements: %d%nScalar: %.3f ms%nVector: %.3f ms%nSpeedup: %.3fx%nMax error: %g%n",n,st/1e6,vt/1e6,(double)st/vt,err);
 }
}