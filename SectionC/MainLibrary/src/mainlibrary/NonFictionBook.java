/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mainlibrary;

/**
 *
 * @author lab_services_student
 */
public class NonFictionBook extends Book {
    private String subject;

    public NonFictionBook(String bookId, String title, String author, int yearPublished, String subject) {
        super(bookId, title, author, yearPublished);
        this.subject = subject;
    }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    @Override
    public String toString() {
        return super.toString() + "\nSubject: " + subject;
    }
}
