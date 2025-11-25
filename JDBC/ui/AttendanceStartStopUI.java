package ui;

import model.Attendance;
import service.AttendanceService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.sql.Timestamp;

public class AttendanceStartStopUI extends JFrame {
    private AttendanceService attendanceService = new AttendanceService();
    private int employeeId;
    private JButton checkInBtn;
    private JButton checkOutBtn;
    private Timestamp checkInTime;

    public AttendanceStartStopUI(int employeeId) {
        this.employeeId = employeeId;
        setTitle("Start/Stop Attendance");
        setSize(300, 200);
        setDefaultCloseOperation(J
