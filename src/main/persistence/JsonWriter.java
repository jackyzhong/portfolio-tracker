package persistence;

import model.*;

import org.json.JSONArray;

import java.io.*;
import java.util.List;

// Represents a writer that writes JSON representation of portfolio to file
// Adapted from the JsonSerializationDemo project
public class JsonWriter {
    private static final int TAB = 4;
    private PrintWriter writer;
    private String destination;

    // EFFECTS: constructs writer to write to destination file
    public JsonWriter(String destination) {
        this.destination = destination;
    }

    // MODIFIES: this
    // EFFECTS: opens writer; throws FileNotFoundException if destination file cannot
    // be opened for writing
    public void open() throws FileNotFoundException {
        writer = new PrintWriter(new File(destination));
    }

    // MODIFIES: this
    // EFFECTS: writes JSON representation of portfolio to file
    public void write(List<Asset> portfolio) {
        JSONArray jsonArray = new JSONArray();

        // iterate through all Assets in portfolio, then all Transactions in each Asset
        for (Asset a : portfolio) {
            for (Transaction t : a.getTradeList()) {
                jsonArray.put(t.toJson());
            }
        }
        saveToFile(jsonArray.toString(TAB));
    }

    // MODIFIES: this
    // EFFECTS: closes writer
    public void close() {
        writer.close();
    }

    // MODIFIES: this
    // EFFECTS: writes string to file
    private void saveToFile(String json) {
        writer.print(json);
    }
}
