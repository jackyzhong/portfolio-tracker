package model;

public class Transaction {
    private int quantity;
    private String dealType; // Either "buy" or "sell" 
    // How to record data for a date and time?
    // Need unit price at transaction

    // REQUIRES: A parent Asset object that is attached to the transaction
    // EFFECTS: Creates a transaction of the parent Asset with the given quantity and deal type
    public Transaction(int amount, String dealType) {
        this.quantity = amount;
        this.dealType = dealType;
    }

    // Setters

    public String setDealType() {
        // TODO: Write method
    }
    public int setQuantity() {
        // TODO: Write method
    }

    // Getters

    public String getDealType() {
        // TODO: Write method
    }
    public int getQuantity() {
        // TODO: Write method
    }
    
}
