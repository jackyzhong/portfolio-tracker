package gui;

import javax.swing.*;
import java.awt.*;

public class HomeView extends JPanel {
    private MainFrame parentFrame;

    public HomeView(MainFrame parentFrame) {
        this.parentFrame = parentFrame;
        setLayout(new BorderLayout(10, 10));

        // left side, pie chart
        JPanel infoPanel = new JPanel(new GridBagLayout());
        infoPanel.setBackground(new Color(45, 45, 45));
        JLabel chartLabel = new JLabel("Pie Chart Placeholder");
        chartLabel.setForeground(Color.WHITE);
        infoPanel.add(chartLabel);

        // right side, nav buttons
        JPanel buttonPanel = new JPanel(new GridLayout(3, 1, 0, 20));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(40, 20, 40, 20));

        JButton btnSummary = new JButton("Asset Summary");
        JButton btnLoad = new JButton("Load Data");
        JButton btnSave = new JButton("Save Data");

        // action listener
        btnSummary.addActionListener(e -> {
            parentFrame.switchToCard("SUMMARY_SCREEN");
        });

        buttonPanel.add(btnSummary);
        buttonPanel.add(btnLoad);
        buttonPanel.add(btnSave);

        add(infoPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.EAST);
    }
}