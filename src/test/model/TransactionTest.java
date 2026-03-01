package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.time.LocalDate;

@ExcludeFromJacocoGeneratedReport
public class TransactionTest {
    Asset testAsset;
    Asset newTestAsset;
    Transaction t1;
    Transaction t2;

    @BeforeEach
    void runBefore() {
        testAsset = new Asset("testA");
        t1 = new Transaction(testAsset, "BUY", 4, 63, LocalDate.of(2025,1,1));
        
    }

    @Test
    void testConstructor() {
        assertEquals(testAsset,t1.getAsset());
        assertEquals("BUY",t1.getDealType());
        assertEquals(4,t1.getQuantity());
        assertEquals(63,t1.getUnitPrice());
        assertEquals(LocalDate.of(2025,1,1),t1.getTradeDate());
        assertEquals(4 * 63,t1.getDollarAmount());
    }

    @Test
    void testSetters() {
        newTestAsset = new Asset("testB");

        t1.setAsset(newTestAsset);
        assertEquals(newTestAsset,t1.getAsset());

        t1.setDealType("SELL");
        assertEquals("SELL",t1.getDealType());

        t1.setQuantity(7);
        assertEquals(7,t1.getQuantity());

        t1.setUnitPrice(25);
        assertEquals(25,t1.getUnitPrice());

        assertEquals(7 * 25,t1.getDollarAmount());

        t1.setTradeDate(LocalDate.of(2024,7,31));
        assertEquals(LocalDate.of(2024,7,31),t1.getTradeDate());
    }
    
}
