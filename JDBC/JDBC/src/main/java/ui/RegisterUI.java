package ui;

import dao.AccountDAO;
import dao.EmployeeDAO;
import model.Account;
import model.Employee;

import javax.swing.*;
import java.awt.*;

public class RegisterUI extends JFrame {

    private JTextField txtName, txtEmail, txtUsername;
    private JPasswordField txtPassword;
    private JButton btnRegister, btnBack;

    public RegisterUI() {
        setTitle("Register Employee Account");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Name:"));
        txtName = new JTextField();
        panel.add(txtName);

        panel.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        panel.add(txtEmail);

        panel.add(new JLabel("Username:"));
        txtUsername = new JTextField();
        panel.add(txtUsername);

        panel.add(new JLabel("Password:"));
        txtPassword = new JPasswordField();
        panel.add(txtPassword);

        btnRegister = new JButton("Register");
        btnBack = new JButton("Back");

        panel.add(btnRegister);
        panel.add(btnBack);

        add(panel);

        btnRegister.addActionListener(e -> registerAccount());
        btnBack.addActionListener(e -> dispose());
    }

    private void registerAccount() {
        String name = txtName.getText().trim();
        String email = txtEmail.getText().trim();
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());

        AccountDAO accDAO = new AccountDAO();
        EmployeeDAO empDAO = new EmployeeDAO();

        if (accDAO.usernameExists(username)) {
            JOptionPane.showMessageDialog(this, "Username already taken!");
            return;
        }

        Account acc = new Account(0, username, password, "employee");
        int accountId = accDAO.createAccount(acc);

        if (accountId <= 0) {
            JOptionPane.showMessageDialog(this, "Failed to create account!");
            return;
        }

        Employee emp = new Employee();
        emp.setFullname(name);
        emp.setEmail(email);
        emp.setDepartmentID("D001"); // default department
        emp.setPositionID("P001");   // default position
        emp.setAccountID(accountId);

        if (empDAO.createEmployeeForNewAccount(emp)) {
            JOptionPane.showMessageDialog(this, "Registration successful!");
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to create employee!");
        }
    }
}
