package com.library.library_management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.library.library_management.model.Book;

/**
 * Repository interface for Book entity.
 * Extends JpaRepository to provide CRUD operations and additional querying support.
 */
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    /**
     * Finds all books with the given title, ignoring case sensitivity.
     *
     * @param title The title of the book to search for.
     * @return List of books that match the given title (case-insensitive).
     */
    List<Book> findByBookTitleIgnoreCase(String title);

    /**
     * Finds all books that belong to the specified category ID.
     *
     * @param categoryId The ID of the category.
     * @return List of books that belong to the given category.
     */
    List<Book> findByCategoryCategoryId(long categoryId);

    /**
     * Finds all books associated with the specified author ID.
     *
     * @param authorId The ID of the author.
     * @return List of books written by the given author.
     */
    List<Book> findByAuthorsAuthorId(long authorId);
}
