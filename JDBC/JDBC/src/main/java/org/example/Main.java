package org.example;

import ui.LoginUI;
import ui.AdminDashboard;
import ui.EmployeeDashboard;
import model.Account;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LoginUI loginUI = new LoginUI();

            loginUI.setLoginListener(account -> {
                loginUI.dispose();

                if ("ADMIN".equalsIgnoreCase(account.getRole())) {
                    new AdminDashboard(account).setVisible(true);
                } else {
                    new EmployeeDashboard(account).setVisible(true);
                }
            });

            loginUI.setVisible(true);
        });
    }
}
