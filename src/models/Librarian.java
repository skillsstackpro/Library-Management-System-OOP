package models;

public class Librarian extends User {
    public Librarian(String userId, String name) {
        super(userId, name);
    }

    @Override
    public void showRole() {
        System.out.println("Role: Librarian (Admin) | ID: " + userId + " | Name: " + name);
    }
}