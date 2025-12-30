// Library Management System Project
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class ReturnBook {

    public static void returnBook() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Issue ID to return: ");
        int iid = sc.nextInt();

        try {
            Connection con = DBConnection.getConnection();
            String query = "DELETE FROM issue_books WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, iid);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("📚 Book Returned Successfully!");
            } else {
                System.out.println("❌ Invalid Issue ID! No record found.");
            }

        } catch (Exception e) {
            System.out.println("❌ Error while returning book!");
            e.printStackTrace();
        }
    }
}

