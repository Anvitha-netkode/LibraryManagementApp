package com.library.library_management.controller;

import com.library.library_management.dto.LoanDTO;
import com.library.library_management.service.services.LoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController // Marks this class as a REST controller that handles HTTP requests
@RequestMapping("/loan") // Base URI for all endpoints in this controller
public class LoanController {

    @Autowired
    private LoanService loanService; // Injects the LoanService for business logic

    /**
     * Retrieves all loans from the system.
     * @return List of all LoanDTOs.
     */
    @GetMapping
    public ResponseEntity<List<LoanDTO>> getAllLoans() {
        return ResponseEntity.ok(loanService.getAllLoans());
    }

    /**
     * Retrieves all loan records for a specific student.
     * @param studentId the ID of the student
     * @return List of LoanDTOs for the given student
     */
    @GetMapping("{studentId}")
    public ResponseEntity<List<LoanDTO>> getLoansByStudentId(@PathVariable long studentId) {
        return ResponseEntity.ok(loanService.getLoansByStudentId(studentId));
    }

    /**
     * Creates a new loan record (borrows a book for a student).
     * @param studentId the ID of the student
     * @param bookId the ID of the book to be borrowed
     * @return Status message indicating success or failure
     */
    @PostMapping
    //should check where to implement here only think so but in body
    public ResponseEntity<String> addLoan(@RequestParam long studentId,
                                          @RequestParam long bookId) {
        return ResponseEntity.ok(loanService.addLoan(studentId, bookId));
    }

    /**
     * Marks a book as returned by updating its return date.
     * @param bookId the ID of the book
     * @param studentId the ID of the student who borrowed the book
     * @return Status message indicating success or failure
     */
    @PutMapping("/return")
    //update in body
    public ResponseEntity<String> updateReturnDate(@RequestParam long bookId,
                                                   @RequestParam long studentId) {
        return ResponseEntity.ok(loanService.updateReturnDateByBookIdandStudentId(bookId, studentId));
    }

    /**
     * Retrieves all unreturned loans for a student.
     * Useful to track overdue or active borrowings.
     * @param studentId the ID of the student
     * @return List of LoanDTOs that have not been returned
     */
    @GetMapping("/not-returned/{studentId}")
    public ResponseEntity<List<LoanDTO>> getUnreturnedLoans(@PathVariable long studentId) {
        return ResponseEntity.ok(loanService.getLoanofStudentIfBookNotReturned(studentId));
    }

    /**
     * Checks if a particular book is currently on loan.
     * @param bookId the ID of the book
     * @return true if the book is currently loaned out, false otherwise
     */
    @GetMapping("/exists/{bookId}")
    public ResponseEntity<Boolean> isBookOnLoan(@PathVariable long bookId){
        return ResponseEntity.ok(loanService.isBookOnLoan(bookId));
    }
}
