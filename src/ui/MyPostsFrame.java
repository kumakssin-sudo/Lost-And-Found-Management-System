
package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

import dao.FoundItemDAO;
import model.FoundItem;

public class MyPostsFrame extends JFrame {

    private JTextField usnField;
    private JTable itemTable;
    private DefaultTableModel tableModel;

    private FoundItemDAO itemDAO;

    public MyPostsFrame() {

        itemDAO = new FoundItemDAO();

        setTitle("My Posts");
        setSize(1100, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JLabel heading = new JLabel(
            "MY POSTS",
            SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 23));

        mainPanel.add(heading, BorderLayout.NORTH);

        // USN search panel
        JPanel searchPanel = new JPanel(new FlowLayout());

        usnField = new JTextField(20);

        JButton searchButton = new JButton("Find My Posts");

        searchButton.addActionListener(e -> loadMyPosts());

        searchPanel.add(new JLabel("Enter Your USN:"));
        searchPanel.add(usnField);
        searchPanel.add(searchButton);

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

        JPanel topPanel = new JPanel(new BorderLayout());

        topPanel.add(heading, BorderLayout.NORTH);
        topPanel.add(searchPanel, BorderLayout.SOUTH);

        mainPanel.add(topPanel, BorderLayout.NORTH);

        mainPanel.add(
            new JScrollPane(itemTable),
            BorderLayout.CENTER
        );

        add(mainPanel);
    }

    private void loadMyPosts() {

        String usn = usnField.getText().trim();

        if (usn.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter your USN."
            );

            return;
        }

        List<FoundItem> items = itemDAO.getItemsByUSN(usn);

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

        if (items.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "No posts found for this USN."
            );
        }
    }
}
