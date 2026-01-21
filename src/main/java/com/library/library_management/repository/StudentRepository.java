package com.library.library_management.repository;

import com.library.library_management.model.Student;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Student entity.
 * 
 * This interface provides basic CRUD (Create, Read, Update, Delete) operations 
 * and query method capabilities for the Student entity by extending JpaRepository.
 * 
 * The JpaRepository interface takes two parameters:
 *   - Student: The entity type this repository manages.
 *   - Long: The type of the entity’s primary key.
 */
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
   
    // Custom query methods can be added here, such as:
    // Optional<Student> findByEmail(String email);
    // boolean existsByRollNumber(String rollNumber);
	Optional<Student> findByEmailAndPassword(String email, String password);


}
