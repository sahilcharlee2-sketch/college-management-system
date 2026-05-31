package cms.view;

import cms.controller.CMSController;

import javax.swing.*;

/**
 * Entry point for the College Management System GUI application.
 */
public class MainApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CMSController controller = new CMSController();
            MainFrame frame = new MainFrame(controller);
            frame.setVisible(true);
        });
    }
}
