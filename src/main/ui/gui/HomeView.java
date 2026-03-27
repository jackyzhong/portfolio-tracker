package ui.gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.awt.*;
import java.text.NumberFormat;
import java.util.List;

import model.Asset;
import ui.JsonHandler;

/**
 * Represents the home view of the app.
 * User is shown portfolio stats (total capital deployed, realized proceeds, cash flow, positions)
 * Load and Save buttons, and Summary of Assets
 */

@ExcludeFromJacocoGeneratedReport
public class HomeView extends JPanel {
    private MainFrame parentFrame;
    private JsonHandler jsonHandler;
    private List<Asset> currentPortfolio;

    // UI Labels that need to be updated with live data
    private JLabel lblCapitalDeployed;
    private JLabel lblRealizedProceeds;
    private JLabel lblNetCashFlow;
    private JLabel lblActivePositions;

    public HomeView(MainFrame parentFrame) {
        jsonHandler = new JsonHandler();
        this.parentFrame = parentFrame;
        setLayout(new BorderLayout(10, 10));
        currentPortfolio = parentFrame.getPortfolio(); 

        JPanel infoPanel = getLeftPanel();

        // nav buttons on right side
        JPanel buttonPanel = new JPanel(new GridLayout(3, 1, 0, 20));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(40, 20, 40, 20));

        JButton btnSummary = new JButton("Asset Summary");
        JButton btnLoad = new JButton("Load Data");
        JButton btnSave = new JButton("Save Data");

        actionListeners(parentFrame, infoPanel, buttonPanel, btnSummary, btnLoad, btnSave);
        
        // Run once on startup to show $0.00 properly
        refreshData(); 
    }

    // REQUIRES: Buttons initialized
    // EFFECTS: Assigns action listeners to each button initialized in constructor 
    private void actionListeners(MainFrame parentFrame, JPanel infoPanel, JPanel buttonPanel, JButton btnSummary,
            JButton btnLoad, JButton btnSave) {
        btnSummary.addActionListener(e -> {
            parentFrame.switchToCard("SUMMARY_SCREEN");
        });

        btnLoad.addActionListener(e -> {
            jsonHandler.loadPortfolio(currentPortfolio);
            refreshData();
        });

        btnSave.addActionListener(e -> {
            jsonHandler.savePortfolio(currentPortfolio);
        });

        buttonPanel.add(btnSummary);
        buttonPanel.add(btnLoad);
        buttonPanel.add(btnSave);

        add(infoPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.EAST);

        this.addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentShown(java.awt.event.ComponentEvent e) {
                refreshData();
            }
        });
    }

    // EFFECTS: Sets up left panel of the home view with financial dash
    private JPanel getLeftPanel() {
        // left side, financial Dashboard
        JPanel infoPanel = new JPanel(new BorderLayout());
        infoPanel.setBackground(new Color(45, 45, 45));
        infoPanel.setBorder(new EmptyBorder(40, 40, 40, 40));

        // header for the dashboard
        JLabel headerLabel = new JLabel("Portfolio Overview");
        headerLabel.setForeground(Color.WHITE);
        headerLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        headerLabel.setBorder(new EmptyBorder(0, 0, 30, 0));
        infoPanel.add(headerLabel, BorderLayout.NORTH);

        // 2x2 Grid for metric cards
        JPanel gridPanel = new JPanel(new GridLayout(2, 2, 25, 25));
        gridPanel.setBackground(new Color(45, 45, 45));

        // initialize the tracking labels with default values
        lblCapitalDeployed = new JLabel("$0.00");
        lblRealizedProceeds = new JLabel("$0.00");
        lblNetCashFlow = new JLabel("$0.00");
        lblActivePositions = new JLabel("0");

        // add cards to grid
        gridPanel.add(createMetricCard("Total Capital Deployed", lblCapitalDeployed));
        gridPanel.add(createMetricCard("Total Realized Proceeds", lblRealizedProceeds));
        gridPanel.add(createMetricCard("Net Cash Flow", lblNetCashFlow));
        gridPanel.add(createMetricCard("Active Positions", lblActivePositions));

        infoPanel.add(gridPanel, BorderLayout.CENTER);
        return infoPanel;
    }

    // EFFECTS: iterates through the portfolio, recalculates totals, and updates UI
    @SuppressWarnings("methodlength") // 26 lines, 1 line over 25 limit
    public void refreshData() {
        long totalBuysCents = 0;
        long totalSellsCents = 0;
        int activeCount = 0;

        currentPortfolio = parentFrame.getPortfolio();

        if (currentPortfolio != null) {
            for (Asset asset : currentPortfolio) {
                totalBuysCents += asset.getTotalDollarBuys();
                totalSellsCents += asset.getTotalDollarSells();

                if (asset.getCurrentQuantity() > 0) {
                    activeCount++;
                }
            }
        }

        long netCashFlowCents = totalSellsCents - totalBuysCents;

        // format the cents into properly displayed currency strings
        NumberFormat formatter = NumberFormat.getCurrencyInstance();
        
        lblCapitalDeployed.setText(formatter.format(totalBuysCents / 100.0));
        lblRealizedProceeds.setText(formatter.format(totalSellsCents / 100.0));
        lblNetCashFlow.setText(formatter.format(netCashFlowCents / 100.0));
        lblActivePositions.setText(String.valueOf(activeCount));

        // colour code the cash flow 
        if (totalSellsCents >= 1) {
            lblRealizedProceeds.setForeground(new Color(76, 175, 80));
        } else {
            lblRealizedProceeds.setForeground(new Color(244, 67, 54));
        }
    }

    // EFFECTS: Helper method to build a visually clean "Card" for each metric
    private JPanel createMetricCard(String title, JLabel valueLabel) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(new Color(60, 63, 65));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(80, 80, 80), 1, true),
                new EmptyBorder(15, 15, 15, 15)
        ));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setForeground(new Color(180, 180, 180));
        titleLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));

        valueLabel.setForeground(Color.WHITE);
        valueLabel.setFont(new Font("SansSerif", Font.BOLD, 24));

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.SOUTH);

        return card;
    }
}