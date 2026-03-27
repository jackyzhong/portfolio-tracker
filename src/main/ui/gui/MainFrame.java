package ui.gui;

import javax.swing.*;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.awt.*;
import java.util.List;

import model.Asset;


// Main window frame that holds the "cards" of each actual app screen
@ExcludeFromJacocoGeneratedReport
public class MainFrame extends JFrame {

    private CardLayout cardLayout;
    private JPanel cardPanel;
    private List<Asset> userPortfolio;
    private AssetDetailView detailCard;

    public MainFrame(List<Asset> givenPortfolio) {
        super("Portfolio Tracker");
        userPortfolio = givenPortfolio;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1024,600);
        setLocationRelativeTo(null);

        // initialize CardLayout and main screen
        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        // instantiate screens
        HomeView homeCard = new HomeView(this);
        SummaryView summaryCard = new SummaryView(this);
        detailCard = new AssetDetailView(this);


        // add screens to cardPanel
        cardPanel.add("HOME_SCREEN", homeCard);
        cardPanel.add("SUMMARY_SCREEN", summaryCard);
        cardPanel.add("DETAILS_SCREEN",detailCard);

        // add the main cardPanel container to the window
        add(cardPanel);
        
        // start by showing the home screen
        cardLayout.show(cardPanel, "HOME_SCREEN");
    }
    
    // EFFECTS: Displays the given cardPanel
    public void switchToCard(String cardName) {
        cardLayout.show(cardPanel, cardName);
    }

    public AssetDetailView getDetailView() { 
        return detailCard; 
    }

    public List<Asset> getPortfolio() {
        return userPortfolio;
    }

}
