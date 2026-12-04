
package model;

import java.sql.Timestamp;

public class FoundItem {

    private int itemId;
    private String studentName;
    private String usn;
    private String itemName;
    private String category;
    private String description;
    private String foundLocation;
    private String submittedLocation;
    private Timestamp postedAt;

    // Constructor
    public FoundItem(int itemId, String studentName, String usn,
                     String itemName, String category, String description,
                     String foundLocation, String submittedLocation,
                     Timestamp postedAt) {

        this.itemId = itemId;
        this.studentName = studentName;
        this.usn = usn;
        this.itemName = itemName;
        this.category = category;
        this.description = description;
        this.foundLocation = foundLocation;
        this.submittedLocation = submittedLocation;
        this.postedAt = postedAt;
    }

    // Getters
    public int getItemId() {
        return itemId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getUsn() {
        return usn;
    }

    public String getItemName() {
        return itemName;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public String getFoundLocation() {
        return foundLocation;
    }

    public String getSubmittedLocation() {
        return submittedLocation;
    }

    public Timestamp getPostedAt() {
        return postedAt;
    }
}
