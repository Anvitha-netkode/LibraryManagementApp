package com.library.library_management.service.service_implementations;

import com.library.library_management.dto.BookDTO;
import com.library.library_management.dto.BookResponseDTO;
import com.library.library_management.exception.AuthorNotFoundException;
import com.library.library_management.exception.BookNotFoundException;
import com.library.library_management.exception.CategoryNotFoundException;
import com.library.library_management.model.Author;
import com.library.library_management.model.Book;
import com.library.library_management.model.Category;
import com.library.library_management.repository.AuthorRepository;
import com.library.library_management.repository.BookRepository;
import com.library.library_management.repository.CategoryRepository;
import com.library.library_management.service.services.BookService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

//Marks this class as a Spring Service component, making it eligible for component scanning
@Service
public class BookServiceImplementation implements BookService {

 // Logger instance for logging messages
 Logger logger = LoggerFactory.getLogger(BookService.class);

 // Injects the BookRepository for database operations on Book entities
 @Autowired
 private BookRepository bookRepository;

 // Injects the AuthorRepository for accessing author data
 @Autowired
 private AuthorRepository authorRepository;

 // Injects the CategoryRepository for accessing category data
 @Autowired
 private CategoryRepository categoryRepository;

 /**
  * Adds a new book to the library system.
  *
  * @param book The BookDTO object containing book details including title, year, copies, authorId, and categoryId.
  * @return A success message if the book is added, or a message indicating a duplicate if it already exists.
  * @throws AuthorNotFoundException if the given authorId is not found.
  * @throws CategoryNotFoundException if the given categoryId is not found.
  */
 @Override
 public String addBook(BookDTO book) {
     long authorId = book.getAuthorId();
     long categoryId = book.getCategoryId();
     String bookTitle = book.getBookTitle();
     LocalDate pubYear = book.getPublishedYear();
     int bookCopies = book.getBookCopies();

     // Validate category
     Category category = categoryRepository.findById(categoryId)
             .orElseThrow(() -> new CategoryNotFoundException(
                     String.format("Category not found with id: %d", categoryId)
             ));

     // Validate author
     Author author = authorRepository.findById(authorId)
             .orElseThrow(() -> new AuthorNotFoundException(
                     String.format("Author not found with id: %d", authorId)
             ));

     Set<Author> authors = new HashSet<>();
     authors.add(author);

     // Check for existing book with same title, year, category, and author
     List<Book> existingBooks = bookRepository.findByBookTitleIgnoreCase(bookTitle);
     for (Book b : existingBooks) {
         boolean sameYear = b.getPublishedYear().equals(pubYear);
         boolean sameCategory = b.getCategory().getCategoryId() == categoryId;
         Set<Long> existingAuthorIds = b.getAuthors().stream()
                 .map(Author::getAuthorId).collect(Collectors.toSet());

         if (sameYear && sameCategory && existingAuthorIds.contains(authorId)) {
             return "Book already exists with the same title, year, category, and author.";
         }
     }

     // Save new book
     Book b = new Book(category, bookTitle, pubYear, bookCopies);
     b.setAuthors(authors);
     b.setIsbn(book.getIsbn());
     b.setImageUrl(book.getImageUrl());
     bookRepository.save(b);

     return String.format("Book '%s' added successfully.", bookTitle);
 }

 /**
  * Deletes a book by its ID.
  *
  * @param bookId The ID of the book to delete.
  * @return A confirmation message after deletion.
  * @throws BookNotFoundException if the book doesn't exist.
  */
 @Override
 public String deleteBook(long bookId) {
     if (!bookRepository.existsById(bookId)) {
         throw new BookNotFoundException(
                 String.format("Book not found with id: %d", bookId)
         );
     }
     bookRepository.deleteById(bookId);
     return String.format("Book deleted with id: %d", bookId);
 }

 /**
  * Deletes all books under a specific category.
  *
  * @param categoryId The category ID to delete books from.
  * @return A message confirming deletion.
  * @throws BookNotFoundException if no books are found in the specified category.
  */
 @Override
 public String deleteBooksByCategoryId(long categoryId) {
     List<Book> books = bookRepository.findByCategoryCategoryId(categoryId);
     if (books.isEmpty()) {
         throw new BookNotFoundException(
                 String.format("No books found in category ID: %d", categoryId)
         );
     }
     bookRepository.deleteAll(books);
     return String.format("All books deleted in category ID: %d", categoryId);
 }

 /**
  * Updates the number of copies available for a book.
  *
  * @param bookId The ID of the book to update.
  * @param newCopies The new number of copies.
  * @return A confirmation message after updating.
  * @throws BookNotFoundException if the book is not found.
  */
 @Override
 public String updateBookCopies(long bookId, int newCopies) {
     logger.debug("Service: Updating book copies inside method.");
     Book book = bookRepository.findById(bookId)
             .orElseThrow(() -> new BookNotFoundException(
                     String.format("Book not found with ID: %d", bookId)
             ));
     book.setBookCopies(newCopies);
     bookRepository.save(book);
     return String.format("Updated book copies for book ID: %d", bookId);
 }

