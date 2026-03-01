
package ui;

import model.*;
import persistence.*;

import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.LocalDate;

// This class is responsible for running the command line UI for the portfolio app.
@ExcludeFromJacocoGeneratedReport
public class PortfolioApp {
    private static final String JSON_STORE = "./data/portfolio.json";
    private Scanner scan;
    private List<Asset> userPortfolio;
    private HandleInput input;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    // EFFECTS: runs the application
    public PortfolioApp() {
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        run();
    }

    // EFFECTS: Initialize the Portfolio app
    private void init() {
        scan = new Scanner(System.in);
        userPortfolio = new ArrayList<>();
        input = new HandleInput();
        System.out.println("\nWelcome to your investment portfolio app.");

    }

    // MODIFIES: this
    // EFFECTS: processes user input
    public void run() { // Adapted from the TellerApp project provided in Lecture
        Boolean keepGoing = true;
        String command = null;

        init();

        while (keepGoing) {
            displayMenu();
            command = scan.next();
            command = command.toLowerCase();

            if (command.equals("q")) {
                keepGoing = false;
            } else {
                processMenuCommand(command);
            }
        }

        System.out.println("\nGoodbye!");
    }

    // EFFECTS: displays main menu of options to user
    private void displayMenu() {
        System.out.println("\nSelect from:");
        System.out.println("\tA -> Add a transaction");
        System.out.println("\tV -> View a summary of your investments");
        System.out.println("\tD -> View details of an investment");
        System.out.println("\tP -> View the performance of an investment");
        System.out.println("\tS -> Save portfolio to file");
        System.out.println("\tL -> Load portfolio from file");
        System.out.println("\tQ -> Quit program");
    }

    // MODIFIES: this
    // EFFECTS: Proccesses user commands from main menu
    private void processMenuCommand(String command) {
        if (command.equals("a")) {
            doAddTransaction();
        } else if (command.equals("v")) {
            doViewSummary();
        } else if (command.equals("d")) {
            doViewAssetDetails();
        } else if (command.equals("p")) {
            doViewAssetPerformance();
        } else if (command.equals("s")) {
            savePortfolio();
        } else if (command.equals("l")) {
            loadPortfolio();
        } else {
            System.out.println("Selection not valid...");
        }
    }

    // MODIFIES: this
    // EFFECTS: Adds a transaction. Checks for asset, if none found, create a new one.
    private void doAddTransaction() {
        
        // Get transaction data from user
        Asset asset = selectAsset();
        String dealType = input.askTradeType();
        long quantity = input.readLong("How many units of the asset were traded? Input number below.");
        long unitPrice = input.readLong("What was the per unit price for the asset traded? Input number below.");
        LocalDate tradeDate = input.readDate();

        // Add transaction data to selected Asset
        Transaction trade = new Transaction(asset,dealType,quantity,unitPrice,tradeDate);
        asset.addTrade(trade);
        System.out.println("Transaction added!");
    }

    // EFFECTS: View a summary of the portfolio
    private void doViewSummary() {
        System.out.println("\nList of investments:");
        for (Asset a : userPortfolio) {
            System.out.println("- " + a.getName());
        }
        System.out.println("End of list.");

        input.holdScreen();
    }

    // EFFECTS: Ask user for asset; then display the asset's transactions
    private void doViewAssetDetails() {
        Asset asset = selectAsset();
        System.out.println("\nTransactions for " + asset.getName() + ":");
        for (Transaction t : asset.getTradeList()) {
            System.out.print(t.getDealType() + " " + t.getQuantity() + " units @ $");
            System.out.println(t.getUnitPrice() + " on " + t.getTradeDate());
        }
        System.out.println("End of list.");

        input.holdScreen();
    }

    // EFFECTS: Ask user for asset; then display the asset's realized P/L
    private void doViewAssetPerformance() {
        Asset asset = selectAsset();
        long dollarReturn = asset.getTotalDollarSells() - asset.getTotalDollarBuys();
        System.out.print("\nTotal position realized for " + asset.getName() + ": ");
        System.out.println("$" + dollarReturn);

        input.holdScreen();
    }

    // MODIFIES: this
    // EFFECTS: User prompt to select an asset, creates new one if none found
    private Asset selectAsset() {
        String selection = "";  // force entry into loop

        while (selection.equals("")) {
            System.out.print("\nWhat is the identifier for your investment?");
            System.out.println("(ticker symbol, etc.) Non case-sensitive.");
            selection = scan.next();
            selection = selection.toUpperCase();
        }

        if (findAsset(selection) == null) {
            System.out.println("\nNo investment found. New investment created.");
            Asset newAsset = new Asset(selection);
            userPortfolio.add(newAsset);
            return newAsset;
        } else {
            System.out.println("\nInvestment " + selection + " found!");
            return findAsset(selection);
        }
    }

    // EFFECTS: Helper function to find and return an Asset. Return null if none found
    private Asset findAsset(String name) {
        for (Asset asset : userPortfolio) {
            if (asset.getName().equals(name.toUpperCase())) {
                return asset;
            }
        }
        return null;
    }
    
    // EFFECTS: saves the portfolio to file
    private void savePortfolio() {
        try {
            jsonWriter.open();
            jsonWriter.write(userPortfolio);
            jsonWriter.close();
            System.out.println("Saved portfolio to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads portfolio from file
    private void loadPortfolio() {
        try {
            userPortfolio = jsonReader.read();
            System.out.println("Loaded portfolio from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }

}
