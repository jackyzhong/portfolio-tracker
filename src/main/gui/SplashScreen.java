package gui;

import javax.swing.*;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
// Splash screen displaying visual element
public class SplashScreen extends JWindow {

    public SplashScreen() {
        setSize(500, 300);
        setLocationRelativeTo(null);

        JLabel imageLabel = new JLabel("", SwingConstants.CENTER);
        ImageIcon logoIcon = new ImageIcon("./data/splash_logo.png");
        imageLabel.setIcon(logoIcon);
        add(imageLabel);
    }

    public void showSplash() {
        setVisible(true);
    }

    public void hideSplash() {
        setVisible(false);
        dispose(); 
    }
}