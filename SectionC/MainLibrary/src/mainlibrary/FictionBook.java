/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mainlibrary;

/**
 *
 * @author lab_services_student
 */
public class FictionBook extends Book {
    private String genre;

    public FictionBook(String bookId, String title, String author, int yearPublished, String genre) {
        super(bookId, title, author, yearPublished);
        this.genre = genre;
    }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    @Override
    public String toString() {
        return super.toString() + "\nGenre: " + genre;
    }
}
