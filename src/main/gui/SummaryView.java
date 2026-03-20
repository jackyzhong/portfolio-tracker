package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.text.NumberFormat;
import java.util.List;
import model.Asset;

public class SummaryView extends JPanel {
    private MainFrame parentFrame;
    private JTable assetTable;
    private DefaultTableModel tableModel;

    public SummaryView(MainFrame parentFrame) {
        this.parentFrame = parentFrame;
        setLayout(new BorderLayout(10, 10));

        // asset list (using JPanel)
        JPanel infoPanel = new JPanel(new BorderLayout());
        infoPanel.setBackground(new Color(60, 63, 65));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); 

        // table model
        String[] columnNames = {"Asset ID", "Units Held", "Total Cost Basis"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        assetTable = new JTable(tableModel);
        assetTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // table style
        assetTable.setBackground(new Color(60, 63, 65));
        assetTable.setForeground(Color.WHITE);
        assetTable.setGridColor(new Color(80, 80, 80));
        assetTable.setRowHeight(30);
        
        // highlight when clicking row
        assetTable.setSelectionBackground(new Color(75, 110, 175)); 
        assetTable.setSelectionForeground(Color.WHITE);

        // header style
        JTableHeader header = assetTable.getTableHeader();
        header.setBackground(new Color(45, 45, 45));
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(100, 35));

        // enable scrolling for table
        JScrollPane scrollPane = new JScrollPane(assetTable);
        scrollPane.getViewport().setBackground(new Color(60, 63, 65)); 
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 80))); 
        
        infoPanel.add(scrollPane, BorderLayout.CENTER);

        // navigation and action buttons
        JPanel buttonPanel = new JPanel(new GridLayout(4, 1, 0, 20));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(40, 20, 40, 20));

        JButton btnAddAsset = new JButton("Add Asset");
        JButton btnRemoveAsset = new JButton("Remove Asset");
        JButton btnViewDetails = new JButton("View Details");
        JButton btnHome = new JButton("Return Home");

        // action listeners
        btnHome.addActionListener(e -> {
            parentFrame.switchToCard("HOME_SCREEN");
        });
        
        btnViewDetails.addActionListener(e -> {
             int selectedRow = assetTable.getSelectedRow();
             if (selectedRow == -1) {
                 // show warning if nothing selected
                 JOptionPane.showMessageDialog(this, "Please select an asset from the list first.", "No Selection", JOptionPane.WARNING_MESSAGE);
             } else {
                 String assetName = (String) tableModel.getValueAt(selectedRow, 0);
                 System.out.println("User wants to view details for: " + assetName);
                 // TODO: parentFrame.switchToCard("DETAILS_SCREEN");
             }
        });

        btnRemoveAsset.addActionListener(e -> {
            // get the selected row index from the JTable
            int selectedRow = assetTable.getSelectedRow();
            
            // -1 means no row is currently highlighted
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, 
                    "Please select an asset from the list first.", 
                    "No Selection", 
                    JOptionPane.WARNING_MESSAGE);
                return; // Stop running the method here
            }

            // confirm dialog
            RemoveConfirmDialog confirmDialog = new RemoveConfirmDialog(parentFrame);

            confirmDialog.setVisible(true);

            if (confirmDialog.isConfirmed()) {
                String assetName = (String) tableModel.getValueAt(selectedRow, 0);
                List<Asset> portfolio = parentFrame.getPortfolio();
                portfolio.removeIf(asset -> asset.getName().equals(assetName));
                refreshData();
                
                System.out.println("Removed asset: " + assetName);
            }
        });

        btnAddAsset.addActionListener(e -> {
            AddAssetDialog addDialog = new AddAssetDialog(parentFrame);
            addDialog.setVisible(true); 

            String newTicker = addDialog.getAssetName();

            // if user typed something and didn't click cancel
            if (newTicker != null) {
                java.util.List<model.Asset> portfolio = parentFrame.getPortfolio();
                
                // prevent duplicate assets
                boolean exists = false;
                for (model.Asset a : portfolio) {
                    if (a.getName().equals(newTicker)) {
                        exists = true;
                        break;
                    }
                }

                if (exists) {
                    JOptionPane.showMessageDialog(this, 
                        "Asset " + newTicker + " is already in your portfolio.", 
                        "Duplicate Asset", 
                        JOptionPane.WARNING_MESSAGE);
                } else {
                    // Create the new asset and add it to the source of truth
                    model.Asset newAsset = new model.Asset(newTicker);
                    portfolio.add(newAsset);
                    
                    // Refresh the JTable so the new blank asset instantly appears
                    refreshData();
                    System.out.println("Added new asset: " + newTicker);
                }
            }
        });

        buttonPanel.add(btnAddAsset);
        buttonPanel.add(btnRemoveAsset);
        buttonPanel.add(btnViewDetails);
        buttonPanel.add(btnHome);

        add(infoPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.EAST);

        // listener to refresh data automatically whenever this screen is shown
        this.addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentShown(java.awt.event.ComponentEvent e) {
                refreshData();
            }
        });
    }

    // EFFECTS: Clears the table and populates it with the latest data from the portfolio
    public void refreshData() {
        // Clear all existing rows so we don't duplicate data
        tableModel.setRowCount(0);

        List<Asset> portfolio = parentFrame.getPortfolio();
        NumberFormat formatter = NumberFormat.getCurrencyInstance();

        if (portfolio != null) {
            for (Asset asset : portfolio) {
                String name = asset.getName();
                long units = asset.getCurrentQuantity();
                String costBasis = formatter.format(asset.getTotalDollarBuys() / 100.0);
                tableModel.addRow(new Object[]{name, units, costBasis});
            }
        }
    }
}