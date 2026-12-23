package com.panamamatrix.pricing;
import java.util.Random;
public final class MonteCarloEngine {
 public double priceCall(double s,double k,double r,double sigma,double t,long n,long seed){
  if(!Double.isFinite(s)||s<=0||!Double.isFinite(k)||k<=0||!Double.isFinite(r)||!Double.isFinite(sigma)||sigma<0||!Double.isFinite(t)||t<=0||n<=0) throw new IllegalArgumentException("Invalid pricing inputs");
  Random random=new Random(seed); double drift=(r-.5*sigma*sigma)*t, diffusion=sigma*Math.sqrt(t), payoff=0;
  for(long i=0;i<n;i++){double z=random.nextGaussian();double st=s*Math.exp(drift+diffusion*z);payoff+=Math.max(st-k,0);}
  return Math.exp(-r*t)*(payoff/n);
 }
}