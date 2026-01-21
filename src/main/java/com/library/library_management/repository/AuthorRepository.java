package com.library.library_management.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.library.library_management.model.Author;

/**
 * Repository interface for performing CRUD and custom operations on Author entities.
 * 
 * Extends JpaRepository to inherit basic CRUD operations.
 * JpaRepository<Author, Long>:
 *   - Author: The entity managed by the repository.
 *   - Long: The type of the primary key of the Author entity.
 */
@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

    /**
     * Custom method to find an Author by name, case-insensitive.
     * Returns an Optional that may or may not contain the Author.
     *
     * @param authorName the name of the author to search for
     * @return Optional containing the Author if found, otherwise empty
     */
    Optional<Author> findByAuthorNameIgnoreCase(String authorName);

    /**
     * Checks if an Author exists by their name (case-sensitive).
     *
     * @param name the name of the author
     * @return true if an author with the given name exists, false otherwise
     */
    boolean existsByAuthorName(String name);

}


//interface ctrl+click a method if more methods available which method appears
//repository from one to other or service
//many to many relation in db and spring jpa ,how to handle
//Exception handling for several requests
//authorization
//jwt service
//one to other link web api's from java to db,frontend to db
//update and learn files,jdbc libmansystem
//learn spring jdbc
//include validation for fields