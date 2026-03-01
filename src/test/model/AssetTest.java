package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.time.LocalDate;

@ExcludeFromJacocoGeneratedReport
public class AssetTest {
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
        t4 = new Transaction(testAsset, "SELL", 1, 75, LocalDate.of(2024, 6, 30));
    }

    @Test
    void testConstructor() {
        assertEquals("TSX60", testAsset.getName());
        assertEquals(0, testAsset.getTradeList().size());
    }

    @Test
    void testBuys() {
        testAsset.addTrade(t1); // verify only one trade is added
        assertEquals(1,testAsset.getTradeList().size());
        assertEquals(100,testAsset.getTotalDollarBuys());

        testAsset.addTrade(t3); // verify two trades total, and total dollar amounts are added
        assertEquals(2,testAsset.getTradeList().size());
        assertEquals(t1,testAsset.getTradeList().get(0));
        assertEquals(t3,testAsset.getTradeList().get(1));
        assertEquals(100 + 2 * 67,testAsset.getTotalDollarBuys());
        assertEquals(3,testAsset.getCurrentQuantity());

        testAsset.addTrade(t1); // Test repeat is not added
        assertEquals(2,testAsset.getTradeList().size());
        assertEquals(100 + 2 * 67,testAsset.getTotalDollarBuys());
        assertEquals(3,testAsset.getCurrentQuantity());
    }

    @Test
    void testBuysAndSells() {
        testAsset.addTrade(t1);
        testAsset.addTrade(t2);
        assertEquals(0,testAsset.getCurrentQuantity());
        assertEquals(75,testAsset.getTotalDollarSells()); // Ignores buys
        assertEquals(100,testAsset.getTotalDollarBuys()); // Ignores sells

        testAsset.addTrade(t3); // test for remainder quantity
        testAsset.addTrade(t4);
        assertEquals(1,testAsset.getCurrentQuantity());

    }


    @Test // Test negative quantity when selling more than owned
    void testShortPosition() {
        testAsset.addTrade(t2);
        assertEquals(-1,testAsset.getCurrentQuantity());
    }

}