 /**
  * Checks if books are available in a given category.
  *
  * @param categoryId The category ID to check.
  * @return true if books are found, false otherwise.
  */
 @Override
 public boolean isBooksByCategoryIdAvailable(long categoryId) {
     return !bookRepository.findByCategoryCategoryId(categoryId).isEmpty();
 }

 /**
  * Checks if any books are written by the given author.
  *
  * @param authorId The author ID to check.
  * @return true if books exist for the author, false otherwise.
  */
 @Override
 public boolean isBooksByAuthorIdAvailable(long authorId) {
     return !bookRepository.findByAuthorsAuthorId(authorId).isEmpty();
 }

 /**
  * Checks whether the book is currently out of stock (all copies on loan).
  *
  * @param bookId The ID of the book to check.
  * @return true if all copies are loaned, false otherwise.
  * @throws BookNotFoundException if the book is not found.
  */
 @Override
 public boolean isBookOnLoan(long bookId) {
     Book book = bookRepository.findById(bookId)
             .orElseThrow(() -> new BookNotFoundException(
                     String.format("Book not found with ID: %d", bookId)
             ));
     return book.getBookCopies() <= 0;
 }

 /**
  * Fetches all books from the system.
  *
  * @return A list of BookResponseDTOs representing all books.
  * @throws BookNotFoundException if no books are found.
  */
 @Override
 public List<BookResponseDTO> getAllBooks() {
     List<Book> books = bookRepository.findAll();
     if (books.isEmpty()) {
         throw new BookNotFoundException("No books available in the library.");
     }
     return books.stream().map(this::convertToDTO).collect(Collectors.toList());
 }

 /**
  * Retrieves books by title (case-insensitive).
  *
  * @param bookTitle The title to search for.
  * @return A list of BookResponseDTOs.
  * @throws BookNotFoundException if no books are found with the title.
  */
 @Override
 public List<BookResponseDTO> getAllBooksByBookTitle(String bookTitle) {
     List<Book> books = bookRepository.findByBookTitleIgnoreCase(bookTitle);
     if (books.isEmpty()) {
         throw new BookNotFoundException(
                 String.format("No books found with title: %s", bookTitle)
         );
     }
     return books.stream().map(this::convertToDTO).collect(Collectors.toList());
 }

 /**
  * Retrieves all books under a given category.
  *
  * @param categoryId The ID of the category.
  * @return A list of BookResponseDTOs.
  * @throws BookNotFoundException if no books are found in the category.
  */
 @Override
 public List<BookResponseDTO> getBooksByCategoryId(long categoryId) {
     List<Book> books = bookRepository.findByCategoryCategoryId(categoryId);
     if (books.isEmpty()) {
         throw new BookNotFoundException(
                 String.format("No books found in category ID: %d", categoryId)
         );
     }
     return books.stream().map(this::convertToDTO).collect(Collectors.toList());
 }

 /**
  * Retrieves all books written by a specific author.
  *
  * @param authorId The ID of the author.
  * @return A list of BookResponseDTOs.
  * @throws BookNotFoundException if no books are found for the author.
  */
 @Override
 public List<BookResponseDTO> getBooksByAuthorId(long authorId) {
     List<Book> books = bookRepository.findByAuthorsAuthorId(authorId);
     if (books.isEmpty()) {
         throw new BookNotFoundException(
                 String.format("No books found for author ID: %d", authorId)
         );
     }
     return books.stream().map(this::convertToDTO).collect(Collectors.toList());
 }

 /**
  * Retrieves a book by its ID.
  *
  * @param bookId The ID of the book.
  * @return A BookResponseDTO containing book details.
  * @throws BookNotFoundException if the book is not found.
  */
 @Override
 public BookResponseDTO getBookById(long bookId) {
     Book book = bookRepository.findById(bookId)
             .orElseThrow(() -> new BookNotFoundException(
                     String.format("Book not found with ID: %d", bookId)
             ));
     return convertToDTO(book);
 }

 /**
  * Returns the number of available copies for a given book.
  *
  * @param bookId The ID of the book.
  * @return The number of available copies.
  * @throws BookNotFoundException if the book is not found.
  */
 @Override
 public int getAvailableBookCopies(long bookId) {
     Book book = bookRepository.findById(bookId)
             .orElseThrow(() -> new BookNotFoundException(
                     String.format("Book not found with id: %d", bookId)
             ));
     return book.getBookCopies();
 }

 /**
  * Converts a Book entity to a BookResponseDTO.
  *
  * @param book The Book entity.
  * @return The converted BookResponseDTO.
  */
 private BookResponseDTO convertToDTO(Book book) {
     return new BookResponseDTO(
             book.getBookId(),
             book.getBookTitle(),
             book.getPublishedYear(),
             book.getBookCopies(),
             book.getCategory().getCategoryName(),
             book.getAuthors().stream().map(Author::getAuthorName).collect(Collectors.toList()),
             book.getIsbn(),
             book.getImageUrl()
     );
 }
 
