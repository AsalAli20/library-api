
package com.asal.libraryapi;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.ArrayList;

@Service
public class BookService {

    private List<Book> books = new ArrayList<>();

    public BookService() {
        books.add(new Book(1, "Java Basics", "Ahmed", true));
        books.add(new Book(2, "SQL Basics", "Sara", true));
        books.add(new Book(3, "Spring Boot Basics", "Ali", false));
    }

    // GET ALL
    public List<Book> getBooks() {
        return books;
    }

    // GET BY ID
    public Book getBookById(int id) {

        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }

        return null;
    }

    // POST
    public Book addBook(Book book) {

        if (book.getId() <= 0) {
            throw new IllegalArgumentException("Invalid ID");
        }

        if (book.getTitle() == null || book.getTitle().isBlank()) {
            throw new IllegalArgumentException("Title is required");
        }

        if (book.getAuthorName() == null || book.getAuthorName().isBlank()) {
            throw new IllegalArgumentException("Author name is required");
        }

        if (getBookById(book.getId()) != null) {
            throw new IllegalStateException("Book ID already exists");
        }

        books.add(book);

        return book;
    }

    // PUT
    public Book updateBook(int id, Book updatedBook) {

        Book existingBook = getBookById(id);

        if (existingBook == null) {
            return null;
        }

        if (updatedBook.getTitle() == null || updatedBook.getTitle().isBlank()) {
            throw new IllegalArgumentException("Title is required");
        }

        if (updatedBook.getAuthorName() == null || updatedBook.getAuthorName().isBlank()) {
            throw new IllegalArgumentException("Author name is required");
        }

        existingBook.setTitle(updatedBook.getTitle());
        existingBook.setAuthorName(updatedBook.getAuthorName());
        existingBook.setAvailable(updatedBook.isAvailable());

        return existingBook;
    }

    // DELETE
    public boolean deleteBook(int id) {

        Book book = getBookById(id);

        if (book == null) {
            return false;
        }

        books.remove(book);

        return true;
    }

    // SEARCH BY TITLE
    public List<Book> searchByTitle(String booktitle) {

        List<Book> results = new ArrayList<>();

        String searchTitle = booktitle.trim().toLowerCase();

        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(searchTitle)) {
                results.add(book);
            }
        }

        return results;
    }
}
