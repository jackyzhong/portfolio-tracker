package model;

import java.util.List;

import java.util.ArrayList;

// This class collects the Transaction type per Asset each trade is mapped to. The Asset class allows the user
// to access the list of trades associated with an investment and reports financial performance to the user, as
// well as current account balances (units, amounts sold or bought in units or dollars).

public class Asset {
    private List<Transaction> tradeList;
    private String name;

    // EFFECTS: Creates a new named Asset object with no transactions currently
    // recorded.
    public Asset(String name) {
        tradeList = new ArrayList<>();
        this.name = name;
    }

    // EFFECTS: returns name of Asset
    public String getName() {
        return name.toUpperCase();
    }

    // EFFECTS: returns list of Asset's Transactions
    public List<Transaction> getTradeList() {
        return tradeList;
    }

    // EFFECTS: returns quantity of Asset currently held
    public long getCurrentQuantity() {
        long returnQuantity = 0;
        for (Transaction trade : tradeList) {
            if (trade.getDealType().equals("BUY")) {
                returnQuantity = returnQuantity + trade.getQuantity();
            } else if (trade.getDealType().equals("SELL")) {
                returnQuantity = returnQuantity - trade.getQuantity();
            } 
        } 
        return returnQuantity;
    }

    // MODIFIES: this
    // EFFECTS: Adds a Transaction to the Asset's trade list if not already in list.
    //          Does nothing if already in list.
    public void addTrade(Transaction trade) {
        if (!tradeList.contains(trade)) {
            tradeList.add(trade);
        }
    }

    // EFFECTS: Returns the total dollar amount of buy trades
    public long getTotalDollarBuys() {
        long returnAmt = 0;
        for (Transaction trade : tradeList) {
            if (trade.getDealType().equals("BUY")) {
                returnAmt = returnAmt + trade.getDollarAmount();
            } 
        } 
        return returnAmt;
    }

    // EFFECTS: Returns the total dollar amount of sell trades
    public long getTotalDollarSells() {
        long returnAmt = 0;
        for (Transaction trade : tradeList) {
            if (trade.getDealType().equals("SELL")) {
                returnAmt = returnAmt + trade.getDollarAmount();
            } 
        } 
        return returnAmt;
    }

}
