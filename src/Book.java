// Library Management System Project
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Book {

    public static void addBook() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Book Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Author Name: ");
        String author = sc.nextLine();

        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();
        sc.nextLine(); // extra enter clear

        try {
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO books (title, author, quantity) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, title);
            ps.setString(2, author);
            ps.setInt(3, qty);

            ps.executeUpdate();
            System.out.println("📚 Book Added Successfully!");

        } catch (Exception e) {
            System.out.println("❌ Error while adding book!");
            e.printStackTrace();
        }
    }
}

