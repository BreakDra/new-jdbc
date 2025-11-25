package ui;

import model.Department;
import dao.DepartmentDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.List;

public class DepartmentManagementUI extends JFrame {
    private DepartmentDAO departmentDAO = new DepartmentDAO();
    private JTable table;
    private DefaultTableModel tableModel;

    public DepartmentManagementUI() {
        setTitle("Department Management");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        tableModel = new DefaultTableModel(new String[]{"ID", "Name", "Description"}, 0);
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton addBtn = new JButton("Add");
        addBtn.addActionListener(new AddAction());
        buttonPanel.add(addBtn);

        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener(e -> loadDepartments());
        buttonPanel.add(refreshBtn);

        add(buttonPanel, BorderLayout.SOUTH);

        loadDepartments();
        setVisible(true);
    }

    private void loadDepartments() {
        try {
            tableModel.setRowCount(0);
            List<Department> departments = departmentDAO.getAllDepartments();
            for (Department dept : departments) {
                tableModel.addRow(new Object[]{dept.getId(), dept.getName(), dept.getDescription()});
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading departments: " + e.getMessage());
        }
    }

    private class AddAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            JTextField nameField = new JTextField();
            JTextField descField = new JTextField();
            Object[] fields = {"Name:", nameField, "Description:", descField};
            int result = JOptionPane.showConfirmDialog(null, fields, "Add Department", JOptionPane.OK_CANCEL_OPTION);
            if (result == JOptionPane.OK_OPTION) {
                try {
                    Department dept = new Department();
                    dept.setName(nameField.getText());
                    dept.setDescription(descField.getText());
                    departmentDAO.addDepartment(dept);
                    loadDepartments();
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(null, "Error adding department: " + ex.getMessage());
                }
            }
        }
    }
}
