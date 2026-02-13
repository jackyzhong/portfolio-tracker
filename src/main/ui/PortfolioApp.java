package ui;

import model.*;

import java.util.List;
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
        boolean keepGoing = true;
        String command = null;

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
        System.out.println("\t[A] -> Add a transaction");
        System.out.println("\t[V] -> View a summary of your investments");
        System.out.println("\t[D] -> View details of an investment");
        System.out.println("\t[P] -> View the performance of an investment");
        System.out.println("\t[Q] -> Quit program");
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
        String tradeDealType = null;
        long tradeQuantity = 0;
        long tradeUnitPrice = 0;
        LocalDate tradeDate = null;

        selectAsset();
        System.out.println("\nWhat kind of transaction was this? Select from:");
        System.out.println("\t[B] -> Purchase/Buy");
        System.out.println("\t[S] -> Sale");

        // TODO: Finish code


    }

    // EFFECTS: View a summary of the portfolio
    private void doViewSummary() {
        // TODO: Write method
    }

    // EFFECTS: Ask user for asset; then display the asset's transactions
    private void doViewAssetDetails() {
                // TODO: Write method
    }

    // EFFECTS: Ask user for asset; then display the asset's realized P/L
    private void doViewAssetPerformance() {
                // TODO: Write method
    }

    // EFFECTS: User prompt to select an asset
    private Asset selectAsset() {
        System.out.println("\nWhat is the identifier for your investment? (ticker symbol, etc.)");
        String assetName = input.nextLine();

        if (findAsset(assetName) != null) {
            System.out.println("\nNo investment found. New investment created.");
            return new Asset(assetName);
        } else {
            return findAsset(assetName);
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

}
