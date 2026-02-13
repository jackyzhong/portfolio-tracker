package model;

import java.util.List;
import java.util.ArrayList;

public class Asset {
    private List<Transaction> transactions;
    private String name;

    // EFFECTS: Creates a new named Asset object with no transactions currently
    // recorded.
    public Asset(String name) {
        transactions = new ArrayList<>();
        this.name = name;
    }

    // EFFECTS: returns name of Asset
    public String getName() {
        // TODO: Write method
    }

    // EFFECTS: returns list of Asset's Transactions
    public List<Transaction> getTradeList() {
        // TODO: Write method
    }

    // EFFECTS: returns quantity of Asset currently held
    public long getCurrentQuantity() {
        // TODO: Write method
    }

    // EFFECTS: Adds a Transaction to the Asset's trade list
    public void addTrade(Transaction trade) {
        // TODO: Write method
    }

    // EFFECTS: Returns the total dollar amount of buy trades
    public long getTotalDollarBuys() {
        // TODO: Write method
    }

    // EFFECTS: Returns the total dollar amount of sell trades
    public long getTotalDollarSells() {
        // TODO: Write method
    }

}
