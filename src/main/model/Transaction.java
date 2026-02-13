package model;

import java.time.LocalDate;

public class Transaction {
    private long unitPrice; // Using long for decimal precision over a double (doubles stored as binary floating type)
    private long quantity; // Using long for storing decimal information (fractional shares, for example)
    private String dealType; // Either "buy" or "sell" 
    private LocalDate date; // Transaction date
    private Asset refAsset; // Asset reference

    // REQUIRES: A parent Asset object that is referenced to the transaction
    // EFFECTS: Creates a transaction record of the parent Asset with the given deal type, quantity,
    //          unit price, and date.
    public Transaction(Asset refAsset, String dealType, long amount, long unitPrice, LocalDate date) {
        this.refAsset = refAsset;
        this.quantity = amount;
        this.dealType = dealType;
        this.date = date;
    }

    // Setters

    // MODIFIES: this
    public void setAsset(Asset newAsset) {
        // TODO: Write method
    }

    // MODIFIES: this
    public void setDealType(String newDealType) {
        // TODO: Write method
    }

    // MODIFIES: this
    public void setQuantity(long newAmount) {
        // TODO: Write method
    }

    // MODIFIES: this
    public void setUnitPrice(long newUnitPrice) {
        // TODO: Write method
    }

    // MODIFIES: this
    public void setTradeDate(LocalDate newDate) {
        // TODO: Write method
    }

    // Getters
    public Asset getAsset() {
        // TODO: Write method
    }

    public String getDealType() {
        // TODO: Write method
    }

    public long getQuantity() {
        // TODO: Write method
    }

    public long getUnitPrice() {
        // TODO: Write method
    }

    public long getTradeDate() {
        // TODO: Write method
    }
    
    public long getDollarAmount() {
        // TODO: Write method
    }

}
