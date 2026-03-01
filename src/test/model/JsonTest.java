package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class JsonTest {
    protected void checkTransaction(Asset asset, String deal, long qty, long price, LocalDate date, Transaction trade) {
        assertEquals(asset,trade.getAsset());
        assertEquals(deal,trade.getDealType());
        assertEquals(qty,trade.getQuantity());
        assertEquals(price,trade.getUnitPrice());
        assertEquals(date,trade.getTradeDate());
    }
}
