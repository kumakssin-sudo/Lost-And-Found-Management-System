
package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

import dao.FoundItemDAO;
import model.FoundItem;

public class SearchItemFrame extends JFrame {

    private JTextField searchField;
    private JComboBox<String> searchTypeBox;
    private JTable itemTable;
    private DefaultTableModel tableModel;

    private FoundItemDAO itemDAO;

    public SearchItemFrame() {

        itemDAO = new FoundItemDAO();

        setTitle("Search Found Items");
        setSize(1100, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JLabel heading = new JLabel(
            "SEARCH FOUND ITEMS",
            SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 23));

        mainPanel.add(heading, BorderLayout.NORTH);

        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout());

        searchTypeBox = new JComboBox<>(new String[] {
            "All",
            "Item Name",
            "Category",
            "Found Location"
        });

        searchField = new JTextField(25);

        JButton searchButton = new JButton("Search");
        JButton resetButton = new JButton("Show All");

        searchButton.addActionListener(e -> searchItems());
        resetButton.addActionListener(e -> loadAllItems());

        searchPanel.add(searchTypeBox);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(resetButton);

        mainPanel.add(searchPanel, BorderLayout.NORTH);

        // Table
        String[] columns = {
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
        itemTable.setRowHeight(28);

        mainPanel.add(
            new JScrollPane(itemTable),
            BorderLayout.CENTER
        );

        add(mainPanel);

        loadAllItems();
    }

    private void searchItems() {

        String keyword = searchField.getText().trim();

        tableModel.setRowCount(0);

        if (keyword.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Please enter a search keyword."
            );
            return;
        }

        // Current DAO searches all three supported fields.
        List<FoundItem> items = itemDAO.searchItems(keyword);

        displayItems(items);
    }

    private void loadAllItems() {

        searchField.setText("");

        List<FoundItem> items = itemDAO.getAllItems();

        displayItems(items);
    }

    private void displayItems(List<FoundItem> items) {

        tableModel.setRowCount(0);

        for (FoundItem item : items) {

            Object[] row = {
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
}
