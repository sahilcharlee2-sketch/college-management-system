package cms.view;

import cms.controller.CMSController;
import cms.model.Unit;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * Panel for adding and viewing units.
 */
public class UnitPanel extends JPanel {

    private final CMSController controller;
    private DefaultTableModel tableModel;

    private JTextField txtCode, txtName, txtCredits, txtDescription, txtPrereqs;

    public UnitPanel(CMSController controller) {
        this.controller = controller;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(buildForm(), BorderLayout.NORTH);
        add(buildTable(), BorderLayout.CENTER);
        refreshTable();
    }

    private JPanel buildForm() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Add Unit"));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4, 6, 4, 6);
        g.fill = GridBagConstraints.HORIZONTAL;

        txtCode        = new JTextField(8);
        txtName        = new JTextField(14);
        txtCredits     = new JTextField(4);
        txtDescription = new JTextField(18);
        txtPrereqs     = new JTextField(12);

        String[] labels = {"Code:", "Name:", "Credits:", "Description:", "Prerequisites:"};
        JTextField[] fields = {txtCode, txtName, txtCredits, txtDescription, txtPrereqs};

        for (int i = 0; i < labels.length; i++) {
            g.gridx = (i % 2) * 2;
            g.gridy = i / 2;
            g.weightx = 0;
            form.add(new JLabel(labels[i]), g);
            g.gridx++;
            g.weightx = 1;
            form.add(fields[i], g);
        }

        JButton btnAdd = new JButton("Add Unit");
        btnAdd.addActionListener(e -> addUnit());
        JButton btnSort = new JButton("Sort by Code");
        btnSort.addActionListener(e -> { controller.sortUnitsByCode(); refreshTable(); });

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnPanel.add(btnAdd);
        btnPanel.add(btnSort);
        g.gridx = 0; g.gridy = 3; g.gridwidth = 4;
        form.add(btnPanel, g);
        return form;
    }

    private JScrollPane buildTable() {
        tableModel = new DefaultTableModel(
            new String[]{"Code", "Name", "Credits", "Description", "Prerequisites"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(tableModel);
        table.setRowHeight(22);
        return new JScrollPane(table);
    }

    private void addUnit() {
        String code  = txtCode.getText().trim();
        String name  = txtName.getText().trim();
        String cred  = txtCredits.getText().trim();
        String desc  = txtDescription.getText().trim();
        String pre   = txtPrereqs.getText().trim();

        if (code.isEmpty() || name.isEmpty() || cred.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Code, Name, and Credits are required.");
            return;
        }
        int credits;
        try { credits = Integer.parseInt(cred); } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Credits must be a number."); return;
        }

        boolean added = controller.addUnit(new Unit(code, name, credits, desc, pre));
        if (added) {
            clearForm();
            refreshTable();
        } else {
            JOptionPane.showMessageDialog(this, "Unit code already exists.");
        }
    }

    private void clearForm() {
        txtCode.setText(""); txtName.setText(""); txtCredits.setText("");
        txtDescription.setText(""); txtPrereqs.setText("");
    }

    public void refreshTable() {
        tableModel.setRowCount(0);
        for (Unit u : controller.getUnits()) {
            tableModel.addRow(new Object[]{
                u.getCode(), u.getName(), u.getCredits(), u.getDescription(), u.getPrerequisites()
            });
        }
    }
}
