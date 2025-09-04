/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mainlibrary;

/**
 *
 * @author lab_services_student
 */
import java.util.ArrayList;
import java.util.Scanner;

public class Library {
    private ArrayList<Book> books = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    // Add Book
    public void addBook() {
        System.out.print("Enter Book ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter Title: ");
        String title = scanner.nextLine();

        System.out.print("Enter Author: ");
        String author = scanner.nextLine();

        System.out.print("Enter Year Published: ");
        int year = Integer.parseInt(scanner.nextLine());

        System.out.print("Is this Fiction (F) or Non-Fiction (N)? ");
        String type = scanner.nextLine();

        if (type.equalsIgnoreCase("F")) {
            System.out.print("Enter Genre: ");
            String genre = scanner.nextLine();
            books.add(new FictionBook(id, title, author, year, genre));
        } else {
            System.out.print("Enter Subject: ");
            String subject = scanner.nextLine();
            books.add(new NonFictionBook(id, title, author, year, subject));
        }

        System.out.println("Book added successfully!\n");
    }

    // Search Book
    public void searchBook() {
        System.out.print("Enter Book ID to search: ");
        String id = scanner.nextLine();

        for (Book b : books) {
            if (b.getBookId().equalsIgnoreCase(id)) {
                System.out.println("Book found:\n" + b);
                return;
            }
        }
        System.out.println("No book found with ID: " + id);
    }

    // Update Book
    public void updateBook() {
        System.out.print("Enter Book ID to update: ");
        String id = scanner.nextLine();

        for (Book b : books) {
            if (b.getBookId().equalsIgnoreCase(id)) {
                System.out.print("Enter new Title: ");
                b.setTitle(scanner.nextLine());

                System.out.print("Enter new Author: ");
                b.setAuthor(scanner.nextLine());

                System.out.print("Enter new Year Published: ");
                b.setYearPublished(Integer.parseInt(scanner.nextLine()));

                if (b instanceof FictionBook) {
                    System.out.print("Enter new Genre: ");
                    ((FictionBook) b).setGenre(scanner.nextLine());
                } else if (b instanceof NonFictionBook) {
                    System.out.print("Enter new Subject: ");
                    ((NonFictionBook) b).setSubject(scanner.nextLine());
                }

                System.out.println("Book updated successfully!\n");
                return;
            }
        }
        System.out.println("No book found with ID: " + id);
    }

    // Delete Book
    public void deleteBook() {
        System.out.print("Enter Book ID to delete: ");
        String id = scanner.nextLine();

        for (Book b : books) {
            if (b.getBookId().equalsIgnoreCase(id)) {
                System.out.print("Are you sure you want to delete this book? (Y/N): ");
                String confirm = scanner.nextLine();
                if (confirm.equalsIgnoreCase("Y")) {
                    books.remove(b);
                    System.out.println("Book deleted successfully!\n");
                } else {
                    System.out.println("Deletion cancelled.");
                }
                return;
            }
        }
        System.out.println("No book found with ID: " + id);
    }

    // Report
    public void bookReport() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
        } else {
            System.out.println("\n--- Library Report ---");
            for (Book b : books) {
                System.out.println(b);
                System.out.println("----------------------");
            }
        }
    }

    // Exit
    public void exitLibrary() {
        System.out.println("Exiting Library System. Goodbye!");
        System.exit(0);
    }
}
