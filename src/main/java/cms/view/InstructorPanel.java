package cms.view;

import cms.controller.CMSController;
import cms.model.Instructor;
import cms.model.UnitOffering;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * Panel for registering instructors and assigning them to unit offerings.
 */
public class InstructorPanel extends JPanel {

    private final CMSController controller;
    private DefaultTableModel tableModel;

    private JTextField txtId, txtName, txtEmail, txtDept;
    private JComboBox<String> cmbInstructor, cmbOffering;

    public InstructorPanel(CMSController controller) {
        this.controller = controller;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel top = new JPanel(new GridLayout(1, 2, 10, 0));
        top.add(buildRegisterForm());
        top.add(buildAssignForm());
        add(top, BorderLayout.NORTH);
        add(buildTable(), BorderLayout.CENTER);
        refreshTable();
    }

    private JPanel buildRegisterForm() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Register Instructor"));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4, 6, 4, 6); g.fill = GridBagConstraints.HORIZONTAL;

        txtId   = new JTextField(10);
        txtName = new JTextField(14);
        txtEmail= new JTextField(14);
        txtDept = new JTextField(14);

        String[] lbls = {"ID:", "Name:", "Email:", "Department:"};
        JTextField[] flds = {txtId, txtName, txtEmail, txtDept};
        for (int i = 0; i < lbls.length; i++) {
            g.gridx = 0; g.gridy = i; g.weightx = 0; form.add(new JLabel(lbls[i]), g);
            g.gridx = 1; g.weightx = 1; form.add(flds[i], g);
        }
        JButton btn = new JButton("Register");
        btn.addActionListener(e -> addInstructor());
        g.gridx = 0; g.gridy = lbls.length; g.gridwidth = 2;
        form.add(btn, g);
        return form;
    }

    private JPanel buildAssignForm() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Assign to Offering"));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4, 6, 4, 6); g.fill = GridBagConstraints.HORIZONTAL;

        cmbInstructor = new JComboBox<>();
        cmbOffering   = new JComboBox<>();
        refreshCombos();

        g.gridx = 0; g.gridy = 0; g.weightx = 0; form.add(new JLabel("Instructor:"), g);
        g.gridx = 1; g.weightx = 1; form.add(cmbInstructor, g);
        g.gridx = 0; g.gridy = 1; g.weightx = 0; form.add(new JLabel("Offering:"), g);
        g.gridx = 1; g.weightx = 1; form.add(cmbOffering, g);

        JButton btn = new JButton("Assign");
        btn.addActionListener(e -> assignInstructor());
        g.gridx = 0; g.gridy = 2; g.gridwidth = 2; form.add(btn, g);
        return form;
    }

    private JScrollPane buildTable() {
        tableModel = new DefaultTableModel(
            new String[]{"ID", "Name", "Email", "Department"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(tableModel);
        table.setRowHeight(22);
        return new JScrollPane(table);
    }

    private void addInstructor() {
        String id   = txtId.getText().trim();
        String name = txtName.getText().trim();
        String em   = txtEmail.getText().trim();
        String dept = txtDept.getText().trim();
        if (id.isEmpty() || name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "ID and Name are required."); return;
        }
        boolean added = controller.addInstructor(new Instructor(id, name, em, dept));
        if (added) { txtId.setText(""); txtName.setText(""); txtEmail.setText(""); txtDept.setText("");
            refreshTable(); refreshCombos();
        } else JOptionPane.showMessageDialog(this, "Instructor ID already exists.");
    }

    private void assignInstructor() {
        String instrId  = (String) cmbInstructor.getSelectedItem();
        String offId    = (String) cmbOffering.getSelectedItem();
        if (instrId == null || offId == null) {
            JOptionPane.showMessageDialog(this, "Select instructor and offering."); return;
        }
        boolean ok = controller.assignInstructorToOffering(instrId, offId);
        if (ok) { JOptionPane.showMessageDialog(this, "Assigned successfully."); refreshTable(); }
        else JOptionPane.showMessageDialog(this, "Assignment failed.");
    }

    public void refreshCombos() {
        cmbInstructor.removeAllItems();
        for (Instructor i : controller.getInstructors()) cmbInstructor.addItem(i.getId());
        cmbOffering.removeAllItems();
        for (UnitOffering o : controller.getOfferings()) cmbOffering.addItem(o.getOfferingId());
    }

    public void refreshTable() {
        tableModel.setRowCount(0);
        for (Instructor i : controller.getInstructors())
            tableModel.addRow(new Object[]{i.getId(), i.getName(), i.getEmail(), i.getDepartment()});
    }
}
