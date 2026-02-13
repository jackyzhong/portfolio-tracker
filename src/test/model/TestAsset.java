package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;

public class TestAsset {
    Asset testAsset;
    Transaction t1;
    Transaction t2;
    Transaction t3;
    Transaction t4;

    @BeforeEach
    void runBefore() {
        testAsset = new Asset("TSX60");
        t1 = new Transaction(testAsset, "BUY", 1, 100, LocalDate.of(2025, 1, 1));
        t2 = new Transaction(testAsset, "SELL", 1, 75, LocalDate.of(2024, 6, 30));
        t3 = new Transaction(testAsset, "BUY", 2, 67, LocalDate.of(2025, 2, 12));
    }

    @Test
    void TestConstructor() {
        assertEquals("TSX60", testAsset.getName());
        assertEquals(0, testAsset.getTradeList().size());
    }

    @Test
    void testBuys() {
        testAsset.addTrade(t1);
        assertEquals(1,testAsset.getTradeList().size());
        assertEquals(100,testAsset.getTotalDollarBuys());

        testAsset.addTrade(t3);
        assertEquals(2,testAsset.getTradeList().size());
        assertEquals(t1,testAsset.getTradeList().get(0));
        assertEquals(t3,testAsset.getTradeList().get(1));
        assertEquals(100 + 2*67,testAsset.getTotalDollarBuys());
        assertEquals(3,testAsset.getCurrentQuantity());
    }

    @Test
    void testBuysAndSells() {
        testAsset.addTrade(t1);
        testAsset.addTrade(t2);
        assertEquals(0,testAsset.getCurrentQuantity());
        assertEquals(75,testAsset.getTotalDollarSells()); // Ignores buys
        assertEquals(100,testAsset.getTotalDollarBuys()); // Ignores sells

        // Repeat test
        testAsset.addTrade(t1);
        testAsset.addTrade(t2);
        assertEquals(0,testAsset.getCurrentQuantity());
        assertEquals(150,testAsset.getTotalDollarSells());
        assertEquals(200,testAsset.getTotalDollarBuys());

        // Remaining quantity
        testAsset.addTrade(t3);
        testAsset.addTrade(t2);
        assertEquals(1,testAsset.getCurrentQuantity());

    }


    @Test // Test negative quantity when selling more than owned
    void testShortPosition() {
        testAsset.addTrade(t2);
        assertEquals(-1,testAsset.getCurrentQuantity());
    }


    @Test
    void testInvalidTransaction() {
        // stub, to dev check for invalid transcations
    }
}
