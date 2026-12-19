package com.panamamatrix.pricing;

import java.util.Random;

/** Scalar Java Monte Carlo estimator for a European call option. */
public final class MonteCarloEngine {

    public double priceCall(
            double stockPrice,
            double strikePrice,
            double riskFreeRate,
            double volatility,
            double timeToExpiry,
            long simulations,
            long seed) {

        validate(stockPrice, strikePrice, riskFreeRate,
                volatility, timeToExpiry, simulations);

        Random random = new Random(seed);
        double drift = (riskFreeRate - 0.5 * volatility * volatility) * timeToExpiry;
        double diffusion = volatility * Math.sqrt(timeToExpiry);
        double totalPayoff = 0.0;

        for (long i = 0; i < simulations; i++) {
            double z = random.nextGaussian();
            double terminalPrice = stockPrice * Math.exp(drift + diffusion * z);
            totalPayoff += Math.max(terminalPrice - strikePrice, 0.0);
        }

        double averagePayoff = totalPayoff / simulations;
        return Math.exp(-riskFreeRate * timeToExpiry) * averagePayoff;
    }

    private static void validate(
            double stockPrice,
            double strikePrice,
            double riskFreeRate,
            double volatility,
            double timeToExpiry,
            long simulations) {

        if (!Double.isFinite(stockPrice) || stockPrice <= 0.0) {
            throw new IllegalArgumentException("Stock price must be finite and positive");
        }
        if (!Double.isFinite(strikePrice) || strikePrice <= 0.0) {
            throw new IllegalArgumentException("Strike price must be finite and positive");
        }
        if (!Double.isFinite(riskFreeRate)) {
            throw new IllegalArgumentException("Risk-free rate must be finite");
        }
        if (!Double.isFinite(volatility) || volatility < 0.0) {
            throw new IllegalArgumentException("Volatility must be finite and non-negative");
        }
        if (!Double.isFinite(timeToExpiry) || timeToExpiry <= 0.0) {
            throw new IllegalArgumentException("Time to expiry must be finite and positive");
        }
        if (simulations <= 0) {
            throw new IllegalArgumentException("Simulation count must be positive");
        }
    }
}
