package gui;

import javax.swing.*;
import java.awt.*;
import java.util.List;

import model.Asset;


public class MainFrame extends JFrame {

    private CardLayout cardLayout;
    private JPanel cardPanel;
    private List<Asset> userPortfolio;

    public MainFrame(List<Asset> givenPortfolio) {
        userPortfolio = givenPortfolio;

        super("Investment Ledger");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1024,600);
        setLocationRelativeTo(null);

        // initialize CardLayout and main screen
        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        // instantiate screens
        HomeView homeCard = new HomeView(this);
        SummaryView summaryCard = new SummaryView(this);

        // add screens to cardPanel
        cardPanel.add("HOME_SCREEN", homeCard);
        cardPanel.add( "SUMMARY_SCREEN", summaryCard);

        // add the main cardPanel container to the window
        add(cardPanel);
        
        // start by showing the home screen
        cardLayout.show(cardPanel, "HOME_SCREEN");
    }
    
    public void switchToCard(String cardName) {
        cardLayout.show(cardPanel, cardName);
    }

    public List<Asset> getPortfolio() {
        return userPortfolio;
    }

}
