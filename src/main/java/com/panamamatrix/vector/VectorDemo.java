package com.panamamatrix.vector;
import java.util.Arrays;
public class VectorDemo {
 public static void main(String[] args){float[] a={1,2,3,4,5,6,7,8,9,10},b={10,9,8,7,6,5,4,3,2,1},out=new float[10];
  VectorMath.multiplyAdd(a,b,2,out);System.out.println("Species: "+VectorMath.SPECIES);System.out.println("Lanes: "+VectorMath.SPECIES.length());System.out.println(Arrays.toString(out));
  var mc=new VectorMonteCarloEngine();System.out.println("Vector-payoff Monte Carlo estimate: "+mc.priceCall(100,105,.05f,.2f,1,1_000_000,42));
 }
}