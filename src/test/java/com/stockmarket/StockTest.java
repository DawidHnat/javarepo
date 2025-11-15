package com.stockmarket;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StockTest {

    @Test
    void testConstructorAndGetters() {
        Stock s = new Stock("AAPL", "Apple Inc.", 150.0);

        assertEquals("AAPL", s.getSymbol());
        assertEquals("Apple Inc.", s.getName());
        assertEquals(150.0, s.getInitialPrice());
    }

    @Test
    void testEqualsSameSymbol() {
        Stock s1 = new Stock("TSLA", "Tesla Motors", 700.0);
        Stock s2 = new Stock("TSLA", "Tesla Inc.", 800.0);

        assertEquals(s1, s2); // porównuje tylko symbol
    }

    @Test
    void testNotEqualsDifferentSymbol() {
        Stock s1 = new Stock("MSFT", "Microsoft", 300.0);
        Stock s2 = new Stock("GOOG", "Google", 2800.0);

        assertNotEquals(s1, s2);
    }

    @Test
    void testEqualsReflexive() {
        Stock s = new Stock("NFLX", "Netflix", 500.0);

        assertEquals(s, s);
    }

    @Test
    void testEqualsNull() {
        Stock s = new Stock("AMZN", "Amazon", 3300.0);

        assertNotEquals(s, null);
    }

    @Test
    void testEqualsDifferentClass() {
        Stock s = new Stock("META", "Meta Platforms", 350.0);
        Object other = new Object();

        assertNotEquals(s, other);
    }

    @Test
    void testHashCodeConsistentWithEquals() {
        Stock s1 = new Stock("IBM", "IBM Corp", 130.0);
        Stock s2 = new Stock("IBM", "IBM Something", 200.0);

        assertEquals(s1.hashCode(), s2.hashCode());
    }
}
