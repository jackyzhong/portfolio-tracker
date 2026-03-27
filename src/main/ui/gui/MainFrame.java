package ui.gui;

import javax.swing.*;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.awt.*;
import java.util.List;

import model.Asset;
import model.EventLog;
import model.Event;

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
        setSize(1024, 600);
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
        cardPanel.add("DETAILS_SCREEN", detailCard);

        // add the main cardPanel container to the window
        add(cardPanel);

        // start by showing the home screen
        cardLayout.show(cardPanel, "HOME_SCREEN");

        exitListener();
    }

    // EFFECTS: Displays the given cardPanel
    public void switchToCard(String cardName) {
        cardLayout.show(cardPanel, cardName);

        String eventName = "Screen " + cardName + " shown.";
        EventLog.getInstance().logEvent(new Event(eventName));
    }

    // EFFECTS: Listener for window close
    private void exitListener() {
        this.addWindowListener(new java.awt.event.WindowAdapter() {

            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                printLog();
            }
        });
    }

    // EFFECTS: prints all events stored in EventLog
    private void printLog() {
        System.out.println("\nEvent Log:\n");

        EventLog log = EventLog.getInstance();
        for (model.Event event : log) {
            System.out.println(event.toString());
        }
    }

    public AssetDetailView getDetailView() {
        return detailCard;
    }

    public List<Asset> getPortfolio() {
        return userPortfolio;
    }

}
