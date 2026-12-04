
package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

import dao.FoundItemDAO;
import model.FoundItem;

public class AdminFrame extends JFrame {

    private JTable itemTable;
    private DefaultTableModel tableModel;

    private FoundItemDAO itemDAO;

    // Change this password before submitting your project.
    private static final String ADMIN_PASSWORD = "admin123";

    public AdminFrame() {

        JPasswordField passwordField = new JPasswordField();

        int option = JOptionPane.showConfirmDialog(
            null,
            passwordField,
            "Enter Admin Password",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (option != JOptionPane.OK_OPTION ||
            !ADMIN_PASSWORD.equals(
                new String(passwordField.getPassword())
            )) {

            JOptionPane.showMessageDialog(
                null,
                "Incorrect password or access cancelled."
            );

            return;
        }

        itemDAO = new FoundItemDAO();

        setTitle("Admin Management");
        setSize(1100, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JLabel heading = new JLabel(
            "ADMIN MANAGEMENT",
            SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 23));

        // Table
        String[] columns = {
            "Internal ID",
            "Item Name",
            "Category",
            "Description",
            "Found Location",
            "Submitted Location",
            "Finder Name",
            "USN",
            "Posted At"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        itemTable = new JTable(tableModel);

        // Hide internal ID column
        itemTable.removeColumn(
            itemTable.getColumnModel().getColumn(0)
        );

        itemTable.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        JButton refreshButton = new JButton("Refresh");
        JButton deleteButton = new JButton("Delete Selected Notice");

        refreshButton.addActionListener(e -> loadNotices());

        deleteButton.addActionListener(e -> deleteSelectedItem());

        JPanel buttonPanel = new JPanel();

        buttonPanel.add(refreshButton);
        buttonPanel.add(deleteButton);

        mainPanel.add(heading, BorderLayout.NORTH);

        mainPanel.add(
            new JScrollPane(itemTable),
            BorderLayout.CENTER
        );

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        loadNotices();
    }

    private void loadNotices() {

        tableModel.setRowCount(0);

        List<FoundItem> items = itemDAO.getAllItems();

        for (FoundItem item : items) {

            Object[] row = {
                item.getItemId(),
                item.getItemName(),
                item.getCategory(),
                item.getDescription(),
                item.getFoundLocation(),
                item.getSubmittedLocation(),
                item.getStudentName(),
                item.getUsn(),
                item.getPostedAt()
            };

            tableModel.addRow(row);
        }
    }

    private void deleteSelectedItem() {

        int selectedRow = itemTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                this,
                "Please select a notice to delete."
            );

            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this notice?",
            "Confirm Deletion",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            int modelRow =
                itemTable.convertRowIndexToModel(selectedRow);

            int itemId = (int) tableModel.getValueAt(
                modelRow, 0
            );

            itemDAO.deleteItem(itemId);

            loadNotices();
        }
    }
}
