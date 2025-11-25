package ui;

import model.Position;
import dao.PositionDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.List;

public class PositionManagementUI extends JFrame {
    private PositionDAO positionDAO = new PositionDAO();
    private JTable table;
    private DefaultTableModel tableModel;

    public PositionManagementUI() {
        setTitle("Position Management");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        tableModel = new DefaultTableModel(new String[]{"ID", "Title", "Description"}, 0);
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton addBtn = new JButton("Add");
        addBtn.addActionListener(new AddAction());
        buttonPanel.add(addBtn);

        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener(e -> loadPositions());
        buttonPanel.add(refreshBtn);

        add(buttonPanel, BorderLayout.SOUTH);

        loadPositions();
        setVisible(true);
    }

    private void loadPositions() {
        try {
            tableModel.setRowCount(0);
            List<Position> positions = positionDAO.getAllPositions();
            for (Position pos : positions) {
                tableModel.addRow(new Object[]{pos.getId(), pos.getTitle(), pos.getDescription()});
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading positions: " + e.getMessage());
        }
    }

    private class AddAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            JTextField titleField = new JTextField();
            JTextField descField = new JTextField();
            Object[] fields = {"Title:", titleField, "Description:", descField};
            int result = JOptionPane.showConfirmDialog(null, fields, "Add Position", JOptionPane.OK_CANCEL_OPTION);
            if (result == JOptionPane.OK_OPTION) {
                try {
                    Position pos = new Position();
                    pos.setTitle(titleField.getText());
                    pos.setDescription(descField.getText());
                    positionDAO.addPosition(pos);
                    loadPositions();
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(null, "Error adding position: " + ex.getMessage());
                }
            }
        }
    }
}
