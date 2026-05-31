package cms.view;

import cms.controller.CMSController;
import cms.model.Unit;
import cms.model.UnitOffering;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * Panel for adding and viewing unit offerings.
 */
public class OfferingPanel extends JPanel {

    private final CMSController controller;
    private DefaultTableModel tableModel;

    private JTextField txtOfferingId, txtSemester, txtYear;
    private JComboBox<String> cmbUnit;

    public OfferingPanel(CMSController controller) {
        this.controller = controller;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(buildForm(), BorderLayout.NORTH);
        add(buildTable(), BorderLayout.CENTER);
        refreshTable();
    }

    private JPanel buildForm() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Add Unit Offering"));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4, 6, 4, 6);
        g.fill = GridBagConstraints.HORIZONTAL;

        txtOfferingId = new JTextField(10);
        cmbUnit       = new JComboBox<>();
        txtSemester   = new JTextField(8);
        txtYear       = new JTextField(6);

        refreshUnitCombo();

        Object[][] rows = {
            {"Offering ID:", txtOfferingId}, {"Unit:", cmbUnit},
            {"Semester:", txtSemester},      {"Year:", txtYear}
        };
        for (int i = 0; i < rows.length; i++) {
            g.gridx = (i % 2) * 2; g.gridy = i / 2; g.weightx = 0;
            form.add(new JLabel((String) rows[i][0]), g);
            g.gridx++; g.weightx = 1;
            form.add((Component) rows[i][1], g);
        }

        JButton btnAdd = new JButton("Add Offering");
        btnAdd.addActionListener(e -> addOffering());
        g.gridx = 0; g.gridy = 2; g.gridwidth = 4;
        form.add(btnAdd, g);
        return form;
    }

    private JScrollPane buildTable() {
        tableModel = new DefaultTableModel(
            new String[]{"Offering ID", "Unit Code", "Semester", "Year", "Instructor"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(tableModel);
        table.setRowHeight(22);
        return new JScrollPane(table);
    }

    public void refreshUnitCombo() {
        cmbUnit.removeAllItems();
        for (Unit u : controller.getUnits()) cmbUnit.addItem(u.getCode());
    }

    private void addOffering() {
        String id  = txtOfferingId.getText().trim();
        String sem = txtSemester.getText().trim();
        String yr  = txtYear.getText().trim();
        String uc  = (String) cmbUnit.getSelectedItem();

        if (id.isEmpty() || sem.isEmpty() || yr.isEmpty() || uc == null) {
            JOptionPane.showMessageDialog(this, "All fields are required."); return;
        }
        Unit unit = controller.findUnitByCode(uc);
        if (unit == null) { JOptionPane.showMessageDialog(this, "Unit not found."); return; }

        boolean added = controller.addOffering(new UnitOffering(id, unit, sem, yr));
        if (added) { clearForm(); refreshTable(); }
        else JOptionPane.showMessageDialog(this, "Offering ID already exists.");
    }

    private void clearForm() {
        txtOfferingId.setText(""); txtSemester.setText(""); txtYear.setText("");
    }

    public void refreshTable() {
        tableModel.setRowCount(0);
        for (UnitOffering o : controller.getOfferings()) {
            tableModel.addRow(new Object[]{
                o.getOfferingId(), o.getUnit().getCode(), o.getSemester(), o.getYear(),
                o.getInstructor() != null ? o.getInstructor().getName() : "Unassigned"
            });
        }
    }
}
