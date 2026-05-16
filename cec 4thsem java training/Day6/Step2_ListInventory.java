package Day6; // 📂 Package for Day 6 exercises

import java.sql.*; // 📦 Import JDBC classes
import java.net.URL; // 📦 Import URL for JAR path
import java.net.URLClassLoader; // 📦 Import JAR loader
import java.util.Properties; // 📦 Import properties for login

/**
 * 📊 TOPIC 1 - STEP 2: CHECKING THE SHELF
 * 🚀 RUN ORDER: [TOPIC 1 - B] - RUN THIS AFTER STEP 1.
 * 🎯 GOAL: View all products currently in the database.
 */
public class Step2_ListInventory {
    public static void main(String[] args) {
        // 📍 Path to the JAR file
        String jarPath = "c:\\\\Users\\\\amith\\\\Downloads\\\\mysql-connector-j-9.7.0\\\\mysql-connector-j-9.7.0\\\\mysql-connector-j-9.7.0.jar";

        // 📍 Database Address
        String dbUrl = "jdbc:mysql://localhost:3306/day6_training_db";

        try {
            // 1️⃣ Prepare the JAR URL
            URL jarUrl = new URL("file:///" + jarPath.replace("\\", "/"));

            // 2️⃣ Start the loader (Auto-closeable to fix warning)
            try (URLClassLoader loader = new URLClassLoader(new URL[] { jarUrl }, ClassLoader.getSystemClassLoader())) {

                // 3️⃣ Load the MySQL rules (Driver)
                Driver driver = (Driver) loader.loadClass("com.mysql.cj.jdbc.Driver").getDeclaredConstructor()
                        .newInstance();

                // 4️⃣ Open the Connection bridge
                Connection conn = driver.connect(dbUrl, new Properties() {
                    {
                        setProperty("user", "root");
                        setProperty("password", "");
                    }
                });

                System.out.println("📊 [ACTION]: Generating Tech Store Inventory Report...");

                // 5️⃣ Command: Get all columns and rows from the 'products' table
                String sql = "SELECT * FROM products";

                // 6️⃣ Execute the query and store results in a 'ResultSet' (A Data Table)
                ResultSet rs = conn.createStatement().executeQuery(sql);

                System.out.println("--------------------------------------");

                // 7️⃣ Loop through the ResultSet line by line until there are no more rows
                while (rs.next()) {
                    // Extract ID (int), Name (String), and Price (double) from the current row
                    int id = rs.getInt("pid");
                    String name = rs.getString("pname");
                    double price = rs.getDouble("price");

                    // Print the row data to the console
                    System.out.println("📦 ID: " + id + " | Product: " + name + " | Price: ₹" + price);
                }

                System.out.println("--------------------------------------");

                // 🔚 Close the bridge
                conn.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}