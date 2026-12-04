
package ui;

import javax.swing.*;
import java.awt.*;

import dao.FoundItemDAO;
import model.FoundItem;

public class PostItemFrame extends JFrame {

    private JTextField studentNameField;
    private JTextField usnField;
    private JTextField itemNameField;
    private JComboBox<String> categoryBox;
    private JTextArea descriptionArea;
    private JTextField foundLocationField;
    private JTextField submittedLocationField;

    private FoundItemDAO itemDAO;

    public PostItemFrame() {

        itemDAO = new FoundItemDAO();

        setTitle("Post Found Item");
        setSize(550, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 25, 20, 25));

        JLabel heading = new JLabel(
                "POST A FOUND ITEM",
                SwingConstants.CENTER);

        heading.setFont(new Font("Arial", Font.BOLD, 23));

        mainPanel.add(heading, BorderLayout.NORTH);

        // Form panel
        JPanel formPanel = new JPanel(new GridLayout(7, 2, 10, 15));

        studentNameField = new JTextField();
        usnField = new JTextField();
        itemNameField = new JTextField();

        categoryBox = new JComboBox<>(new String[] {
                "Select Category",
                "Electronics",
                "Accessories",
                "Stationery",
                "Personal Items",
                "Clothing",
                "Other"
        });

        descriptionArea = new JTextArea(3, 20);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);

        foundLocationField = new JTextField();
        submittedLocationField = new JTextField();

        formPanel.add(new JLabel("Student Name:"));
        formPanel.add(studentNameField);

        formPanel.add(new JLabel("USN:"));
        formPanel.add(usnField);

        formPanel.add(new JLabel("Item Name:"));
        formPanel.add(itemNameField);

        formPanel.add(new JLabel("Category:"));
        formPanel.add(categoryBox);

        formPanel.add(new JLabel("Description:"));
        formPanel.add(new JScrollPane(descriptionArea));

        formPanel.add(new JLabel("Found Location:"));
        formPanel.add(foundLocationField);

        formPanel.add(new JLabel("Submitted Location:"));
        formPanel.add(submittedLocationField);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        // Submit button
        JButton submitButton = new JButton("Submit Found Item");

        submitButton.addActionListener(e -> submitItem());

        JPanel buttonPanel = new JPanel();

        buttonPanel.add(submitButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void submitItem() {

        String studentName = studentNameField.getText().trim();
        String usn = usnField.getText().trim();
        String itemName = itemNameField.getText().trim();
        String category = (String) categoryBox.getSelectedItem();
        String description = descriptionArea.getText().trim();
        String foundLocation = foundLocationField.getText().trim();
        String submittedLocation = submittedLocationField.getText().trim();

        // Validation
        if (studentName.isEmpty() ||
                usn.isEmpty() ||
                itemName.isEmpty() ||
                foundLocation.isEmpty() ||
                submittedLocation.isEmpty() ||
                categoryBox.getSelectedIndex() == 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all required fields.");

            return;
        }

        // Create FoundItem object
        FoundItem item = new FoundItem(
                0,
                studentName,
                usn,
                itemName,
                category,
                description,
                foundLocation,
                submittedLocation,
                null);

        // Insert into database
        boolean success = itemDAO.insertFoundItem(item);

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Found item submitted successfully!");

            clearFields();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to submit found item. Please try again.");
        }
    }

    private void clearFields() {

        studentNameField.setText("");
        usnField.setText("");
        itemNameField.setText("");
        categoryBox.setSelectedIndex(0);
        descriptionArea.setText("");
        foundLocationField.setText("");
        submittedLocationField.setText("");
    }
}
