package ui.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.awt.*;
import java.text.NumberFormat;
import java.time.format.DateTimeFormatter;

import model.Asset;
import model.Transaction;
import model.Event;
import model.EventLog;

/**
 * Represents the detailed view of a single asset.
 * Displays aggregate performance metrics and a complete history of transactions.
 */

@ExcludeFromJacocoGeneratedReport
public class AssetDetailView extends JPanel {
    private MainFrame parentFrame;
    private Asset currentAsset; 

    // UI Components
    private JLabel lblAssetTitle;
    private JLabel lblRealizedPnL;
    private JLabel lblTotalUnits;
    private JLabel lblAvgCost;
    private JTable transactionTable;
    private DefaultTableModel tableModel;

    // EFFECTS: Constructs the detailed asset view with summary and transaction panels
    public AssetDetailView(MainFrame parentFrame) {
        this.parentFrame = parentFrame;
        setLayout(new BorderLayout());

        JPanel infoPanel = getLeftPane();

        JPanel buttonPanel = new JPanel(new GridLayout(5, 1)); 
        JButton btnAddTrans = new JButton("Add Transaction");
        JButton btnEditTrans = new JButton("Edit Transaction");
        JButton btnRemoveTrans = new JButton("Remove Transaction");
        JButton btnBack = new JButton("Back to Summary");

        actionListeners(parentFrame, btnAddTrans, btnEditTrans, btnRemoveTrans, btnBack);

        buttonPanel.add(btnAddTrans);
        buttonPanel.add(btnEditTrans);
        buttonPanel.add(btnRemoveTrans);
        buttonPanel.add(new JLabel()); // Spacer
        buttonPanel.add(btnBack);

        add(infoPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.EAST);
    }

    // MODIFIES: this
    // EFFECTS: Attaches all button behaviors for this view
    private void actionListeners(MainFrame parentFrame, JButton btnAddTrans, 
            JButton btnEditTrans, JButton btnRemoveTrans, JButton btnBack) {
        backListener(parentFrame, btnBack);
        addTransListener(parentFrame, btnAddTrans);
        editTransListener(parentFrame, btnEditTrans);
        removeTransListener(parentFrame, btnRemoveTrans);
    }

    // MODIFIES: parentFrame
    // EFFECTS: Switches view back to the summary screen
    private void backListener(MainFrame parentFrame, JButton btnBack) {
        btnBack.addActionListener(e -> parentFrame.switchToCard("SUMMARY_SCREEN"));
    }

    // MODIFIES: currentAsset, this
    // EFFECTS: Opens dialog to add a new transaction and refreshes data
    private void addTransListener(MainFrame parentFrame, JButton btnAddTrans) {
        btnAddTrans.addActionListener(e -> {
            TransactionDialog dialog = new TransactionDialog(parentFrame, currentAsset, null);
            dialog.setVisible(true);

            Transaction newTrade = dialog.getTransaction();
            if (newTrade != null) {
                currentAsset.addTrade(newTrade);
                refreshData(); 
            }
        });
    }

