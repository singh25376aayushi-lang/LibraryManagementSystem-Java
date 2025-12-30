// Library Management System Project
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Student {

    public static void addStudent() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        try {
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO students (name, course) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setString(2, course);

            ps.executeUpdate();
            System.out.println("👩‍🎓 Student Added Successfully!");

        } catch (Exception e) {
            System.out.println("❌ Error while adding student!");
            e.printStackTrace();
        }
    }
}
