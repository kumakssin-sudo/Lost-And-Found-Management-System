
package dao;

import database.DatabaseConnection;
import model.FoundItem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

public class FoundItemDAO {

    public boolean insertFoundItem(FoundItem foundItem) {

        String sql = "INSERT INTO found_items "
                + "(student_name, usn, item_name, category, "
                + "description, found_location, submitted_location) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        Connection connection = DatabaseConnection.getConnection();

        if (connection == null) {
            return false;
        }

        try (Connection con = connection;
                PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, foundItem.getStudentName());
            pstmt.setString(2, foundItem.getUsn());
            pstmt.setString(3, foundItem.getItemName());
            pstmt.setString(4, foundItem.getCategory());
            pstmt.setString(5, foundItem.getDescription());
            pstmt.setString(6, foundItem.getFoundLocation());
            pstmt.setString(7, foundItem.getSubmittedLocation());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<FoundItem> getAllItems() {

        List<FoundItem> items = new ArrayList<>();

        String sql = "SELECT * FROM found_items ORDER BY posted_at DESC";

        try (Connection con = DatabaseConnection.getConnection();
                PreparedStatement pstmt = con.prepareStatement(sql);
                ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {

                FoundItem item = new FoundItem(
                        rs.getInt("item_id"),
                        rs.getString("student_name"),
                        rs.getString("usn"),
                        rs.getString("item_name"),
                        rs.getString("category"),
                        rs.getString("description"),
                        rs.getString("found_location"),
                        rs.getString("submitted_location"),
                        rs.getTimestamp("posted_at"));

                items.add(item);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return items;
    }

    public List<FoundItem> searchItems(String keyword) {

        List<FoundItem> items = new ArrayList<>();

        String sql = "SELECT * FROM found_items "
                + "WHERE item_name LIKE ? "
                + "OR category LIKE ? "
                + "OR found_location LIKE ? "
                + "ORDER BY posted_at DESC";

        try (Connection con = DatabaseConnection.getConnection();
                PreparedStatement pstmt = con.prepareStatement(sql)) {

            String searchValue = "%" + keyword + "%";

            pstmt.setString(1, searchValue);
            pstmt.setString(2, searchValue);
            pstmt.setString(3, searchValue);

            try (ResultSet rs = pstmt.executeQuery()) {

                while (rs.next()) {

                    FoundItem item = new FoundItem(
                            rs.getInt("item_id"),
                            rs.getString("student_name"),
                            rs.getString("usn"),
                            rs.getString("item_name"),
                            rs.getString("category"),
                            rs.getString("description"),
                            rs.getString("found_location"),
                            rs.getString("submitted_location"),
                            rs.getTimestamp("posted_at"));

                    items.add(item);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return items;
    }

    public List<FoundItem> getItemsByUSN(String usn) {

        List<FoundItem> items = new ArrayList<>();

        String sql = "SELECT * FROM found_items "
                + "WHERE usn = ? "
                + "ORDER BY posted_at DESC";

        try (Connection con = DatabaseConnection.getConnection();
                PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, usn);

            try (ResultSet rs = pstmt.executeQuery()) {

                while (rs.next()) {

                    FoundItem item = new FoundItem(
                            rs.getInt("item_id"),
                            rs.getString("student_name"),
                            rs.getString("usn"),
                            rs.getString("item_name"),
                            rs.getString("category"),
                            rs.getString("description"),
                            rs.getString("found_location"),
                            rs.getString("submitted_location"),
                            rs.getTimestamp("posted_at"));

                    items.add(item);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return items;
    }

    public void deleteItem(int itemId) {

        String sql = "DELETE FROM found_items WHERE item_id = ?";

        try (Connection con = DatabaseConnection.getConnection();
                PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setInt(1, itemId);

            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Notice deleted successfully!");
            } else {
                System.out.println("Notice not found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
