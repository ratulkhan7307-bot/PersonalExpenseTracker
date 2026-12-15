// Student ID:251-35-200 
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import ui.ExpenseManagementGUI;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {
                UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName()
                );
            } catch (Exception e) {
                System.out.println(
                    "Look and Feel Error: " + e.getMessage()
                );
            }

            ExpenseManagementGUI gui =
                    new ExpenseManagementGUI();

            gui.setVisible(true);
        });
    }
}
