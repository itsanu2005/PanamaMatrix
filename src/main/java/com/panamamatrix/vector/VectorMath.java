package com.panamamatrix.vector;
import jdk.incubator.vector.*;
public final class VectorMath {
 public static final VectorSpecies<Float> SPECIES=FloatVector.SPECIES_256;
 private VectorMath(){}
 public static void multiplyAdd(float[] a,float[] b,float factor,float[] out){
  if(a.length!=b.length||a.length!=out.length)throw new IllegalArgumentException("Array lengths must match");
  int i=0, bound=SPECIES.loopBound(a.length);FloatVector f=FloatVector.broadcast(SPECIES,factor);
  for(;i<bound;i+=SPECIES.length()){var x=FloatVector.fromArray(SPECIES,a,i);var y=FloatVector.fromArray(SPECIES,b,i);x.mul(y).mul(f).intoArray(out,i);}
  for(;i<a.length;i++)out[i]=a[i]*b[i]*factor;
 }
 public static void callPayoffs(float[] terminal,float strike,float discount,float[] out){
  if(terminal.length!=out.length)throw new IllegalArgumentException("Lengths must match");
  int i=0,bound=SPECIES.loopBound(terminal.length);var k=FloatVector.broadcast(SPECIES,strike);var d=FloatVector.broadcast(SPECIES,discount);var zero=FloatVector.zero(SPECIES);
  for(;i<bound;i+=SPECIES.length())FloatVector.fromArray(SPECIES,terminal,i).sub(k).max(zero).mul(d).intoArray(out,i);
  for(;i<terminal.length;i++)out[i]=Math.max(terminal[i]-strike,0)*discount;
 }
}