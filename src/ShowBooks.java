// Library Management System Project
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ShowBooks {
    public static void showAllBooks() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM books");

            System.out.println("\n===== BOOK LIST =====");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id")
                        + " | Title: " + rs.getString("title")
                        + " | Author: " + rs.getString("author")
                        + " | Quantity: " + rs.getInt("quantity"));
            }

        } catch (Exception e) {
            System.out.println("❌ Error showing books!");
            e.printStackTrace();
        }
    }
}
