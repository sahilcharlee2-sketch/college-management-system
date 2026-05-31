package cms.view;

import cms.controller.CMSController;
import cms.model.Enrolment;
import cms.model.Student;
import cms.model.UnitOffering;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

/**
 * Panel for enrolling students in unit offerings and viewing enrolment history with filtering.
 */
public class EnrolmentPanel extends JPanel {

    private final CMSController controller;
    private DefaultTableModel tableModel;

    private JComboBox<String> cmbStudent, cmbOffering;
    private JTextField txtFilterStudent, txtFilterOffering;

    public EnrolmentPanel(CMSController controller) {
        this.controller = controller;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel top = new JPanel(new GridLayout(1, 2, 10, 0));
        top.add(buildEnrolForm());
        top.add(buildFilterForm());
        add(top, BorderLayout.NORTH);
        add(buildTable(), BorderLayout.CENTER);
        refreshTable(controller.getEnrolments());
    }

    private JPanel buildEnrolForm() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Enrol Student"));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4, 6, 4, 6); g.fill = GridBagConstraints.HORIZONTAL;

        cmbStudent  = new JComboBox<>();
        cmbOffering = new JComboBox<>();
        refreshCombos();

        g.gridx = 0; g.gridy = 0; g.weightx = 0; form.add(new JLabel("Student:"), g);
        g.gridx = 1; g.weightx = 1; form.add(cmbStudent, g);
        g.gridx = 0; g.gridy = 1; g.weightx = 0; form.add(new JLabel("Offering:"), g);
        g.gridx = 1; g.weightx = 1; form.add(cmbOffering, g);

        JButton btn = new JButton("Enrol");
        btn.addActionListener(e -> enrolStudent());
        g.gridx = 0; g.gridy = 2; g.gridwidth = 2; form.add(btn, g);
        return form;
    }

    private JPanel buildFilterForm() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Filter Enrolments"));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4, 6, 4, 6); g.fill = GridBagConstraints.HORIZONTAL;

        txtFilterStudent  = new JTextField(10);
        txtFilterOffering = new JTextField(10);

        g.gridx = 0; g.gridy = 0; g.weightx = 0; form.add(new JLabel("By Student ID:"), g);
        g.gridx = 1; g.weightx = 1; form.add(txtFilterStudent, g);
        g.gridx = 0; g.gridy = 1; g.weightx = 0; form.add(new JLabel("By Offering ID:"), g);
        g.gridx = 1; g.weightx = 1; form.add(txtFilterOffering, g);

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnFilter = new JButton("Filter");
        JButton btnClear  = new JButton("Show All");
        btnFilter.addActionListener(e -> applyFilter());
        btnClear.addActionListener(e -> { txtFilterStudent.setText(""); txtFilterOffering.setText("");
            refreshTable(controller.getEnrolments()); });
        btns.add(btnFilter); btns.add(btnClear);
        g.gridx = 0; g.gridy = 2; g.gridwidth = 2; form.add(btns, g);
        return form;
    }

    private JScrollPane buildTable() {
        tableModel = new DefaultTableModel(
            new String[]{"Enrolment ID", "Student", "Offering ID", "Date"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(tableModel);
        table.setRowHeight(22);
        return new JScrollPane(table);
    }

    private void enrolStudent() {
        String sid = (String) cmbStudent.getSelectedItem();
        String oid = (String) cmbOffering.getSelectedItem();
        if (sid == null || oid == null) {
            JOptionPane.showMessageDialog(this, "Select student and offering."); return;
        }
        boolean ok = controller.enrollStudent(sid, oid);
        if (ok) { refreshTable(controller.getEnrolments()); }
        else JOptionPane.showMessageDialog(this, "Enrolment failed or already exists.");
    }

    private void applyFilter() {
        String sid = txtFilterStudent.getText().trim();
        String oid = txtFilterOffering.getText().trim();

        ArrayList<Enrolment> result;
        if (!sid.isEmpty()) {
            result = controller.getEnrolmentsByStudent(sid);
        } else if (!oid.isEmpty()) {
            result = controller.getEnrolmentsByOffering(oid);
        } else {
            result = controller.getEnrolments();
        }
        refreshTable(result);
    }

    public void refreshCombos() {
        cmbStudent.removeAllItems();
        for (Student s : controller.getStudents()) cmbStudent.addItem(s.getId());
        cmbOffering.removeAllItems();
        for (UnitOffering o : controller.getOfferings()) cmbOffering.addItem(o.getOfferingId());
    }

    public void refreshTable(ArrayList<Enrolment> list) {
        tableModel.setRowCount(0);
        for (Enrolment e : list)
            tableModel.addRow(new Object[]{
                e.getEnrolmentId(), e.getStudent().getName(),
                e.getOffering().getOfferingId(), e.getEnrolmentDate()
            });
    }
}
