// Library Management System Project
import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        Connection con = null;

        try {
            // 👇 Database details
            // database name
            String url = "jdbc:mysql://localhost:3307/library_db";
            String user = "root"; // MySQL username
            String pass = "Ayushi@123"; // 👉 yaha apna password daalna <-- IMPORTANT

            con = DriverManager.getConnection(url, user, pass);
            System.out.println("Database Connected Successfully!");

        } catch (Exception e) {
            System.out.println("Connection Failed! ❌");
            System.out.println("⚠️  Database connection error! Please check MySQL.");

        }

        return con;
    }

    public static void main(String[] args) {
        getConnection(); // 👈 Testing connection
    }
}
