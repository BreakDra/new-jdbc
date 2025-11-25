package ui;

import model.Shift;
import dao.ShiftDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.sql.Time;
import java.util.List;

public class ShiftManagementUI extends JFrame {
    private ShiftDAO shiftDAO = new ShiftDAO();
    private JTable table;
    private DefaultTableModel tableModel;

    public ShiftManagementUI() {
        setTitle("Shift Management");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        tableModel = new DefaultTableModel(new String[]{"ID", "Name", "Start Time", "End Time"}, 0);
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton addBtn = new JButton("Add");
        addBtn.addActionListener(new AddAction());
        buttonPanel.add(addBtn);

        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener(e -> loadShifts());
        buttonPanel.add(refreshBtn);

        add(buttonPanel, BorderLayout.SOUTH);

        loadShifts();
        setVisible(true);
    }

    private void loadShifts() {
        try {
            tableModel.setRowCount(0);
            List<Shift> shifts = shiftDAO.getAllShifts();
            for (Shift shift : shifts) {
                tableModel.addRow(new Object[]{shift.getId(), shift.getName(), shift.getStartTime(), shift.getEndTime()});
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading shifts: " + e.getMessage());
        }
    }

    private class AddAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            JTextField nameField = new JTextField();
            JTextField startField = new JTextField("HH:MM:SS");
            JTextField endField = new JTextField("HH:MM:SS");
            Object[] fields = {"Name:", nameField, "Start Time:", startField, "End Time:", endField};
            int result = JOptionPane.showConfirmDialog(null, fields, "Add Shift", JOptionPane.OK_CANCEL_OPTION);
            if (result == JOptionPane.OK_OPTION) {
                try {
                    Shift shift = new Shift();
                    shift.setName(nameField.getText());
                    shift.setStartTime(Time.valueOf(startField.getText()));
                    shift.setEndTime(Time.valueOf(endField.getText()));
                    shiftDAO.addShift(shift);
                    loadShifts();
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(null, "Error adding shift: " + ex.getMessage());
                }
            }
        }
    }
}
