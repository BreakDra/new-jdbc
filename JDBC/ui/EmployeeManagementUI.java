package ui;

import model.Employee;
import service.EmployeeService;
import dao.DepartmentDAO;
import dao.PositionDAO;
import model.Department;
import model.Position;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

public class EmployeeManagementUI extends JFrame {
    private EmployeeService employeeService = new EmployeeService();
    private DepartmentDAO departmentDAO = new DepartmentDAO();
    private PositionDAO positionDAO = new PositionDAO();
    private JTable table;
    private DefaultTableModel tableModel;

    public EmployeeManagementUI() {
        setTitle("Employee Management");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Table
        tableModel = new DefaultTableModel(new String[]{"ID", "Name", "Email", "Hire Date", "Department", "Position"}, 0);
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel();
        JButton addBtn = new JButton("Add");
        addBtn.addActionListener(new AddAction());
        buttonPanel.add(addBtn);

        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener(e -> loadEmployees());
        buttonPanel.add(refreshBtn);

        add(buttonPanel, BorderLayout.SOUTH);

        loadEmployees();
        setVisible(true);
    }

    private void loadEmployees() {
        try {
            tableModel.setRowCount(0);
            List<Employee> employees = employeeService.getAllEmployees();
            for (Employee emp : employees) {
                tableModel.addRow(new Object[]{emp.getId(), emp.getName(), emp.getEmail(), emp.getHireDate(), emp.getDepartmentId(), emp.getPositionId()});
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading employees: " + e.getMessage());
        }
    }

    private class AddAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            // Simple dialog for adding employee
            JTextField nameField = new JTextField();
            JTextField emailField = new JTextField();
            JTextField hireDateField = new JTextField("YYYY-MM-DD");
            JComboBox<String> deptCombo = new JComboBox<>();
            JComboBox<String> posCombo = new JComboBox<>();

            try {
                for (Department d : departmentDAO.getAllDepartments()) deptCombo.addItem(d.getId() + " - " + d.getName());
                for (Position p : positionDAO.getAllPositions()) posCombo.addItem(p.getId() + " - " + p.getTitle());
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Error loading combos: " + ex.getMessage());
            }

            Object[] fields = {"Name:", nameField, "Email:", emailField, "Hire Date:", hireDateField, "Department:", deptCombo, "Position:", posCombo};
            int result = JOptionPane.showConfirmDialog(null, fields, "Add Employee", JOptionPane.OK_CANCEL_OPTION);
            if (result == JOptionPane.OK_OPTION) {
                try {
                    Employee emp = new Employee();
                    emp.setName(nameField.getText());
                    emp.setEmail(emailField.getText());
                    emp.setHireDate(Date.valueOf(hireDateField.getText()));
                    emp.setDepartmentId(Integer.parseInt(((String) deptCombo.getSelectedItem()).split(" - ")[0]));
                    emp.setPositionId(Integer.parseInt(((String) posCombo.getSelectedItem()).split(" - ")[0]));
                    employeeService.addEmployee(emp);
                    loadEmployees();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error adding employee: " + ex.getMessage());
                }
            }
        }
    }
}
