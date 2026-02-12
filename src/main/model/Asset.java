package model;

import java.util.List;
import java.util.ArrayList;

public class Asset {
    private List<Transaction> transactions;
    private String name;

    // EFFECTS: Creates a new named Asset object with no transactions currently recorded.
    public Asset(String name) {
        transactions = new ArrayList<>();
        this.name = name;
    }


    // EFFECTS: Creates a new transaction and adds it to the Asset's transaction list
    public void addTransaction(int quantity, String type) {
        // TODO: Write method
    }

    // EFFECTS: Returns the total dollar amount of buy transactions
    public int getTotalDollarBuys() {
        // TODO: Write method
    }

    // EFFECTS: Returns the total dollar amount of sell transactions
    public int getTotalDollarSells() {
        // TODO: Write method
    }

    // EFFECTS: returns number of Asset currently held
    public int getCurrentQuantity() {
        // TODO: Write method
    }
}
