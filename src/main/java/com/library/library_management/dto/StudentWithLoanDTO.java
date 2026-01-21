package com.library.library_management.dto;

import java.util.List;

public class StudentWithLoanDTO {

    private StudentDTO student;
    private List<LoanDTO> loans;

    public StudentWithLoanDTO() {
    }

    public StudentWithLoanDTO(StudentDTO student, List<LoanDTO> loans) {
        this.student = student;
        this.loans = loans;
    }

    public StudentDTO getStudent() {
        return student;
    }

    public void setStudent(StudentDTO student) {
        this.student = student;
    }

    public List<LoanDTO> getLoans() {
        return loans;
    }

    public void setLoans(List<LoanDTO> loans) {
        this.loans = loans;
    }

    @Override
    public String toString() {
        return "StudentWithLoanDTO [student=" + student + ", loans=" + loans + "]";
    }
}

