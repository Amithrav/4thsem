package Day6; // 📂 Package for Day 6 exercises

import java.sql.*; // 📦 Import SQL tools
import java.net.URL; // 📦 Import URL for JAR location
import java.net.URLClassLoader; // 📦 Import JAR Loader
import java.util.Properties; // 📦 Import DB Properties

/**
 * 🍎 TOPIC 1 - STEP 1: STOCKING THE SHOP
 * 🚀 RUN ORDER: [TOPIC 1 - A] - RUN THIS FIRST IN TOPIC 1.
 * 🎯 GOAL: Add 3 new products to the inventory.
 */
public class Step1_MultiInsert {
    public static void main(String[] args) {
        // 📍 Path to the MySQL Translator (JAR)
        String jarPath = "C:\\\\Users\\\\amith\\\\Downloads\\\\mysql-connector-j-9.7.0\\\\mysql-connector-j-9.7.0\\\\mysql-connector-j-9.7.0.jar";

        // 📍 Address of our Day 6 Database
        String dbUrl = "jdbc:mysql://localhost:3306/day6_training_db";

        try {
            // 1️⃣ Convert JAR path to URL format
            URL jarUrl = new URL("file:///" + jarPath.replace("\\", "/"));

            // 2️⃣ Use Loader to read the JAR (Wrapped in try-with-resources to fix
            // warnings)
            try (URLClassLoader loader = new URLClassLoader(new URL[] { jarUrl }, ClassLoader.getSystemClassLoader())) {

                // 3️⃣ Tell Java to find and load the Driver
                Driver driver = (Driver) loader.loadClass("com.mysql.cj.jdbc.Driver").getDeclaredConstructor()
                        .newInstance();

                // 4️⃣ Open a bridge (Connection) using 'root' credentials
                Connection conn = driver.connect(dbUrl, new Properties() {
                    {
                        setProperty("user", "root");
                        setProperty("password", "");
                    }
                });

                // 5️⃣ Create a Messenger (Statement) to send SQL
                Statement stmt = conn.createStatement();

                System.out.println("🍎 [ACTION]: Opening Tech Store... Stocking products.");

                // 6️⃣ Execute multiple 'INSERT' commands to add real data
                stmt.executeUpdate("INSERT INTO products (pname, price) VALUES ('iPhone 15', 79999.00)");
                stmt.executeUpdate("INSERT INTO products (pname, price) VALUES ('MacBook Air', 95000.00)");
                stmt.executeUpdate("INSERT INTO products (pname, price) VALUES ('AirPods Pro', 24000.00)");

                // 7️⃣ Print success message
                System.out.println("✅ [RESULT]: 3 Premium items added! Check your XAMPP products table now.");

                // 🔚 Close the bridge
                conn.close();
            }
        } catch (Exception e) {
            e.printStackTrace(); // Print full error if something fails
        }
    }
}