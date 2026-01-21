package com.library.library_management.dto;

import java.time.LocalDate;

//LocalDate and Date which ,what

public class LoanDTO {
    private long loanId;
    private LocalDate loanDate;
    private LocalDate returnDate;
    private long studentId;
    private long bookId;

    public LoanDTO() {}

    public long getLoanId() {
        return loanId;
    }

    public void setLoanId(long loanId) {
        this.loanId = loanId;
    }

    public LocalDate getLoanDate() {
        return loanDate;
    }

    public void setLoanDate(LocalDate loanDate) {
        this.loanDate = loanDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public long getStudentId() {
        return studentId;
    }

    public void setStudentId(long studentId) {
        this.studentId = studentId;
    }

    public long getBookId() {
        return bookId;
    }

    public void setBookId(long bookId) {
        this.bookId = bookId;
    }
    
    @Override
	public String toString() {
		return "LoanDTO [loanId=" + loanId + ", loanDate=" + loanDate + ", returnDate=" + returnDate + ", studentId="
				+ studentId + ", bookId=" + bookId + "]";
	}
}
