package services;

import models.Book;
import models.Student;
import java.util.ArrayList;
import java.util.List;

public class LibraryService {
    private List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book.getTitle());
    }

    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in catalog.");
            return;
        }
        System.out.println("\n--- Current Library Catalog ---");
        for (Book book : books) {
            book.displayInfo();
        }
    }

    public Book searchBook(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null;
    }

    public void borrowBook(String title, Student student) {
        Book book = searchBook(title);
        if (book == null) {
            System.out.println("Book not found.");
        } else if (book.isBorrowed()) {
            System.out.println("Book is already borrowed.");
        } else {
            book.setBorrowed(true);
            student.incrementBorrowed();
            System.out.println("Book issued to " + student.getName());
        }
    }

    // 🟢 NEW FEATURE: Return Book Logic
    public void returnBook(String title, Student student) {
        Book book = searchBook(title);
        if (book == null) {
            System.out.println("Book does not belong to this library catalog.");
        } else if (!book.isBorrowed()) {
            System.out.println("This book was never borrowed.");
        } else {
            book.setBorrowed(false);
            student.decrementBorrowed();
            System.out.println("Book '" + title + "' returned by " + student.getName());
        }
    }
}