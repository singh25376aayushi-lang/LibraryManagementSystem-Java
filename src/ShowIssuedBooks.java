// Library Management System Project
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ShowIssuedBooks {
    public static void showIssued() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(
                    "SELECT issue_books.id, students.name, books.title, issue_books.issue_date " +
                            "FROM issue_books " +
                            "INNER JOIN students ON issue_books.student_id = students.id " +
                            "INNER JOIN books ON issue_books.book_id = books.id"
            );

            System.out.println("\n===== ISSUED BOOKS =====");
            while (rs.next()) {
                System.out.println(
                        "Issue ID: " + rs.getInt("id")
                                + " | Student: " + rs.getString("name")
                                + " | Book: " + rs.getString("title")
                                + " | Date: " + rs.getDate("issue_date")
                );
            }

        } catch (Exception e) {
            System.out.println("❌ Error showing issued books!");
            e.printStackTrace();
        }
    }
}

