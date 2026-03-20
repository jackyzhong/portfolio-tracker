package ui;

import javax.swing.SwingUtilities;
import java.util.ArrayList;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import gui.MainFrame;

@ExcludeFromJacocoGeneratedReport

public class Main {

    public static void main(String[] args) throws Exception {
        SwingUtilities.invokeLater(() -> {
            new MainFrame(new ArrayList<>()).setVisible(true);
        });
    }
}
