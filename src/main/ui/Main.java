package ui;

import javax.swing.SwingUtilities;
import javax.swing.Timer;
import java.util.ArrayList;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import ui.gui.MainFrame;
import ui.gui.SplashScreen;

@ExcludeFromJacocoGeneratedReport
public class Main {

    public static void main(String[] args) throws Exception {
        SwingUtilities.invokeLater(() -> {
            
            // Splash screen
            SplashScreen splash = new SplashScreen();
            splash.showSplash();

            // Timer for splash screen
            Timer timer = new Timer(1500, e -> {
                
                // Hide the splash screen
                splash.hideSplash();

                // Launch the main application
                new MainFrame(new ArrayList<>()).setVisible(true);
            });

            // Ensure the timer only triggers once, then start it
            timer.setRepeats(false);
            timer.start();
        });
    }
}