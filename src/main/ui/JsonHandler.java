package ui;

import persistence.*;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.Asset;

@ExcludeFromJacocoGeneratedReport
public class JsonHandler {
    private static final String JSON_STORE = "./data/portfolio.json";
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    public JsonHandler() {
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
    }

    // EFFECTS: saves portfolio to file, from given list
    public void savePortfolio(List<Asset> userPortfolio) {
        try {
            jsonWriter.open();
            jsonWriter.write(userPortfolio);
            jsonWriter.close();
            System.out.println("Saved portfolio to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    // EFFECTS: loads portfolio from file to given list
    public void loadPortfolio(List<Asset> userPortfolio) {
        try {
            List<Asset> loadedAssets = jsonReader.read();
            userPortfolio.clear();
            userPortfolio.addAll(loadedAssets);
            System.out.println("Loaded portfolio from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }

}
