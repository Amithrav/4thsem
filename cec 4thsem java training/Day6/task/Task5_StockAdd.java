package Day6.task;

import java.sql.*;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.Properties;

public class Task5_StockAdd {

    public static void main(String[] args) {

        String jarPath = "c:\\\\\\\\Users\\\\\\\\amith\\\\\\\\Downloads\\\\\\\\mysql-connector-j-9.7.0\\\\\\\\mysql-connector-j-9.7.0\\\\\\\\mysql-connector-j-9.7.0.jar";

        String dbUrl = "jdbc:mysql://localhost:3306/day6_training_db";

        try {

            URL jarUrl = new URL("file:///" + jarPath.replace("\\", "/"));

            try (URLClassLoader loader = new URLClassLoader(new URL[] { jarUrl },
                    ClassLoader.getSystemClassLoader())) {

                Driver driver = (Driver) loader
                        .loadClass("com.mysql.cj.jdbc.Driver")
                        .getDeclaredConstructor()
                        .newInstance();

                Properties props = new Properties();
                props.setProperty("user", "root");
                props.setProperty("password", "");

                Connection conn = driver.connect(dbUrl, props);

                Statement stmt = conn.createStatement();

                System.out.println("📚 [ACTION]: Adding new book stock...");

                int rows = stmt.executeUpdate(
                        "INSERT INTO books (book_name, price) " +
                                "VALUES ('Python Pro', 300)");

                if (rows > 0) {
                    System.out.println("✅ [RESULT]: Book 'Python Pro' added successfully!");
                } else {
                    System.out.println("❌ [RESULT]: Book insertion failed.");
                }

                System.out.println("📋 Verify in XAMPP → Check books table.");

                conn.close();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}