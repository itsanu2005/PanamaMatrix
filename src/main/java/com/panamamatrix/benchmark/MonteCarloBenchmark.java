package com.panamamatrix.benchmark;

import com.panamamatrix.pricing.MonteCarloEngine;

/**
 * Simple repeat-run baseline. Use JMH for defensible performance claims.
 */
public final class MonteCarloBenchmark {
    private MonteCarloBenchmark() {}

    public static void main(String[] args) {
        MonteCarloEngine engine = new MonteCarloEngine();
        long simulations = args.length > 0 ? Long.parseLong(args[0]) : 1_000_000L;
        int warmups = 3;
        int runs = 5;

        for (int i = 0; i < warmups; i++) {
            engine.priceCall(100, 105, 0.05, 0.20, 1.0, simulations, 100 + i);
        }

        double totalMillis = 0.0;
        for (int i = 0; i < runs; i++) {
            long start = System.nanoTime();
            double price = engine.priceCall(100, 105, 0.05, 0.20, 1.0,
                    simulations, 1000 + i);
            long elapsed = System.nanoTime() - start;
            double millis = elapsed / 1_000_000.0;
            totalMillis += millis;
            System.out.printf("Run %d: price=%.6f, time=%.3f ms%n",
                    i + 1, price, millis);
        }

        System.out.printf("Average measured time: %.3f ms%n", totalMillis / runs);
        System.out.println("Simulations per run: " + simulations);
    }
}
