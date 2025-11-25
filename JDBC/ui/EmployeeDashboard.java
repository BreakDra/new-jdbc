package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EmployeeDashboard extends JFrame {
    private int employeeId;

    public EmployeeDashboard(int employeeId) {
        this.employeeId = employeeId;
        setTitle("Employee Dashboard");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 1));

        JButton historyBtn = new JButton("View Attendance History");
        historyBtn.addActionListener(e -> new AttendanceHistoryUI(employeeId));
        add(historyBtn);

        JButton startStopBtn = new JButton("Start/Stop Attendance");
        startStopBtn.addActionListener(e -> new AttendanceStartStopUI(employeeId));
        add(startStopBtn);

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.addActionListener(e -> {
            new LoginUI();
            dispose();
        });
        add(logoutBtn);

        setVisible(true);
    }
}