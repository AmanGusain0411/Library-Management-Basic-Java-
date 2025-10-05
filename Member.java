// Member.java

import java.util.ArrayList;

public class Member {

    // --- Attributes ---
    private String memberId;
    private String name;
    private ArrayList<Book> booksIssued; // Each member has a list of books they've checked out

    // --- Constructor ---
    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        this.booksIssued = new ArrayList<>(); // Initialize the list
    }

    // --- Getters ---
    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Book> getBooksIssued() {
        return booksIssued;
    }

    // --- Methods for Behavior ---
    public void issueBook(Book book) {
        this.booksIssued.add(book);
    }

    public void returnBook(Book book) {
        this.booksIssued.remove(book);
    }
    
    // Override the toString() method for nice formatting
    @Override
    public String toString() {
        return "Member ID: " + memberId + ", Name: '" + name + "', Books Issued: " + booksIssued.size();
    }
}