package gui;

import javax.swing.*;
import java.awt.*;

public class SummaryView extends JPanel {
    private MainFrame parentFrame;

    public SummaryView(MainFrame parentFrame) {
        this.parentFrame = parentFrame;
        setLayout(new BorderLayout(10, 10));

        // left side, asset list (Jtable)
        JPanel infoPanel = new JPanel(new GridBagLayout());
        infoPanel.setBackground(new Color(60, 63, 65));
        JLabel listLabel = new JLabel("Asset List / JTable Placeholder");
        listLabel.setForeground(Color.WHITE);
        infoPanel.add(listLabel);

        // right side, nav and action buttons
        JPanel buttonPanel = new JPanel(new GridLayout(4, 1, 0, 20));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(40, 20, 40, 20));

        JButton btnAddAsset = new JButton("Add Asset");
        JButton btnRemoveAsset = new JButton("Remove Asset");
        JButton btnViewDetails = new JButton("View Details");
        JButton btnHome = new JButton("Return Home");

        // home button action listener
        btnHome.addActionListener(e -> {
            parentFrame.switchToCard("HOME_SCREEN");
        });
        
        // placeholder for details nav
        btnViewDetails.addActionListener(e -> {
             // parentFrame.switchToCard("DETAILS_SCREEN");
             System.out.println("Details screen not built yet!");
        });

        buttonPanel.add(btnAddAsset);
        buttonPanel.add(btnRemoveAsset);
        buttonPanel.add(btnViewDetails);
        buttonPanel.add(btnHome);

        add(infoPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.EAST);
    }
}