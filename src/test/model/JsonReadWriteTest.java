package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import persistence.JsonReader;
import persistence.JsonWriter;

@ExcludeFromJacocoGeneratedReport
public class JsonReadWriteTest extends JsonTest {
    
    @Test
    void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyPortfolio() {
        try {
            List<Asset> portfolio = new ArrayList<>();
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyPortfolio.json");
            writer.open();
            writer.write(portfolio);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyPortfolio.json");
            portfolio = reader.read();
            assertEquals(0,portfolio.size());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @SuppressWarnings("methodlength")
    @Test
    void testWriterPortfolio() {
        try {
            List<Asset> portfolio = new ArrayList<>();

            Asset testAsset0 = new Asset("AAPL");
            Asset testAsset1 = new Asset("NVDA");
            portfolio.add(testAsset0);
            portfolio.add(testAsset1);

            Transaction t1 = new Transaction(testAsset0,"BUY",50,250,LocalDate.of(2024,6,30));
            Transaction t2 = new Transaction(testAsset1,"SELL",10,300,LocalDate.now());
            testAsset0.addTrade(t1);
            testAsset1.addTrade(t2);

            JsonWriter writer = new JsonWriter("./data/testWriterGeneralWorkroom.json");
            writer.open();
            writer.write(portfolio);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralWorkroom.json");
            portfolio = reader.read();
            assertEquals(2,portfolio.size());

            assertEquals("NVDA", portfolio.get(0).getName());
            assertEquals("AAPL", portfolio.get(1).getName());

            checkTransaction(portfolio.get(0), "SELL", 10, 300, LocalDate.now(),portfolio.get(0).getTradeList().get(0));
            checkTransaction(portfolio.get(1), "BUY", 50, 250, LocalDate.of(2024,6,30),
                    portfolio.get(1).getTradeList().get(0));

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }

    }
}
