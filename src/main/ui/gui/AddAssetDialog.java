package ui.gui;

import javax.swing.*;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.awt.*;

@ExcludeFromJacocoGeneratedReport
// Dialog box that asks user for asset ID to create a new asset.
public class AddAssetDialog extends JDialog {
    private String assetName = null;

    // REQUIRES: A parent frame to center the dialog over
    // EFFECTS: Creates a modal pop-up window asking for a new asset name
    public AddAssetDialog(JFrame parentFrame) {
        super(parentFrame, "Add Asset", true); 
        
        setSize(300, 120);
        setLocationRelativeTo(parentFrame);
        setLayout(new BorderLayout());
        
        // main panel
        JPanel mainPanel = new JPanel(new BorderLayout(5, 5)); 

        // message
        JLabel messageLabel = new JLabel("Enter the stock ticker or asset name:", SwingConstants.CENTER);
        mainPanel.add(messageLabel, BorderLayout.NORTH);

        // text field
        JTextField tickerInput = new JTextField();
        mainPanel.add(tickerInput, BorderLayout.CENTER);

        // buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));

        JButton btnCancel = new JButton("Cancel");
        JButton btnAdd = new JButton("Add");

        actionListeners(tickerInput, btnCancel, btnAdd);

        buttonPanel.add(btnCancel);
        buttonPanel.add(btnAdd);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        // border for text not to touch window
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(mainPanel);
    }
    
    // REQUIRES: Buttons initialized
    // EFFECTS: Assigns action listeners to each button initialized in constructor 
    private void actionListeners(JTextField tickerInput, JButton btnCancel, JButton btnAdd) {
        // Action: User clicks Cancel
        btnCancel.addActionListener(e -> {
            assetName = null; 
            dispose();
        });

        // Action: User clicks Add
        btnAdd.addActionListener(e -> {
            String input = tickerInput.getText().trim();
            if (!input.isEmpty()) {
                assetName = input.toUpperCase(); 
            } else {
                assetName = null; 
            }
            dispose();
        });

        // use enter key to submit
        tickerInput.addActionListener(btnAdd.getActionListeners()[0]);
    }

    // EFFECTS: Returns the typed string, or null if the user cancelled
    public String getAssetName() {
        return assetName;
    }
}