package com.library.library_management.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.library.library_management.dto.BookDTO;
import com.library.library_management.exception.BookNotFoundException;
import com.library.library_management.exception.BookServiceException;
import com.library.library_management.service.services.BookService;

import jakarta.validation.Valid;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/book")  // Base URL path for all book-related APIs
@Validated
public class BookController {
    
    // Logger for debugging or info messages
    Logger logger = LoggerFactory.getLogger(BookController.class);

    // Inject BookService to delegate business logic
    @Autowired
    private BookService bookService;

    /**
     * POST /books
     * Adds a new book to the system.
     *
     * @param book BookDTO with book details
     * @return ResponseEntity with status and message
     */
//    @PreAuthorize("hasRole('LIBRARIAN')")
    @PostMapping
    public ResponseEntity<String> addBook(@Valid @RequestBody BookDTO book) {
        try {
            String response = bookService.addBook(book);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (BookServiceException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("Failed to add book: " + e.getMessage());
        }
    }

    /**
     * DELETE /book/{bookId}
     * Deletes a book by its ID.
     */
//    @PreAuthorize("hasRole('LIBRARIAN')")
    @DeleteMapping("/{bookId}")
    public ResponseEntity<String> deleteBook(@PathVariable long bookId) {
        try {
            String response = bookService.deleteBook(bookId);
            return ResponseEntity.ok(response);
        } catch (BookNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (BookServiceException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("Failed to delete book: " + e.getMessage());
        }
    }

    /**
     * DELETE /book/category/{categoryId}
     * Deletes all books belonging to a specific category.
     */
//    @PreAuthorize("hasRole('LIBRARIAN')")
    @DeleteMapping("category/{categoryId}")
    public ResponseEntity<String> deleteBooksByCategoryId(@PathVariable long categoryId) {
        try {
            String response = bookService.deleteBooksByCategoryId(categoryId);
            return ResponseEntity.ok(response);
        } catch (BookServiceException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("Error deleting books by category: " + e.getMessage());
        }
    }

    /**
     * PUT /book/copies
     * Updates the number of available copies of a book.
     */
//    @PreAuthorize("hasRole('LIBRARIAN')")
    @PutMapping("/{bookId}/copies")
    public ResponseEntity<String> updateBookCopies(@PathVariable long bookId, @RequestParam int newCopies) {
        logger.debug("Controller: Received request to update book copies.");
        try {
            String response = bookService.updateBookCopies(bookId, newCopies);
            return ResponseEntity.ok(response);
        } catch (BookNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (BookServiceException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("Failed to update copies: " + e.getMessage());
        }
    }

    /**
     * GET /book/exists/category/{categoryId}
     * Checks if any books exist in the given category.
     */
    @GetMapping("/category/{categoryId}/exists")
    public ResponseEntity<Boolean> isBookByCategoryIdAvailable(@PathVariable long categoryId) {
        try {
            return ResponseEntity.ok(bookService.isBooksByCategoryIdAvailable(categoryId));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(false);
        }
    }
    
    /**
     * GET /book/author/{authorId}
     * Checks if any books exist for the given author.
     */
    @GetMapping("/author/{authorId}/exists")
    public ResponseEntity<Boolean> isBooksByAuthorIdAvailable(@PathVariable long authorId) {
        try {
            return ResponseEntity.ok(bookService.isBooksByAuthorIdAvailable(authorId));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(false);
        }
    }

    /**
     * GET /books
     * Fetches all books in the system.
     */
    @GetMapping
    public ResponseEntity<?> getAllBooks() {
        try {
            return ResponseEntity.ok(bookService.getAllBooks());
        } catch (BookServiceException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * GET /books/title/{title}
     * Fetches all books matching a specific title.
     */
    @GetMapping("/title/{title}")
    public ResponseEntity<?> getBooksByTitle(@RequestParam String title) {
        try {
            return ResponseEntity.ok(bookService.getAllBooksByBookTitle(title));
        } catch (BookServiceException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * GET /books/category/{categoryId}
     * Fetches all books that belong to a specific category.
     */
    @GetMapping("/category/{categoryId}")
    public ResponseEntity<?> getBooksByCategoryId(@PathVariable long categoryId) {
        try {
            return ResponseEntity.ok(bookService.getBooksByCategoryId(categoryId));
        } catch (BookServiceException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * GET /books/author/{authorId}
     * Fetches all books written by a specific author.
     */
    @GetMapping("/author/{authorId}")
    public ResponseEntity<?> getBooksByAuthorId(@PathVariable long authorId) {
        try {
            return ResponseEntity.ok(bookService.getBooksByAuthorId(authorId));
        } catch (BookServiceException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * GET /books/{bookId}
     * Fetches a book by its ID.
     */
    @GetMapping("/{bookId}")
    public ResponseEntity<?> getBookById(@PathVariable long bookId) {
        try {
            return ResponseEntity.ok(bookService.getBookById(bookId));
        } catch (BookNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (BookServiceException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("Failed to fetch book: " + e.getMessage());
        }
    }

    /**
     * GET /books/copies/{bookId}
     * Returns the number of available copies for a specific book.
     */
    @GetMapping("/{bookId}/copies")
    public ResponseEntity<?> getAvailableCopies(@PathVariable long bookId) {
        try {
            return ResponseEntity.ok(bookService.getAvailableBookCopies(bookId));
        } catch (BookNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (BookServiceException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("Failed to get copies: " + e.getMessage());
        }
    }
    
    @PutMapping("/{bookId}")
    public ResponseEntity<String> updateBook(@PathVariable long bookId,@Valid @RequestBody BookDTO bookDTO) {
        return ResponseEntity.ok(bookService.updateBook(bookId, bookDTO));
    }
    
    @GetMapping("/exists")
    public ResponseEntity<Boolean> isBookByNameAvailable(@RequestParam String name) {
        return ResponseEntity.ok(bookService.isBookByNameAvailable(name));
    }
}






//public ResponseEntity<List<BookResponseDTO>> getBooksByTitle(@PathVariable String title) {

//unable to catch exception when I want to return a string instead of list
//public ResponseEntity<List<BookResponseDTO>> getAllBooks() {

//how to know this method should be in book or loan
//below not correct response for required request


//@GetMapping("/exists/loan/{bookId}")
//public ResponseEntity<Boolean> isBookOnLoan(@PathVariable long bookId) {
//	boolean response = bookService.isBookOnLoan(bookId);
//	return ResponseEntity.ok(response);
//}


//constructor overloading possible for dto's not supported here
//custom methods in repository need to change like list or need to implement them
