package ui.gui;

import javax.swing.*;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import model.Asset;
import model.EventLog;
import model.Event;
import model.Transaction;

@ExcludeFromJacocoGeneratedReport
// Dialog for user to create or edit a transaction within an Asset
public class TransactionDialog extends JDialog {
    private Transaction resultTransaction = null;

    // REQUIRES: parentFrame to center over, refAsset to link the trade, 
    //           and existingTrade (can be null for "Add" mode)
    // EFFECTS: creates a form to input or edit transaction details
    public TransactionDialog(JFrame parentFrame, Asset refAsset, Transaction existingTrade) {
        super(parentFrame, existingTrade == null ? "Add Transaction" : "Edit Transaction", true);
        
        setSize(320, 200);
        setLocationRelativeTo(parentFrame);
        setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // deal Type
        formPanel.add(new JLabel("Deal Type:", SwingConstants.RIGHT));
        String[] types = {"Buy", "Sell"};
        JComboBox<String> typeCombo = new JComboBox<>(types);
        formPanel.add(typeCombo);

        // quantity
        formPanel.add(new JLabel("Amount (Units):", SwingConstants.RIGHT));
        JTextField amountInput = new JTextField();
        formPanel.add(amountInput);

        // unit price
        formPanel.add(new JLabel("Unit Price ($):", SwingConstants.RIGHT));
        JTextField priceInput = new JTextField();
        formPanel.add(priceInput);

        // date
        formPanel.add(new JLabel("Date (YYYY-MM-DD):", SwingConstants.RIGHT));
        JTextField dateInput = new JTextField();
        formPanel.add(dateInput);

        editTransaction(existingTrade, typeCombo, amountInput, priceInput, dateInput);

        initButtons(refAsset, existingTrade, formPanel, typeCombo, amountInput, priceInput, dateInput);

        String eventName = "User opened transaction dialog for asset";
        EventLog.getInstance().logEvent(new Event(eventName));
    }

    // EFFECTS: Initializes the buttons for transaction dialog
    private void initButtons(Asset refAsset, Transaction existingTrade, JPanel formPanel, JComboBox<String> typeCombo,
            JTextField amountInput, JTextField priceInput, JTextField dateInput) {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton btnCancel = new JButton("Cancel");
        JButton btnSave = new JButton(existingTrade == null ? "Add" : "Save");

        actionListeners(refAsset, typeCombo, amountInput, priceInput, dateInput, btnCancel, btnSave);

        buttonPanel.add(btnCancel);
        buttonPanel.add(btnSave);

        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    // EFFECTS: Prepares the textboxes inside the transaction dialog if Edit Transaction is selected
    private void editTransaction(Transaction existingTrade, JComboBox<String> typeCombo, JTextField amountInput,
            JTextField priceInput, JTextField dateInput) {

        // pre-fill data if Editing
        if (existingTrade != null) {
            // capitalize first letter so it matches the dropdown options
            String type = existingTrade.getDealType().substring(0, 1).toUpperCase() 
                        + 
                          existingTrade.getDealType().substring(1).toLowerCase();
            typeCombo.setSelectedItem(type);
            
            amountInput.setText(String.valueOf(existingTrade.getQuantity()));
            // Convert cents back to dollars for the UI
            priceInput.setText(String.valueOf(existingTrade.getUnitPrice() / 100.0));
            dateInput.setText(existingTrade.getTradeDate().toString());
        } else {
            // Default to today's date for convenience when adding new
            dateInput.setText(LocalDate.now().toString());
        }

        String eventName = "User editing transaction data for asset"; 
        EventLog.getInstance().logEvent(new Event(eventName));
    }

    // REQUIRES: Buttons initialized
    // EFFECTS: Assigns action listeners to each button initialized in constructor 
    private void actionListeners(Asset refAsset, JComboBox<String> typeCombo, JTextField amountInput, 
            JTextField priceInput, JTextField dateInput, JButton btnCancel, JButton btnSave) {

        btnCancel.addActionListener(e -> {
            resultTransaction = null;
            dispose();
        });

        saveListener(refAsset, typeCombo, amountInput, priceInput, dateInput, btnSave);
    }

    // REQUIRES: Save button initialized
    // EFFECTS: Assigns listener activity to the save button
    @SuppressWarnings("methodlength") // 26 lines, due to EventLog
    private void saveListener(Asset refAsset, JComboBox<String> typeCombo, JTextField amountInput, 
            JTextField priceInput, JTextField dateInput, JButton btnSave) {

        String eventName = "User saved transaction dialog for asset"; 
        EventLog.getInstance().logEvent(new Event(eventName));

        btnSave.addActionListener(e -> {
            try {
                // Parse the data
                String dealType = typeCombo.getSelectedItem().toString().toUpperCase();
                long quantity = Long.parseLong(amountInput.getText().trim());
                
                // convert dollar input (e.g., 150.50) to cents (long)
                double priceDouble = Double.parseDouble(priceInput.getText().trim());
                long unitPrice = (long) (priceDouble * 100);
                
                // throws DateTimeParseException if formatted wrong
                LocalDate date = LocalDate.parse(dateInput.getText().trim());

                // data validation
                if (quantity <= 0 || unitPrice <= 0) {
                    JOptionPane.showMessageDialog(this, "Amount and Price must be greater than zero.",
                            "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // create the final transaction object
                resultTransaction = new Transaction(refAsset, dealType, quantity, unitPrice, date);
                dispose();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid numbers for Amount and Price.", 
                         "Input Error", JOptionPane.ERROR_MESSAGE);
            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid date in YYYY-MM-DD format.", 
                           "Date Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    // EFFECTS: Returns the built transaction, or null if cancelled
    public Transaction getTransaction() {
        return resultTransaction;
    }
}