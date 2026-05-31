package cms.view;

import cms.controller.CMSController;
import cms.model.Student;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * Panel for registering students.
 */
public class StudentPanel extends JPanel {

    private final CMSController controller;
    private DefaultTableModel tableModel;

    private JTextField txtId, txtName, txtEmail;

    public StudentPanel(CMSController controller) {
        this.controller = controller;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(buildForm(), BorderLayout.NORTH);
        add(buildTable(), BorderLayout.CENTER);
        refreshTable();
    }

    private JPanel buildForm() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Register Student"));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4, 6, 4, 6); g.fill = GridBagConstraints.HORIZONTAL;

        txtId    = new JTextField(10);
        txtName  = new JTextField(16);
        txtEmail = new JTextField(16);

        String[] lbls = {"Student ID:", "Name:", "Email:"};
        JTextField[] flds = {txtId, txtName, txtEmail};
        for (int i = 0; i < lbls.length; i++) {
            g.gridx = (i % 2) * 2; g.gridy = i / 2; g.weightx = 0;
            form.add(new JLabel(lbls[i]), g);
            g.gridx++; g.weightx = 1; form.add(flds[i], g);
        }

        JButton btnAdd  = new JButton("Register Student");
        btnAdd.addActionListener(e -> addStudent());
        JButton btnSort = new JButton("Sort by Name");
        btnSort.addActionListener(e -> { controller.sortStudentsByName(); refreshTable(); });

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnPanel.add(btnAdd); btnPanel.add(btnSort);
        g.gridx = 0; g.gridy = 2; g.gridwidth = 4;
        form.add(btnPanel, g);
        return form;
    }

    private JScrollPane buildTable() {
        tableModel = new DefaultTableModel(new String[]{"ID", "Name", "Email"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(tableModel);
        table.setRowHeight(22);
        return new JScrollPane(table);
    }

    private void addStudent() {
        String id   = txtId.getText().trim();
        String name = txtName.getText().trim();
        String em   = txtEmail.getText().trim();
        if (id.isEmpty() || name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "ID and Name are required."); return;
        }
        boolean added = controller.addStudent(new Student(id, name, em));
        if (added) { txtId.setText(""); txtName.setText(""); txtEmail.setText(""); refreshTable(); }
        else JOptionPane.showMessageDialog(this, "Student ID already exists.");
    }

    public void refreshTable() {
        tableModel.setRowCount(0);
        for (Student s : controller.getStudents())
            tableModel.addRow(new Object[]{s.getId(), s.getName(), s.getEmail()});
    }
}
