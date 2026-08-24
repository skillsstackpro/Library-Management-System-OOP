package models;

public class Book {
    private String isbn, title, author;
    private boolean isBorrowed;

    public Book(String isbn, String title, String author) {
        this.isbn = isbn; this.title = title; this.author = author;
        this.isBorrowed = false;
    }
    public String getTitle() { return title; }
    public boolean isBorrowed() { return isBorrowed; }
    public void setBorrowed(boolean borrowed) { this.isBorrowed = borrowed; }

    public void displayInfo() {
        System.out.println(isbn + " | " + title + " | " + author + " | " + (isBorrowed ? "Borrowed" : "Available"));
    }
}