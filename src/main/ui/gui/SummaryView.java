package ui.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.awt.*;
import java.text.NumberFormat;
import java.util.List;
import model.Asset;
import model.EventLog;
import model.Event;

/**
 * Represents the summary view of the user's portfolio.
 * Displays a list of all assets held and provides navigation to add, remove, or view details.
 */
@ExcludeFromJacocoGeneratedReport
public class SummaryView extends JPanel {
    private MainFrame parentFrame;
    private JTable assetTable;
    private DefaultTableModel tableModel;

    // Control Buttons
    private JButton btnAddAsset;
    private JButton btnRemoveAsset;
    private JButton btnViewDetails;
    private JButton btnHome;

    // EFFECTS: Constructs the summary view with an asset table and action buttons
    public SummaryView(MainFrame parentFrame) {
        this.parentFrame = parentFrame;
        setLayout(new BorderLayout());

        setupLeftPanel();
        setupRightPanel();
        addActionListeners();
        setupRefreshListener();
    }

    // MODIFIES: this
    // EFFECTS: Initializes the asset table and scroll pane
    private void setupLeftPanel() {
        String[] columnNames = {"Asset ID", "Units Held", "Total Cost Basis"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        assetTable = new JTable(tableModel);
        assetTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane scrollPane = new JScrollPane(assetTable);
        add(scrollPane, BorderLayout.CENTER);
    }

    // MODIFIES: this
    // EFFECTS: Initializes the right-side control buttons
    private void setupRightPanel() {
        JPanel buttonPanel = new JPanel(new GridLayout(4, 1));
        
        btnAddAsset = new JButton("Add Asset");
        btnRemoveAsset = new JButton("Remove Asset");
        btnViewDetails = new JButton("View Details");
        btnHome = new JButton("Return Home");

        buttonPanel.add(btnAddAsset);
        buttonPanel.add(btnRemoveAsset);
        buttonPanel.add(btnViewDetails);
        buttonPanel.add(btnHome);

        add(buttonPanel, BorderLayout.EAST);
    }

    // MODIFIES: this, parentFrame
    // EFFECTS: Attaches behavior to all action buttons
    private void addActionListeners() {
        btnHome.addActionListener(e -> parentFrame.switchToCard("HOME_SCREEN"));
        viewDetailsListener();
        removeAssetListener();
        addAssetListener();
    }

    // MODIFIES: parentFrame
    // EFFECTS: Switches view to asset details if an asset is selected
    private void viewDetailsListener() {
        btnViewDetails.addActionListener(e -> {
            int selectedRow = assetTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select an asset.");
                return;
            }
            
            String assetName = (String) tableModel.getValueAt(selectedRow, 0);
            Asset selectedAsset = parentFrame.getPortfolio().stream()
                    .filter(a -> a.getName().equals(assetName))
                    .findFirst().orElse(null);

            if (selectedAsset != null) {
                parentFrame.getDetailView().setAsset(selectedAsset);
                parentFrame.switchToCard("DETAILS_SCREEN");
            }
        });
    }

    // MODIFIES: this, parentFrame
    // EFFECTS: Removes the selected asset after confirmation
    private void removeAssetListener() {
        btnRemoveAsset.addActionListener(e -> {
            int selectedRow = assetTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select an asset.");
                return;
            }

            RemoveConfirmDialog confirmDialog = new RemoveConfirmDialog(parentFrame);
            confirmDialog.setVisible(true);

            if (confirmDialog.isConfirmed()) {
                String assetName = (String) tableModel.getValueAt(selectedRow, 0);
                parentFrame.getPortfolio().removeIf(asset -> asset.getName().equals(assetName));
                refreshData();
            }
        });
    }

    // MODIFIES: this, parentFrame
    // EFFECTS: Prompts for a new asset name and adds it to the portfolio if unique
    private void addAssetListener() {
        btnAddAsset.addActionListener(e -> {
            AddAssetDialog addDialog = new AddAssetDialog(parentFrame);
            addDialog.setVisible(true); 

            String newTicker = addDialog.getAssetName();
            if (newTicker != null) {
                List<Asset> portfolio = parentFrame.getPortfolio();
                
                // One-line check if the asset already exists in the list
                boolean exists = portfolio.stream().anyMatch(a -> a.getName().equals(newTicker));

                if (exists) {
                    JOptionPane.showMessageDialog(this, "Asset already exists.");
                } else {
                    portfolio.add(new Asset(newTicker));
                    refreshData();
                }
            }
        });
    }

    // MODIFIES: this
    // EFFECTS: Adds a listener to refresh data when the panel is shown
    private void setupRefreshListener() {
        this.addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentShown(java.awt.event.ComponentEvent e) {
                refreshData();
            }
        });
    }

    // MODIFIES: this
    // EFFECTS: Clears the table and populates it with the latest portfolio data
    public void refreshData() {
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

        EventLog.getInstance().logEvent(new Event("Asset summary data refreshed."));
    }
}