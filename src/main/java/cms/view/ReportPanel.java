package cms.view;

import cms.controller.CMSController;

import javax.swing.*;
import java.awt.*;

/**
 * Panel for generating and displaying reports.
 */
public class ReportPanel extends JPanel {

    private final CMSController controller;
    private JTextArea txtArea;

    public ReportPanel(CMSController controller) {
        this.controller = controller;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnPanel.setBorder(BorderFactory.createTitledBorder("Generate Reports"));

        JButton btnEnrolment  = new JButton("Student Enrolment Report");
        JButton btnAllocation = new JButton("Class Allocation Report");

        btnEnrolment.addActionListener(e -> txtArea.setText(controller.generateEnrolmentReport()));
        btnAllocation.addActionListener(e -> txtArea.setText(controller.generateClassAllocationReport()));

        btnPanel.add(btnEnrolment);
        btnPanel.add(btnAllocation);
        add(btnPanel, BorderLayout.NORTH);

        txtArea = new JTextArea();
        txtArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txtArea.setEditable(false);
        add(new JScrollPane(txtArea), BorderLayout.CENTER);
    }
}
