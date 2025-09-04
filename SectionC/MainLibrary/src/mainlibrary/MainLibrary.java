/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mainlibrary;

/**
 *
 * @author lab_services_student
 */
import java.util.Scanner;

public class MainLibrary {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Library Management System ---");
            System.out.println("1. Add Book");
            System.out.println("2. Search Book");
            System.out.println("3. Update Book");
            System.out.println("4. Delete Book");
            System.out.println("5. View Library Report");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1 -> library.addBook();
                case 2 -> library.searchBook();
                case 3 -> library.updateBook();
                case 4 -> library.deleteBook();
                case 5 -> library.bookReport();
                case 6 -> library.exitLibrary();
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }
}
