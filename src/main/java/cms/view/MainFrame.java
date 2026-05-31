package cms.view;

import cms.controller.CMSController;

import javax.swing.*;
import java.awt.*;

/**
 * Main application window. Uses a JTabbedPane to host all feature panels.
 */
public class MainFrame extends JFrame {

    private final CMSController controller;

    public MainFrame(CMSController controller) {
        this.controller = controller;
        setTitle("College Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 650);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Header
        JLabel header = new JLabel("College Management System", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 20));
        header.setBorder(BorderFactory.createEmptyBorder(12, 0, 8, 0));
        add(header, BorderLayout.NORTH);

        // Tabs
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Units",         new UnitPanel(controller));
        tabs.addTab("Unit Offerings", new OfferingPanel(controller));
        tabs.addTab("Instructors",   new InstructorPanel(controller));
        tabs.addTab("Students",      new StudentPanel(controller));
        tabs.addTab("Enrolments",    new EnrolmentPanel(controller));
        tabs.addTab("Reports",       new ReportPanel(controller));
        add(tabs, BorderLayout.CENTER);
    }
}
