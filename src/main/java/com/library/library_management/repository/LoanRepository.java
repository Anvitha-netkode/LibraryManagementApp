package com.library.library_management.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.library.library_management.model.Loan;

/**
 * Repository interface for Loan entity.
 * Extends JpaRepository to provide CRUD operations and custom query methods for loans.
 */
public interface LoanRepository extends JpaRepository<Loan, Long> {

    /**
     * Finds all loans for a given student ID.
     *
     * @param studentId The ID of the student.
     * @return List of Loan entities for the specified student.
     */
    List<Loan> findByStudentStudentId(long studentId);

    /**
     * Finds all loans for a student where the book has not yet been returned (returnDate is null).
     *
     * @param studentId The ID of the student.
     * @return List of ongoing loans for the specified student.
     */
    List<Loan> findByStudentStudentIdAndReturnDateIsNull(long studentId);

    /**
     * Finds a specific loan by both book ID and student ID.
     * Typically used to update or check loan status for a specific student-book pair.
     *
     * @param bookId The ID of the book.
     * @param studentId The ID of the student.
     * @return Loan entity matching the book and student IDs.
     */
    Loan findByBookBookIdAndStudentStudentId(long bookId, long studentId);

    /**
     * Finds all loans for a specific book where the return date is still null (book is not returned).
     *
     * @param bookId The ID of the book.
     * @return List of active (unreturned) loans for the specified book.
     */
    List<Loan> findByBookBookIdAndReturnDateIsNull(long bookId);
    Optional<Loan> findFirstByBookBookIdAndStudentStudentIdAndReturnDateIsNull(long bookId, long studentId);

}

//Not correct,Because it does not follow the correct return type for custom derived query methods.
//boolean findByBookBookIdAndReturnDateIsNull(long bookId);
