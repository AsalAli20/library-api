
package com.asal.libraryapi;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import java.util.List;

@RestController
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // GET ALL
    @GetMapping("/books")
    public List<Book> getBooks() {
        return bookService.getBooks();
    }

    // GET BY ID
    @GetMapping("/books/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable int id) {

        if (id <= 0) {
            return ResponseEntity.badRequest().build();
        }

        Book book = bookService.getBookById(id);

        if (book == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(book);
    }

    // POST
    @PostMapping("/books")
    public ResponseEntity<?> addBook(@RequestBody Book book) {

        try {
            Book addedBook = bookService.addBook(book);

            return ResponseEntity.status(HttpStatus.CREATED)
                                 .body(addedBook);

        } catch (IllegalArgumentException e) {

            return ResponseEntity.badRequest()
                                 .body(e.getMessage());

        } catch (IllegalStateException e) {

            return ResponseEntity.status(HttpStatus.CONFLICT)
                                 .body(e.getMessage());
        }
    }

    // PUT
    @PutMapping("/books/{id}")
    public ResponseEntity<?> updateBook(
            @PathVariable int id,
            @RequestBody Book book) {

        if (id <= 0) {
            return ResponseEntity.badRequest()
                                 .body("Invalid ID");
        }

        try {
            Book updatedBook = bookService.updateBook(id, book);

            if (updatedBook == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                                     .body("Book not found");
            }

            return ResponseEntity.ok(updatedBook);

        } catch (IllegalArgumentException e) {

            return ResponseEntity.badRequest()
                                 .body(e.getMessage());
        }
    }

    // DELETE
    @DeleteMapping("/books/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable int id) {

        if (id <= 0) {
            return ResponseEntity.badRequest().build();
        }

        boolean deleted = bookService.deleteBook(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    // SEARCH BY TITLE
    @GetMapping("/books/search")
    public List<Book> searchByTitle(@RequestParam String title) {
        return bookService.searchByTitle(title);
    }
}
