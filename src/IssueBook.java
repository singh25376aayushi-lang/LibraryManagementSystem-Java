// Library Management System Project
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;
import java.sql.Date;

public class IssueBook {

    public static void issue() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student ID: ");
        int sid = sc.nextInt();

        System.out.print("Enter Book ID: ");
        int bid = sc.nextInt();

        Date date = new Date(System.currentTimeMillis()); // Today's date

        try {
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO issue_books (student_id, book_id, issue_date) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, sid);
            ps.setInt(2, bid);
            ps.setDate(3, date);

            ps.executeUpdate();
            System.out.println("📖 Book Issued Successfully!");

        } catch (Exception e) {
            System.out.println("❌ Error while issuing book!");
            e.printStackTrace();
        }
    }
}
