package com.library.library_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.library.library_management.model.Category;

import java.util.Optional;

/**
 * Repository interface for Category entity.
 * Extends JpaRepository to provide standard CRUD operations and custom query methods.
 */
public interface CategoryRepository extends JpaRepository<Category, Long> {

    /**
     * Custom query method to find a Category by its name.
     *
     * @param name The name of the category to search for.
     * @return An Optional containing the Category if found, or empty if not found.
     */
    Optional<Category> findByCategoryName(String name);
}
