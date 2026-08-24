package models;

public class Student extends User {
    private int borrowedCount;

    public Student(String userId, String name) {
        super(userId, name);
        this.borrowedCount = 0;
    }

    @Override
    public void showRole() {
        System.out.println("Role: Student | ID: " + userId + " | Name: " + name);
    }

    public int getBorrowedCount() { return borrowedCount; }
    public void incrementBorrowed() { borrowedCount++; }
    public void decrementBorrowed() { if (borrowedCount > 0) borrowedCount--; }
}