# Lost and Found Management System

A Java-based desktop application designed to help students report and find lost items within a college campus.

## Features

- **Notice Board:** View all active found-item notices, newest first.
- **Post Found Item:** Submit details about an item found on campus.
- **Search Items:** Search by item name, category, or found location.
- **My Posts:** View notices submitted using a student's USN.
- **Admin Panel:** View and delete inappropriate, duplicate, or already-collected notices.
- **Automatic Timestamp:** Records the date and time when a notice is posted.

## Technologies Used

- Java
- Java Swing
- MySQL 8.0
- JDBC (MySQL Connector/J)
- Visual Studio Code

## Project Structure

```text
Lost-And-Found-Management-System/
├── lib/
│   └── mysql-connector-j-26.10.0.jar
├── src/
│   ├── database/
│   │   └── DatabaseConnection.java
│   ├── dao/
│   │   └── FoundItemDAO.java
│   ├── model/
│   │   └── FoundItem.java
│   ├── ui/
│   │   ├── AdminFrame.java
│   │   ├── HomeFrame.java
│   │   ├── MyPostsFrame.java
│   │   ├── PostItemFrame.java
│   │   └── SearchItemFrame.java
│   └── Main.java
├── .gitignore
└── README.md
```

## Database Setup

1. Install MySQL Server 8.0.
2. Create a database named `lost_found_db`.
3. Create the `found_items` table using the agreed project schema.
4. Configure your local database credentials in `db.properties` in the project root.

**Note:** The `db.properties` file is intentionally excluded from GitHub. Create your own local copy before running the application.

## Running the Application

1. Install the JDK.
2. Install MySQL Server and start the MySQL service.
3. Ensure the MySQL Connector/J JAR is present in the `lib` folder.
4. Configure `db.properties`.
5. Open the project in VS Code.
6. Compile and run `Main.java` with the MySQL Connector/J JAR on the classpath.

## Working Principle

When a student finds an item, they submit its details through the application. The notice appears on the notice board, where other students can search for it. Ownership is verified physically at the designated college location. Once the item is collected, the corresponding notice can be deleted by the administrator.

## Scope

This project is intended as a basic college-level Lost and Found Notice Board. It does not include student login, online claims, or photo uploads.