    // MODIFIES: currentAsset, this
    // EFFECTS: Opens dialog to edit selected transaction and refreshes data
    private void editTransListener(MainFrame parentFrame, JButton btnEditTrans) {
        btnEditTrans.addActionListener(e -> {
            int selectedRow = transactionTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Select a transaction to edit.");
                return;
            }

            Transaction existingTrade = currentAsset.getTradeList().get(selectedRow);
            TransactionDialog dialog = new TransactionDialog(parentFrame, currentAsset, existingTrade);
            dialog.setVisible(true);

            Transaction updatedTrade = dialog.getTransaction();
            if (updatedTrade != null) {
                existingTrade.setDealType(updatedTrade.getDealType());
                existingTrade.setQuantity(updatedTrade.getQuantity());
                existingTrade.setUnitPrice(updatedTrade.getUnitPrice());
                existingTrade.setTradeDate(updatedTrade.getTradeDate());
                refreshData(); 
            }
        });
    }

    // MODIFIES: currentAsset, this
    // EFFECTS: Confirms and removes selected transaction, then refreshes data
    private void removeTransListener(MainFrame parentFrame, JButton btnRemoveTrans) {
        btnRemoveTrans.addActionListener(e -> {
            int selectedRow = transactionTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Select a transaction to remove.");
                return;
            }

            RemoveConfirmDialog confirmDialog = new RemoveConfirmDialog(parentFrame);
            confirmDialog.setVisible(true);

            if (confirmDialog.isConfirmed()) {
                Transaction t = currentAsset.getTradeList().get(selectedRow);
                currentAsset.getTradeList().remove(t);
                refreshData(); 
            }
        });

        String eventName = "User opened removal dialog for asset";
        EventLog.getInstance().logEvent(new Event(eventName));
    }

    // EFFECTS: Assembles the left side of the screen containing summary and table
    private JPanel getLeftPane() {
        JPanel infoPanel = new JPanel(new BorderLayout());
        summaryPanel(infoPanel);
        tablePanel();
        
        JScrollPane scrollPane = new JScrollPane(transactionTable);
        infoPanel.add(scrollPane, BorderLayout.CENTER);
        return infoPanel;
    }

    // MODIFIES: this
    // EFFECTS: Initializes the transaction table
    private void tablePanel() {
        String[] columnNames = {"Date", "Type", "Units", "Price/Unit", "Total Value"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; 
            }
        };
        transactionTable = new JTable(tableModel);
        transactionTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }

    // MODIFIES: this, infoPanel
    // EFFECTS: Initializes the top summary layout
    private void summaryPanel(JPanel infoPanel) {
        JPanel summaryPanel = new JPanel(new BorderLayout());
        lblAssetTitle = new JLabel("Asset Details");
        summaryPanel.add(lblAssetTitle, BorderLayout.NORTH);

        JPanel metricsGrid = new JPanel(new GridLayout(2, 3)); 
        
        metricsGrid.add(new JLabel("Realized Gain/Loss"));
        metricsGrid.add(new JLabel("Total Units Held"));
        metricsGrid.add(new JLabel("Avg Cost Per Unit"));

        lblRealizedPnL = new JLabel("$0.00");
        lblTotalUnits = new JLabel("0");
        lblAvgCost = new JLabel("$0.00");

        metricsGrid.add(lblRealizedPnL);
        metricsGrid.add(lblTotalUnits);
        metricsGrid.add(lblAvgCost);
        
        summaryPanel.add(metricsGrid, BorderLayout.CENTER);
        infoPanel.add(summaryPanel, BorderLayout.NORTH);
    }

    // MODIFIES: this
    // EFFECTS: Sets the active asset and refreshes the screen data
    public void setAsset(Asset asset) {
        this.currentAsset = asset;
        refreshData();
    }

    // MODIFIES: this
    // EFFECTS: Recalculates summary metrics and populates the transaction table
    @SuppressWarnings("methodlength") // 27 lines, additional for EventLog
    private void refreshData() {
        if (currentAsset == null) {
            return;
        }
        
        lblAssetTitle.setText(currentAsset.getName() + " Details");
        tableModel.setRowCount(0); 

        NumberFormat moneyFormatter = NumberFormat.getCurrencyInstance();
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        long totalBuyUnits = 0;
        long totalSellUnits = 0;

        for (Transaction t : currentAsset.getTradeList()) {
            String date = t.getTradeDate().format(dateFormatter);
            String type = t.getDealType().toUpperCase();
            long units = t.getQuantity();
            
            tableModel.addRow(new Object[]{date, type, units, 
                    moneyFormatter.format(t.getUnitPrice() / 100.0), 
                    moneyFormatter.format(t.getDollarAmount() / 100.0)});

            if (type.equals("BUY")) {
                totalBuyUnits += units;
            } else if (type.equals("SELL")) {
                totalSellUnits += units;
            }
        }

        updateSummaryLabels(totalBuyUnits, totalSellUnits, moneyFormatter);

        String eventName = "Refreshed data for asset"; 
        EventLog.getInstance().logEvent(new Event(eventName));
    }

    // MODIFIES: this
    // EFFECTS: Calculates and updates the UI labels for asset metrics
    private void updateSummaryLabels(long totalBuyUnits, long totalSellUnits, NumberFormat formatter) {
        long currentUnits = totalBuyUnits - totalSellUnits;
        double avgCostPerUnitCents = 0;
        
        if (totalBuyUnits > 0) {
            avgCostPerUnitCents = (double) currentAsset.getTotalDollarBuys() / totalBuyUnits;
        }

        double realizedPnLCents = 0;
        if (totalSellUnits > 0) {
            double costOfSharesSold = avgCostPerUnitCents * totalSellUnits;
            realizedPnLCents = currentAsset.getTotalDollarSells() - costOfSharesSold;
        }

        lblTotalUnits.setText(String.valueOf(currentUnits));
        lblAvgCost.setText(formatter.format(avgCostPerUnitCents / 100.0));
        lblRealizedPnL.setText(formatter.format(realizedPnLCents / 100.0));

        String eventName = "Updated asset summary for asset"; 
        EventLog.getInstance().logEvent(new Event(eventName));
    }
}