package ui;

import model.*;

import java.util.List;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.time.LocalDate;

public class PortfolioApp {
    private Scanner input;
    private List<Asset> userPortfolio;

    // EFFECTS: runs the application
    public PortfolioApp() {
        run();
    }

    // MODIFIES: this
    // EFFECTS: processes user input
    public void run() { // Adapted from the TellerApp project provided in Lecture
        Boolean keepGoing = true;
        String command = null;

        init();

        while (keepGoing) {
            displayMenu();
            command = input.next();
            command = command.toLowerCase();

            if (command.equals("q")) {
                keepGoing = false;
            } else {
                processMenuCommand(command);
            }
        }

        System.out.println("\nGoodbye!");
    }

    // EFFECTS: displays menu of options to user
    private void displayMenu() {
        System.out.println("\nSelect from:");
        System.out.println("\tA -> Add a transaction");
        System.out.println("\tV -> View a summary of your investments");
        System.out.println("\tD -> View details of an investment");
        System.out.println("\tP -> View the performance of an investment");
        System.out.println("\tQ -> Quit program");
    }

    // MODIFIES: this
    // EFFECTS: Proccesses user commands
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

        // Transaction data
        LocalDate tradeDate = null;

        Asset asset = selectAsset();
        String tradeDealType = askTradeType();
        long tradeQuantity = askTradeQuantity();
        long tradeUnitPrice = askUnitPrice();

    }

    // EFFECTS: View a summary of the portfolio
    private void doViewSummary() {
        // TODO: Write method
    }

    // EFFECTS: Ask user for asset; then display the asset's transactions
    private void doViewAssetDetails() {
            Asset asset = selectAsset();

    }

    // EFFECTS: Ask user for asset; then display the asset's realized P/L
    private void doViewAssetPerformance() {
            Asset asset = selectAsset();

    }

    // EFFECTS: User prompt to select an asset
    private Asset selectAsset() {
        String selection = "";  // force entry into loop

        while (selection.equals("")) {
            System.out.println("\nWhat is the identifier for your investment? (ticker symbol, etc.) Case-sensitive.");
            selection = input.next();
        }

        if (findAsset(selection) == null) {
            System.out.println("\nNo investment found. New investment created.");
            return new Asset(selection);
        } else {
            return findAsset(selection);
        }
    }

    // EFFECTS: Helper function to find Asset
    private Asset findAsset(String name) {
        for (Asset asset : userPortfolio) {
            if (asset.getName().equals(name)) {
                return asset;
            }
        }
        return null;
    }

    // EFFECTS: Initialize the Portfolio app
    private void init() {
        input = new Scanner(System.in);
        userPortfolio = new ArrayList<>();
    }

    // MODIFIES: this
    // EFFECTS: Ask user for Buy or Sell
    private String askTradeType() {        
        String selection = "";  // force entry into loop

        while (!(selection.equals("b") || selection.equals("s"))) {
            System.out.println("\nWhat kind of transaction was this? Select from:");
            System.out.println("\tB -> Purchase/Buy");
            System.out.println("\tS -> Sale");
            selection = input.next();
            selection = selection.toLowerCase();
        }

        if (selection.equals("b")) {
            return "BUY";
        } else {
            return "SELL";
        }
    }

    // MODIFIES: this
    // EFFECTS: Ask user for trade quantity
    private long askTradeQuantity() {     
        long returnQuantity = 0;
        
        while (true) {
            try {
                System.out.println("\nHow many units of the asset were traded? Input number below.");
                returnQuantity = input.nextLong();
                return returnQuantity;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please provide a number only.");
                input.nextLine();
            }
        }

    // MODIFIES: this
    // EFFECTS: Ask user for unit price
    private long askUnitPrice() {     
        long returnAmt = 0;
        
        while (true) {
            try {
                System.out.println("\nWhat was the per unit price for the asset traded? Input number below.");
                returnAmt = input.nextLong();
                return returnAmt;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please provide a number only.");
                input.nextLine();
            }
        }
        
    }

    
}
