package ui;

import model.*;

import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;

public class PortfolioApp {
    private Scanner scan;
    private List<Asset> userPortfolio;
    private HandleInput input;

    // EFFECTS: runs the application
    public PortfolioApp() {
        run();
    }

    // EFFECTS: Initialize the Portfolio app
    private void init() {
        scan = new Scanner(System.in);
        userPortfolio = new ArrayList<>();
        input = new HandleInput();

        // Adding examples 
        Asset testAsset = new Asset("aapl");
        userPortfolio.add(testAsset);

        Transaction t1 = new Transaction(testAsset,"BUY",50,250,LocalDate.of(2024,6,30));
        Transaction t2 = new Transaction(testAsset,"SELL",10,300,LocalDate.now());
        testAsset.addTrade(t1);
        testAsset.addTrade(t2);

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
        } else {
            System.out.println("Selection not valid...");
        }
    }

    // MODIFIES: this
    // EFFECTS: Adds a transaction. Checks for asset, if none found, create a new one.
    private void doAddTransaction() {
        
        // Get transaction data from user
        Asset asset = selectAsset();
        String dealType = askTradeType();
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
        System.out.println("- " + a.getName().toUpperCase());
       }
       System.out.println("End of list.");

       holdScreen();
    }

    // EFFECTS: Ask user for asset; then display the asset's transactions
    private void doViewAssetDetails() {
        Asset asset = selectAsset();
        System.out.println("\nTransactions for " + asset.getName().toUpperCase() + ":");
        for (Transaction t : asset.getTradeList()) {
            System.out.print(t.getDealType() + " " + t.getQuantity() + " units @ $");
            System.out.println(t.getUnitPrice() + " on " + t.getTradeDate());
        }
        System.out.println("End of list.");

        holdScreen();
    }

    // EFFECTS: Ask user for asset; then display the asset's realized P/L
    private void doViewAssetPerformance() {
        Asset asset = selectAsset();
        

    }

    // MODIFIES: this
    // EFFECTS: User prompt to select an asset, creates new one if none found
    private Asset selectAsset() {
        String selection = "";  // force entry into loop

        while (selection.equals("")) {
            System.out.print("\nWhat is the identifier for your investment?");
            System.out.println("(ticker symbol, etc.) Non case-sensitive.");
            selection = scan.next();
            selection = selection.toLowerCase();
        }

        if (findAsset(selection) == null) {
            System.out.println("\nNo investment found. New investment created.");
            Asset newAsset = new Asset(selection);
            userPortfolio.add(newAsset);
            return newAsset;
        } else {
            System.out.println("\nInvestment " + selection.toUpperCase() + " found!");
            return findAsset(selection);
        }
    }

    // EFFECTS: Helper function to find and return an Asset
    private Asset findAsset(String name) {
        for (Asset asset : userPortfolio) {
            if (asset.getName().equals(name)) {
                return asset;
            }
        }
        return null;
    }

    // EFFECTS: Ask user for Buy or Sell
    private String askTradeType() {        
        String selection = "";  // force entry into loop

        while (!(selection.equals("b") || selection.equals("s"))) {
            System.out.println("\nWhat kind of transaction was this? Select from:");
            System.out.println("\tB -> Purchase/Buy");
            System.out.println("\tS -> Sale");
            selection = scan.next();
            selection = selection.toLowerCase();
        }

        if (selection.equals("b")) {
            return "BUY";
        } else {
            return "SELL";
        }
    }

    // EFFECTS: Holds the user at current prompt, wherever called
    private void holdScreen() {
        System.out.println("\nEnter 'q' to go back to the menu.");
        String selection = scan.next();
        while (!selection.equals("q")) {
            continue;
        }
    }
    
}
