package com.library.library_management.service.service_implementations;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.library.library_management.dto.LoanDTO;
import com.library.library_management.exception.LoanNotFoundException;
import com.library.library_management.model.Book;
import com.library.library_management.model.Loan;
import com.library.library_management.model.Student;
import com.library.library_management.repository.BookRepository;
import com.library.library_management.repository.LoanRepository;
import com.library.library_management.repository.StudentRepository;
import com.library.library_management.service.services.LoanService;

//Marks this class as a Spring service component
@Service
public class LoanServiceImplementation implements LoanService {

	// Injects the LoanRepository to perform loan-related database operations
	@Autowired
	private LoanRepository loanRepository;

	// Injects the StudentRepository to fetch student details
	@Autowired
	private StudentRepository studentRepository;

	// Injects the BookRepository to fetch and update book details
	@Autowired
	private BookRepository bookRepository;

	// Helper method to convert a Loan entity into a LoanDTO object
	private LoanDTO convertToDTO(Loan loan) {
		LoanDTO dto = new LoanDTO();
		dto.setLoanId(loan.getLoanId());
		dto.setLoanDate(loan.getLoanDate());
		dto.setReturnDate(loan.getReturnDate());
		dto.setStudentId(loan.getStudent().getStudentId());
		dto.setBookId(loan.getBook().getBookId());
		return dto;
	}

	// Retrieves all loans and converts them into a list of LoanDTOs
	@Override
	public List<LoanDTO> getAllLoans() {
		return loanRepository.findAll().stream().map(this::convertToDTO).collect(Collectors.toList());
	}

	// Returns all loans for a given student ID or throws exception if none found
	@Override
	public List<LoanDTO> getLoansByStudentId(long studentId) {
		List<Loan> loans = loanRepository.findByStudentStudentId(studentId);
		if (loans.isEmpty()) {
			throw new LoanNotFoundException(String.format("No loans found for student ID: %s", studentId));
		}
		return loans.stream().map(this::convertToDTO).collect(Collectors.toList());
	}

	// Adds a new loan for a student and a book after validating their existence and
	// availability
	@Override
	public String addLoan(long studentId, long bookId) {
		// Find student or throw exception
		Student student = studentRepository.findById(studentId)
				.orElseThrow(() -> new LoanNotFoundException("Student not found"));

		// Find book or throw exception
		Book book = bookRepository.findById(bookId).orElseThrow(() -> new LoanNotFoundException("Book not found"));

		// Check if the book is available (copies > 0)
		if (book.getBookCopies() <= 0) {
			throw new LoanNotFoundException("Book not available for loan");
		}

		// Create a new loan
		Loan loan = new Loan();
		loan.setStudent(student);
		loan.setBook(book);
		loan.setLoanDate(LocalDate.now()); // Set current date
		loan.setReturnDate(null); // Not returned yet

		loanRepository.save(loan); // Save the loan
		book.setBookCopies(book.getBookCopies() - 1); // Reduce available copies
		bookRepository.save(book); // Save updated book info

		return "Loan added successfully.";
	}

	// Updates the return date of a book loaned to a student, and increases book
	// copy count
	@Override
	public String updateReturnDateByBookIdandStudentId(long bookId, long studentId) {
		Optional<Loan> optionalLoan = loanRepository.findFirstByBookBookIdAndStudentStudentIdAndReturnDateIsNull(bookId,
				studentId);

		if (optionalLoan.isEmpty()) {
			throw new RuntimeException("No active loan found for student " + studentId + " and book " + bookId);
		}

		Loan loan = optionalLoan.get();
		// Update return date to current date
		loan.setReturnDate(LocalDate.now());
		loanRepository.save(loan);

		// Increase available copies of the book
		Book book = loan.getBook();
		book.setBookCopies(book.getBookCopies() + 1);
		bookRepository.save(book);

		return "Return date updated successfully.";
	}

	// Returns list of all active (unreturned) loans for a student
	@Override
	public List<LoanDTO> getLoanofStudentIfBookNotReturned(long studentId) {
		List<Loan> loans = loanRepository.findByStudentStudentIdAndReturnDateIsNull(studentId);
		if (loans.isEmpty()) {
			throw new LoanNotFoundException(String.format("No unreturned books for student ID: %s", studentId));
		}
		return loans.stream().map(this::convertToDTO).collect(Collectors.toList());
	}

	// Returns all loans (returned and unreturned) for a student
	@Override
	public List<LoanDTO> getLoanofStudent(long studentId) {
		List<Loan> loans = loanRepository.findByStudentStudentId(studentId);
		if (loans.isEmpty()) {
			throw new LoanNotFoundException(String.format("No unreturned books for student ID: %s", studentId));
		}
		return loans.stream().map(l -> convertToDTO(l)).collect(Collectors.toList());
	}

	// Checks whether a particular book is currently on loan (not yet returned)
	@Override
	public boolean isBookOnLoan(long bookId) {
		return !loanRepository.findByBookBookIdAndReturnDateIsNull(bookId).isEmpty();
	}

}
