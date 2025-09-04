/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author lab_services_student
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import mainlibrary.Book;
import mainlibrary.FictionBook;
import mainlibrary.NonFictionBook;


public class LibraryTest {

    @Test
    public void testAddBook() {
        Book b = new FictionBook("B001", "Harry Potter", "J.K. Rowling", 1997, "Fantasy");
        assertEquals("Harry Potter", b.getTitle());
    }

    @Test
    public void testUpdateBook() {
        NonFictionBook nf = new NonFictionBook("B002", "Physics 101", "John Doe", 2005, "Science");
        nf.setSubject("Physics");
        assertEquals("Physics", nf.getSubject());
    }

    @Test
    public void testInheritance() {
        Book b = new FictionBook("B003", "The Hobbit", "J.R.R. Tolkien", 1937, "Fantasy");
        assertTrue(b instanceof FictionBook);
    }
}
