package model;

import java.time.LocalDate;
import org.json.JSONObject;

import persistence.Writable;

// This class represents any transaction that is associated with a certain investment. 
// A transaction (or referred to as a "trade") has information indicating the type (purchase or sale), 
// how many units, the price of each unit, and the date of transaction.

public class Transaction implements Writable {
    private Asset refAsset; // Asset reference
    private String dealType; // Either "buy" or "sell" 
    private long quantity; // Using long for storing decimal information (fractional shares, for example)
    private long unitPrice; // Using long for decimal precision over a double (doubles stored as binary floating type)
    private LocalDate date; // Transaction date


    // REQUIRES: A parent Asset object that is referenced to the transaction
    // EFFECTS: Creates a transaction record of the parent Asset with the given deal type, quantity,
    //          unit price, and date.
    public Transaction(Asset refAsset, String dealType, long amount, long unitPrice, LocalDate date) {
        this.refAsset = refAsset;
        this.dealType = dealType;
        this.quantity = amount;
        this.unitPrice = unitPrice;
        this.date = date;
    }

    // Setters

    // MODIFIES: this
    public void setAsset(Asset newAsset) {
        this.refAsset = newAsset;
    }

    // MODIFIES: this
    public void setDealType(String newDealType) {
        this.dealType = newDealType;
    }

    // MODIFIES: this
    public void setQuantity(long newAmount) {
        this.quantity = newAmount;
    }

    // MODIFIES: this
    public void setUnitPrice(long newUnitPrice) {
        this.unitPrice = newUnitPrice;
    }

    // MODIFIES: this
    public void setTradeDate(LocalDate newDate) {
        this.date = newDate;
    }

    // Getters
    public Asset getAsset() {
        return refAsset;
    }

    public String getDealType() {
        return dealType;
    }

    public long getQuantity() {
        return quantity;
    }

    public long getUnitPrice() {
        return unitPrice;
    }

    public LocalDate getTradeDate() {
        return date;
    }
    
    // Calculates and returns the dollar amount of the transaction
    public long getDollarAmount() {
        return getQuantity() * getUnitPrice();
    }


    // Adapted from the JsonSerializationDemo project
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("refAsset",refAsset.getName());
        json.put("dealType",dealType);
        json.put("quantity",quantity);
        json.put("unitPrice",unitPrice);
        json.put("date",date);
        return json;
    }

}
