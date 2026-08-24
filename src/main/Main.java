package main;

import models.Book;
import models.Student;
import models.Librarian;
import services.LibraryService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LibraryService library = new LibraryService();

        // Initial Data Setup
        library.addBook(new Book("101", "Clean Code", "Robert C. Martin"));
        library.addBook(new Book("102", "Java Complete Reference", "Herbert Schildt"));

        Student student = new Student("S101", "Ali Khan");
        Librarian librarian = new Librarian("L201", "Admin User");

        System.out.println("==================================================");
        System.out.println("Enterprise Library Management System");
        System.out.println("==================================================");

        while (true) {
            System.out.println("\n=== MAIN MENU ===");
            System.out.println("1. View Catalog (Public)");
            System.out.println("2. Borrow Book (Student Access)");
            System.out.println("3. Return Book (Student Access)");
            System.out.println("4. Add New Book (Admin / Librarian Only)");
            System.out.println("5. Exit");
            System.out.print("Select Option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    library.displayAllBooks();
                    break;

                case 2:
                    student.showRole();
                    System.out.print("Enter Book Title to Borrow: ");
                    String borrowTitle = scanner.nextLine();
                    library.borrowBook(borrowTitle, student);
                    break;

                case 3:
                    student.showRole();
                    System.out.print("Enter Book Title to Return: ");
                    String returnTitle = scanner.nextLine();
                    library.returnBook(returnTitle, student);
                    break;

                case 4:
                    // Admin Access Verification Simulation
                    librarian.showRole();
                    System.out.print("Enter Admin PIN to Proceed (Default 1234): ");
                    int pin = scanner.nextInt();
                    scanner.nextLine();

                    if (pin == 1234) {
                        System.out.print("Enter ISBN: ");
                        String isbn = scanner.nextLine();
                        System.out.print("Enter Title: ");
                        String title = scanner.nextLine();
                        System.out.print("Enter Author: ");
                        String author = scanner.nextLine();
                        library.addBook(new Book(isbn, title, author));
                    } else {
                        System.out.println("Access Denied! Invalid Admin PIN.");
                    }
                    break;

                case 5:
                    System.out.println("Exiting System... Have a great day!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid option! Try again.");
            }
        }
    }
}