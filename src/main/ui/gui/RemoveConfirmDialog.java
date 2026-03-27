package ui.gui;

import javax.swing.*;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.awt.*;

@ExcludeFromJacocoGeneratedReport

// Confirmation dialog to be used when user wants to remove an item
public class RemoveConfirmDialog extends JDialog {
    private boolean confirmed = false;

    // REQUIRES: A parent frame to center the dialog over
    // EFFECTS: Creates a modal pop-up window asking for removal confirmation
    public RemoveConfirmDialog(JFrame parentFrame) {
        super(parentFrame, "Confirm Removal", true); 
        
        setSize(350, 150);
        setLocationRelativeTo(parentFrame);
        setLayout(new BorderLayout());
        
        JPanel mainPanel = new JPanel(new BorderLayout());

        // message
        JLabel messageLabel = new JLabel("Are you sure you want to remove the selected item?");
        messageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(messageLabel, BorderLayout.CENTER);

        // buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        JButton btnCancel = new JButton("Cancel");
        JButton btnRemove = new JButton("Remove");

        actionListeners(btnCancel, btnRemove);

        buttonPanel.add(btnCancel);
        buttonPanel.add(btnRemove);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }


    // REQUIRES: Buttons initialized
    // EFFECTS: Assigns action listeners to each button initialized in constructor 
    private void actionListeners(JButton btnCancel, JButton btnRemove) {
        // user clicks cancel
        btnCancel.addActionListener(e -> {
            confirmed = false;
            dispose();
        });

        // user clicks remove
        btnRemove.addActionListener(e -> {
            confirmed = true;
            dispose();
        });
    }

    // EFFECTS: Returns true if the user clicked "Remove", false otherwise
    public boolean isConfirmed() {
        return confirmed;
    }
}