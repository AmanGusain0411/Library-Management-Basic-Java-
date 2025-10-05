// LibraryApp.java

import java.util.ArrayList;
import java.util.Scanner;

public class LibraryApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Using ArrayList to store our objects
        ArrayList<Book> books = new ArrayList<>();
        ArrayList<Member> members = new ArrayList<>();

        // Add some sample data to start with
        books.add(new Book("978-0321765723", "The C++ Programming Language", "Bjarne Stroustrup"));
        books.add(new Book("978-0132350884", "Clean Code", "Robert C. Martin"));
        members.add(new Member("M001", "Alice"));
        members.add(new Member("M002", "Bob"));

        boolean exit = false;
        while (!exit) {
            System.out.println("\n--- Library Management System ---");
            System.out.println("1. Add a new Book");
            System.out.println("2. Add a new Member");
            System.out.println("3. Issue a Book to a Member");
            System.out.println("4. Return a Book from a Member");
            System.out.println("5. Show all Books");
            System.out.println("6. Show all Members");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume the rest of the line

            switch (choice) {
                case 1:
                    System.out.print("Enter ISBN: ");
                    String isbn = scanner.nextLine();
                    System.out.print("Enter Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter Author: ");
                    String author = scanner.nextLine();
                    books.add(new Book(isbn, title, author));
                    System.out.println("Book added successfully!");
                    break;
                case 2:
                    System.out.print("Enter Member ID: ");
                    String memberId = scanner.nextLine();
                    System.out.print("Enter Member Name: ");
                    String name = scanner.nextLine();
                    members.add(new Member(memberId, name));
                    System.out.println("Member added successfully!");
                    break;
                case 3:
                    System.out.print("Enter ISBN of the book to issue: ");
                    String issueIsbn = scanner.nextLine();
                    System.out.print("Enter Member ID of the member: ");
                    String issueMemberId = scanner.nextLine();

                    Book bookToIssue = findBookByIsbn(books, issueIsbn);
                    Member memberToIssueTo = findMemberById(members, issueMemberId);

                    if (bookToIssue != null && memberToIssueTo != null) {
                        if (!bookToIssue.isIssued()) {
                            bookToIssue.issueBook();
                            memberToIssueTo.issueBook(bookToIssue);
                            System.out.println("Successfully issued '" + bookToIssue.getTitle() + "' to " + memberToIssueTo.getName());
                        } else {
                            System.out.println("Book is already issued.");
                        }
                    } else {
                        System.out.println("Invalid Book ISBN or Member ID.");
                    }
                    break;
                case 4:
                    System.out.print("Enter ISBN of the book to return: ");
                    String returnIsbn = scanner.nextLine();
                    System.out.print("Enter Member ID of the member: ");
                    String returnMemberId = scanner.nextLine();

                    Book bookToReturn = findBookByIsbn(books, returnIsbn);
                    Member memberReturning = findMemberById(members, returnMemberId);

                    if (bookToReturn != null && memberReturning != null) {
                        if (bookToReturn.isIssued()) {
                             bookToReturn.returnBook();
                             memberReturning.returnBook(bookToReturn);
                             System.out.println("Successfully returned '" + bookToReturn.getTitle() + "' from " + memberReturning.getName());
                        } else {
                             System.out.println("This book was not issued.");
                        }
                    } else {
                        System.out.println("Invalid Book ISBN or Member ID.");
                    }
                    break;
                case 5:
                    System.out.println("\n--- List of all Books ---");
                    for (Book book : books) {
                        System.out.println(book);
                    }
                    break;
                case 6:
                    System.out.println("\n--- List of all Members ---");
                    for (Member member : members) {
                        System.out.println(member);
                    }
                    break;
                case 7:
                    exit = true;
                    System.out.println("Exiting the application. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }

    // Helper method to find a book by its ISBN
    public static Book findBookByIsbn(ArrayList<Book> books, String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equalsIgnoreCase(isbn)) {
                return book;
            }
        }
        return null; // Return null if not found
    }

    // Helper method to find a member by their ID
    public static Member findMemberById(ArrayList<Member> members, String memberId) {
        for (Member member : members) {
            if (member.getMemberId().equalsIgnoreCase(memberId)) {
                return member;
            }
        }
        return null; // Return null if not found
    }
}