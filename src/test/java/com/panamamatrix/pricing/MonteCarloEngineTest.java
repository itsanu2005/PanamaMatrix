package com.panamamatrix.pricing;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MonteCarloEngineTest {
    private final MonteCarloEngine engine = new MonteCarloEngine();

    @Test
    void fixedSeedProducesReproduciblePrice() {
        double first = engine.priceCall(100, 105, 0.05, 0.20, 1.0, 200_000, 42);
        double second = engine.priceCall(100, 105, 0.05, 0.20, 1.0, 200_000, 42);
        assertEquals(first, second, 0.0);
    }

    @Test
    void estimatedPriceIsWithinBroadExpectedRange() {
        double price = engine.priceCall(100, 105, 0.05, 0.20, 1.0, 500_000, 42);
        assertTrue(price > 4.0 && price < 13.0,
                "Monte Carlo estimate outside broad sanity range: " + price);
    }

    @Test
    void rejectsInvalidInputs() {
        assertThrows(IllegalArgumentException.class,
                () -> engine.priceCall(-1, 105, 0.05, 0.20, 1.0, 1000, 42));
        assertThrows(IllegalArgumentException.class,
                () -> engine.priceCall(100, 105, 0.05, 0.20, 1.0, 0, 42));
    }
}
