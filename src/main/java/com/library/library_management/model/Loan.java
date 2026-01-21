package com.library.library_management.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
//import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "loan")
public class Loan {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private long loanId;
	
//	@Column(name = "loanDate")
	private  LocalDate loanDate;
	
//	@Column(name = "returnDate")
	private LocalDate returnDate;
    
    @ManyToOne
    @JoinColumn(name = "student_id", referencedColumnName = "student_id", nullable = false)
    private Student student;

    @ManyToOne
    @JoinColumn(name = "book_id")
    private Book book; 
    
    public Loan() {}
    
    public Loan(LocalDate loanDate, LocalDate returnDate) {
        this.loanDate = loanDate;
        this.returnDate = returnDate;
    }
    
    public Loan( LocalDate loanDate) {
        this.loanDate = loanDate;
    } 
    
    public Loan(LocalDate loanDate, LocalDate returnDate, Student student, Book book) {
        this.loanDate = loanDate;
        this.returnDate = returnDate;
        this.student = student;
        this.book = book;
    }

    public void setLoanDate(LocalDate loanDate) {
    	this.loanDate = loanDate;
    }
    
    public long getLoanId() {
		return loanId;
	}

	public LocalDate getLoanDate() {
		return loanDate;
	}

	public LocalDate getReturnDate() {
		return returnDate;
	}

	public void setReturnDate(LocalDate localDate) {
        this.returnDate = localDate;
    }
	
    public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

	public Book getBook() {
		return book;
	}

	public void setBook(Book book) {
		this.book = book;
	}

	@Override
    public String toString() {
        return ("id=" + loanId + ", loanDate=" + loanDate);
    }
   
}
