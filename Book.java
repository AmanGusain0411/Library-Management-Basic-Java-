// Book.java

public class Book {

    // --- Attributes ---
    private String isbn;
    private String title;
    private String author;
    private boolean isIssued; // Tracks if the book is checked out

    // --- Constructor ---
    public Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.isIssued = false; // By default, a new book is available in the library
    }

    // --- Getters ---
    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public boolean isIssued() {
        return isIssued;
    }

    // --- Methods for Behavior ---
    public void issueBook() {
        this.isIssued = true;
    }

    public void returnBook() {
        this.isIssued = false;
    }

    // Override the toString() method to display book details in a readable format
    @Override
    public String toString() {
        return "ISBN: " + isbn + ", Title: '" + title + "', Author: '" + author + "', Status: " + (isIssued ? "Issued" : "Available");
    }
}