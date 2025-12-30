// Library Management System Project
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ShowStudents {
    public static void showAllStudents() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM students");

            System.out.println("\n===== STUDENT LIST =====");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id")
                        + " | Name: " + rs.getString("name")
                        + " | Course: " + rs.getString("course"));
            }

        } catch (Exception e) {
            System.out.println("❌ Error showing students!");
            e.printStackTrace();
        }
    }
}
