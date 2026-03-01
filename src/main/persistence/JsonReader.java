package persistence;


import model.Transaction;
import model.Asset;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import org.json.*;

// Represents a reader that reads portfolio from JSON data stored in file
// Adapted from the JsonSerializationDemo project
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads portfolio from file and returns it by reconstructing Assets and associated Transactions;
    // throws IOException if an error occurs reading data from file
    public List<Asset> read() throws IOException {
        String jsonData = readFile(source);

        JSONArray jsonArray = new JSONArray(jsonData);
        return parsePortfolio(jsonArray);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses portfolio from JSON object and returns it
    private List<Asset> parsePortfolio(JSONArray jsonArray) {
        Map<String,Asset> assetList = new HashMap<>();
        
        for (Object json : jsonArray) {
            JSONObject jsonTrade = (JSONObject) json;
            Asset currentAsset = null;

            String refAsset = jsonTrade.getString("refAsset");

            if (assetList.containsKey(refAsset)) {
                currentAsset = assetList.get(refAsset);
            } else {
                currentAsset = new Asset(refAsset);
                assetList.put(refAsset,currentAsset);
            }

            currentAsset.addTrade(new Transaction(currentAsset,
                    jsonTrade.getString("dealType"),
                    jsonTrade.getLong("quantity"),
                    jsonTrade.getLong("unitPrice"),
                    LocalDate.parse(jsonTrade.getString("date"))));
        }
        return new ArrayList<>(assetList.values());
    }
}
