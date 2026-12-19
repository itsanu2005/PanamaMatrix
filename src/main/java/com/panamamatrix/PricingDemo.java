package com.panamamatrix;

import com.panamamatrix.pricing.MonteCarloEngine;

public final class PricingDemo {
    private PricingDemo() {}

    public static void main(String[] args) {
        MonteCarloEngine engine = new MonteCarloEngine();

        double s = 100.0;
        double k = 105.0;
        double r = 0.05;
        double volatility = 0.20;
        double t = 1.0;
        long simulations = 1_000_000;
        long seed = 42L;

        // Small warm-up run; this is not a substitute for JMH.
        engine.priceCall(s, k, r, volatility, t, 100_000, seed);

        long start = System.nanoTime();
        double price = engine.priceCall(s, k, r, volatility, t, simulations, seed);
        long elapsedNanos = System.nanoTime() - start;

        double elapsedMillis = elapsedNanos / 1_000_000.0;
        double throughput = simulations / (elapsedNanos / 1_000_000_000.0);

        System.out.println("===== PANAMAMATRIX: MONTE CARLO BASELINE =====");
        System.out.println("Option: European call");
        System.out.println("Stock price: " + s);
        System.out.println("Strike price: " + k);
        System.out.println("Risk-free rate: " + r);
        System.out.println("Volatility: " + volatility);
        System.out.println("Time to expiry (years): " + t);
        System.out.println("Simulations: " + simulations);
        System.out.println("Seed: " + seed);
        System.out.printf("Estimated option price: %.6f%n", price);
        System.out.printf("Execution time: %.3f ms%n", elapsedMillis);
        System.out.printf("Throughput: %.0f simulations/second%n", throughput);
    }
}
