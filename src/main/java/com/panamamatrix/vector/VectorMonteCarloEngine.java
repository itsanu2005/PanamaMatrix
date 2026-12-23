package com.panamamatrix.vector;
import java.util.Random;
public class VectorMonteCarloEngine {
 public float priceCall(float s,float k,float r,float sigma,float t,int n,long seed){
  if(s<=0||k<=0||sigma<0||t<=0||n<=0)throw new IllegalArgumentException("Invalid inputs");
  Random random=new Random(seed);float drift=(r-.5f*sigma*sigma)*t,diff=sigma*(float)Math.sqrt(t),discount=(float)Math.exp(-r*t);
  float[] terminal=new float[n],payoffs=new float[n];
  for(int i=0;i<n;i++)terminal[i]=s*(float)Math.exp(drift+diff*(float)random.nextGaussian());
  VectorMath.callPayoffs(terminal,k,discount,payoffs);double total=0;for(float p:payoffs)total+=p;return (float)(total/n);
 }
}