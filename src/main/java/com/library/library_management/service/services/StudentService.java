package com.library.library_management.service.services;

import java.util.List;

import com.library.library_management.dto.StudentDTO;
import com.library.library_management.dto.StudentWithLoanDTO;

public interface StudentService {
	
	public String addStudent(StudentDTO student);
	public List<StudentDTO> getStudents();
	public StudentDTO getStudentById(long studentId);

	public String deleteStudentById(long studentId);
	
	public String updateBookCount(long studentId,int newCount);
	public StudentWithLoanDTO getStudentWithLoans(long studentId);
	
	    StudentDTO getStudentByEmailAndPassword(String email, String password);
	

	
}
