// Library Management System Project
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== 📚 LIBRARY MANAGEMENT SYSTEM 📚 =====");
            System.out.println("--------------------------------------------");
            System.out.println("1️⃣  Add Book");
            System.out.println("2️⃣  Add Student");
            System.out.println("3️⃣  Exit");
            System.out.println("4️⃣  Issue Book");
            System.out.println("5️⃣  Return Book");
            System.out.println("6️⃣  Show All Books");
            System.out.println("7️⃣  Show All Students");
            System.out.println("8️⃣  Show Issued Books");
            System.out.print("\n👉 Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear extra enter input

            switch (choice) {
                case 1:
                    Book.addBook();
                    break;
                case 2:
                    Student.addStudent(); // <-- yeh line lagani hai
                    break;

                case 3:
                    System.out.println("Exiting... Bye!");
                    return;

                case 4:
                    IssueBook.issue();
                    break;

                case 5:
                    ReturnBook.returnBook();
                    break;

                case 6:
                    ShowBooks.showAllBooks();
                    break;

                case 7:
                    ShowStudents.showAllStudents();
                    break;

                case 8:
                    ShowIssuedBooks.showIssued();
                    break;

                default:
                    System.out.println("❌ Invalid choice! Try again.");
            }
        }
    }
}