 @Override
 public String updateBook(long bookId, BookDTO bookDTO) {
     Book book = bookRepository.findById(bookId)
             .orElseThrow(() -> new BookNotFoundException("Book not found with id: " + bookId));

     Category category = categoryRepository.findById(bookDTO.getCategoryId())
             .orElseThrow(() -> new CategoryNotFoundException("Category not found with id: " + bookDTO.getCategoryId()));

     Author author = authorRepository.findById(bookDTO.getAuthorId())
             .orElseThrow(() -> new AuthorNotFoundException("Author not found with id: " + bookDTO.getAuthorId()));

     book.setBookTitle(bookDTO.getBookTitle());
     book.setPublishedYear(bookDTO.getPublishedYear());
     book.setBookCopies(bookDTO.getBookCopies());
     book.setCategory(category);
     
     Set<Author> authors = new HashSet<>();
     authors.add(author);
     book.setAuthors(authors);

     book.setIsbn(bookDTO.getIsbn());
     book.setImageUrl(bookDTO.getImageUrl());

     bookRepository.save(book);
     return "Book with ID " + bookId + " updated successfully.";
 }

 @Override
 public boolean isBookByNameAvailable(String name) {
     return !bookRepository.findByBookTitleIgnoreCase(name).isEmpty();
 }
}





//public String addBook(long authorId, long categoryId, String bookTitle, String pubYear, int bookCopies) {
//  Category category = categoryRepository.findById(categoryId)
//          .orElseThrow(() -> new CategoryNotFoundException("Category not found with id: " + categoryId));
//
//  Author author = authorRepository.findById(authorId)
//          .orElseThrow(() -> new AuthorNotFoundException("Author not found with id: " + authorId));
//
//  Set<Author> authors = new HashSet<>();
//  authors.add(author);
//
//  List<Book> existingBooks = bookRepository.findByBookTitleIgnoreCase(bookTitle);
//  for (Book book : existingBooks) {
//      boolean sameYear = book.getPublishedYear().equals(pubYear);
//      boolean sameCategory = book.getCategory().getCategoryId() == categoryId;
//      Set<Long> existingAuthorIds = book.getAuthors().stream().map(Author::getAuthorId).collect(Collectors.toSet());
//      if (sameYear && sameCategory && existingAuthorIds.contains(authorId)) {
//          return "Book already exists with the same title, year, category, and author.";
//      }
//  }
//
//  Book book = new Book(category, bookTitle, pubYear, bookCopies);
//  book.setAuthors(authors);
//  bookRepository.save(book);
//
//  return "Book '" + bookTitle + "' added successfully.";
//}


//@Override
//public List<BookDTO> getAllBooks() {
//	List<Book> books = bookRepository.findAll();
//  if (books.isEmpty()) {
//      throw new BookNotFoundException("No books available in the library.");
//  }
//  return books.stream().map(this::convertToDTO).collect(Collectors.toList());
//}
//
//@Override
//public List<BookDTO> getAllBooksByBookTitle(String bookTitle) {
//	List<Book> books = bookRepository.findByBookTitleIgnoreCase(bookTitle);
//  if (books.isEmpty()) {
//      throw new BookNotFoundException("No books found with title: " + bookTitle);
//  }
//  return books.stream().map(this::convertToDTO).collect(Collectors.toList());
//}
//
//@Override
//public List<BookDTO> getBooksByCategoryId(long categoryId) {
//	List<Book> books = bookRepository.findByCategoryCategoryId(categoryId);
//  if (books.isEmpty()) {
//      throw new BookNotFoundException("No books found in category ID: " + categoryId);
//  }
//  return books.stream().map(this::convertToDTO).collect(Collectors.toList());
//}
//
//@Override
//public List<BookDTO> getBooksByAuthorId(long authorId) {
//	List<Book> books = bookRepository.findByAuthorsAuthorId(authorId);
//  if (books.isEmpty()) {
//      throw new BookNotFoundException("No books found for author ID: " + authorId);
//  }
//  return books.stream().map(this::convertToDTO).collect(Collectors.toList());
//}
//
//@Override
//public BookDTO getBookById(long bookId) {
//	Book book = bookRepository.findById(bookId)
//          .orElseThrow(() -> new BookNotFoundException("Book not found with ID: " + bookId));
//  return convertToDTO(book);
//}
//
//private BookDTO convertToDTO(Book book) {
//  return new BookDTO(
//          book.getBookId(),
//          book.getBookTitle(),
//          book.getPublishedYear(),
//          book.getBookCopies(),
//          book.getCategory().getCategoryName(),
//          book.getAuthors().stream().map(Author::getAuthorName).collect(Collectors.toList())
//  );
//}    

