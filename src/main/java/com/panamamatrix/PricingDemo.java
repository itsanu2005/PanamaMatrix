package com.panamamatrix;
import com.panamamatrix.pricing.MonteCarloEngine;
public class PricingDemo {
 public static void main(String[] args){var e=new MonteCarloEngine();long n=1_000_000;
  e.priceCall(100,105,.05,.2,1,100_000,42);long start=System.nanoTime();
  double p=e.priceCall(100,105,.05,.2,1,n,42);long ns=System.nanoTime()-start;
  System.out.printf("Monte Carlo call estimate: %.6f%nTime: %.3f ms%nThroughput: %.0f simulations/s%n",p,ns/1e6,n/(ns/1e9));
 }
}