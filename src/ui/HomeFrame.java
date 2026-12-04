
package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

import dao.FoundItemDAO;
import model.FoundItem;

public class HomeFrame extends JFrame {

    private JTable itemTable;
    private DefaultTableModel tableModel;

    private FoundItemDAO itemDAO;

    public HomeFrame() {

        itemDAO = new FoundItemDAO();

        setTitle("College Lost & Found Notice Board");
        setSize(1100, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Heading
        JLabel heading = new JLabel(
                "COLLEGE LOST & FOUND NOTICE BOARD",
                SwingConstants.CENTER);

        heading.setFont(new Font("Arial", Font.BOLD, 24));

        mainPanel.add(heading, BorderLayout.NORTH);

        // Table columns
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

        itemTable.setRowHeight(30);
        itemTable.setFont(new Font("Arial", Font.PLAIN, 13));

        itemTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13));

        JScrollPane scrollPane = new JScrollPane(itemTable);

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Buttons
        JButton refreshButton = new JButton("Refresh Notices");

        JButton postButton = new JButton("Post Found Item");

        JButton searchButton = new JButton("Search Items");

        JButton myPostsButton = new JButton("My Posts");

        JButton adminButton = new JButton("Admin");

        // Refresh action
        refreshButton.addActionListener(e -> loadNotices());

        // Open Post Found Item screen
        postButton.addActionListener(e -> {
            PostItemFrame postFrame = new PostItemFrame();
            postFrame.setVisible(true);
        });
        // Open Search Items screen
        searchButton.addActionListener(e -> {
            SearchItemFrame searchFrame = new SearchItemFrame();
            searchFrame.setVisible(true);
        });
        // Open My Posts screen
        myPostsButton.addActionListener(e -> {
            MyPostsFrame myPostsFrame = new MyPostsFrame();
            myPostsFrame.setVisible(true);
        });
        // Open Admin screen
        adminButton.addActionListener(e -> {
            AdminFrame adminFrame = new AdminFrame();

            adminFrame.setVisible(true);
        });

        // Button panel
        JPanel bottomPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT));

        bottomPanel.add(postButton);
        bottomPanel.add(searchButton);
        bottomPanel.add(refreshButton);
        bottomPanel.add(myPostsButton);
        bottomPanel.add(adminButton);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Load notices when application opens
        loadNotices();

    }

    private void loadNotices() {

        tableModel.setRowCount(0);

        List<FoundItem> items = itemDAO.getAllItems();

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
