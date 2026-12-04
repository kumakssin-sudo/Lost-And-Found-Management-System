
package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class DatabaseConnection {

    public static Connection getConnection() {
        Properties properties = new Properties();

        try (FileInputStream input =
                 new FileInputStream("db.properties")) {

            properties.load(input);

            String url = properties.getProperty("db.url");
            String user = properties.getProperty("db.user");
            String password = properties.getProperty("db.password");

            Connection con =
                DriverManager.getConnection(url, user, password);

            System.out.println("Database connected successfully!");
            return con;

        } catch (SQLException | IOException e) {
            System.out.println("Database connection failed!");
            e.printStackTrace();
            return null;
        }
    }
}
