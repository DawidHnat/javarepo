package com.stockmarket;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PortfolioTest {

    private Portfolio p;

    @BeforeEach
    void setUp() {
        p = new Portfolio(10000);
    }

    @Test
    void testAddingStockWhenFullArray() {
        p.addStock(new Stock("SYMA", "Test Company ", 100.0), 1);
        p.addStock(new Stock("SYMAA", "Test Company ", 100.0), 1);
        p.addStock(new Stock("SYMAAA", "Test Company ", 100.0), 1);
        p.addStock(new Stock("SYMS", "Test Company ", 100.0), 1);
        p.addStock(new Stock("SYMSS", "Test Company ", 100.0), 1);
        p.addStock(new Stock("SYMQQ", "Test Company ", 100.0), 1);
        p.addStock(new Stock("SYMG", "Test Company ", 100.0), 1);
        p.addStock(new Stock("SYMH", "Test Company ", 100.0), 1);
        p.addStock(new Stock("SYML", "Test Company ", 100.0), 1);
        p.addStock(new Stock("SYMP", "Test Company ", 100.0), 1);
        p.addStock(new Stock("SYMPO", "Test Company ", 100.0), 1);
        assertEquals(10, p.getHoldingsCount());
    }

    @Test
    void testPortfolioAddStock() {
        p.addStock(new Stock("SYMA", "Test Company", 1000.0), 3);
        assertEquals(3, p.getStockQuantity(new Stock("SYMA", "Test Company", 1000.0))); // Sprawdzamy, czy mamy 3 akcje "SYMA"
    }

    @Test
    void testBuyingStockWithoutEnoughCash() {
        p.addStock(new Stock("SYMA", "Test Company ", 5000.0), 3);
        assertEquals(10000, p.getCash());
        assertEquals(0, p.getStockQuantity(new Stock("SYMA", "Test Company ", 5000.0)));
    }

    @Test
    void testIfQuantityAddingProperly() {

        p.addStock(new Stock("SYMA", "Test Company", 1000.0), 3);
        p.addStock(new Stock("SYMA", "Test Company", 1000.0), 3);
        assertEquals(6, p.getStockQuantity(new Stock("SYMA", "Test Company", 1000.0)));
    }
    @Test
    void testDifferentStocksOnDifferentIndexes() {

        p.addStock(new Stock("SYMA", "Test Company", 1000.0), 3);  // Akcje SYMA
        p.addStock(new Stock("SYMAA", "Test Company", 1000.0), 3); // Akcje SYMAA

        assertEquals("SYMA", p.getHoldings()[0].getStock().getSymbol());
        assertEquals("SYMAA", p.getHoldings()[1].getStock().getSymbol());

        assertEquals(3, p.getHoldings()[0].getQuantity());
        assertEquals(3, p.getHoldings()[1].getQuantity());
    }

}