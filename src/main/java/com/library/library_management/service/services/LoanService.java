package com.library.library_management.service.services;

import com.library.library_management.dto.LoanDTO;
import java.util.List;

public interface LoanService {
    List<LoanDTO> getAllLoans();
    List<LoanDTO> getLoansByStudentId(long studentId);
    String addLoan(long studentId, long bookId);
    String updateReturnDateByBookIdandStudentId(long bookId, long studentId);
    public List<LoanDTO> getLoanofStudent(long studentId);
    List<LoanDTO> getLoanofStudentIfBookNotReturned(long studentId);
    boolean isBookOnLoan(long bookId);
}
