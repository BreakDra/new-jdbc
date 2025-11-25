package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AdminDashboard extends JFrame {
    public AdminDashboard() {
        setTitle("Admin Dashboard");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 1));

        JButton employeeBtn = new JButton("Manage Employees");
        employeeBtn.addActionListener(e -> new EmployeeManagementUI());
        add(employeeBtn);

        JButton departmentBtn = new JButton("Manage Departments");
        departmentBtn.addActionListener(e -> new DepartmentManagementUI());
        add(departmentBtn);

        JButton positionBtn = new JButton("Manage Positions");
        positionBtn.addActionListener(e -> new PositionManagementUI());
        add(positionBtn);

        JButton shiftBtn = new JButton("Manage Shifts");
        shiftBtn.addActionListener(e -> new ShiftManagementUI());
        add(shiftBtn);

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.addActionListener(e -> {
            new LoginUI();
            dispose();
        });
        add(logoutBtn);

        setVisible(true);
    }
}