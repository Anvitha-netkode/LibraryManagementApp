package com.library.library_management.service.service_implementations;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.library.library_management.dto.LoanDTO;
import com.library.library_management.dto.StudentDTO;
import com.library.library_management.dto.StudentWithLoanDTO;
import com.library.library_management.exception.StudentNotFoundException;
import com.library.library_management.exception.StudentServiceException;
import com.library.library_management.model.Student;
import com.library.library_management.repository.StudentRepository;
import com.library.library_management.service.services.StudentService;

//Marks this class as a service component in Spring for dependency injection
@Service
public class StudentServiceImplementation implements StudentService {

	// Injects the StudentRepository dependency to perform CRUD operations on
	// Student data
	@Autowired
	private StudentRepository studentRepository;
	
	private final LoanServiceImplementation loanServiceImplementation;
	
	@Autowired
    public StudentServiceImplementation(LoanServiceImplementation loanServiceImplementation) {
        this.loanServiceImplementation = loanServiceImplementation;
    }

	// Adds a new student to the database and returns a success message with the
	// student ID
	@Override
	public String addStudent(StudentDTO studentDTO) {
		Student student = new Student(
				studentDTO.getStudentName(),
				studentDTO.getContactNumber(),
				studentDTO.getEmail(),
				studentDTO.getPassword(),
				studentDTO.getAddress(),
				studentDTO.getbooksCount()
				);
		studentRepository.save(student); 
		return String.format("Student added successfully with ID: %s", student.getStudentId());
	}

	// Retrieves all students from the database and returns them as a list of
	// StudentDTOs
	@Override
	public List<StudentDTO> getStudents() {
		List<Student> students = studentRepository.findAll(); // Fetch all students
		if (students.isEmpty()) {
			// Throw custom exception if no students are found
			throw new StudentNotFoundException("No students found.");
		}
		// Convert each Student entity to StudentDTO using stream
		return students.stream().map(this::convertToDTO).collect(Collectors.toList());
	}

	// Retrieves a student by ID. Throws a custom exception if not found.
	@Override
	public StudentDTO getStudentById(long studentId) {
		try {
			// Find student by ID or throw exception if not found
			Student student = studentRepository.findById(studentId).orElseThrow(
					() -> new StudentNotFoundException(String.format("Student not found with ID: %s", studentId)));
			return convertToDTO(student);
		} catch (Exception e) {
			// Wrap and throw a generic service-level exception for failure cases
			throw new StudentServiceException("Failed to fetch student", e);
		}
	}

	// Deletes a student by ID and returns a confirmation message
	@Override
	public String deleteStudentById(long studentId) {
		// Check if student exists before attempting deletion
		if (!studentRepository.existsById(studentId)) {
			throw new StudentNotFoundException(String.format("Student not found with ID: %s", studentId));
		}
		// Delete student and return confirmation
		studentRepository.deleteById(studentId);
		return String.format("Student deleted with ID: %s", studentId);
	}

	// Updates the number of books a student has borrowed
	@Override
	public String updateBookCount(long studentId, int newCount) {
		// Fetch student or throw if not found
		Student student = studentRepository.findById(studentId).orElseThrow(
				() -> new StudentNotFoundException(String.format("Student not found with ID: %s", studentId)));
		// Update book count and save the updated student
		student.setBooksCount(newCount);
		studentRepository.save(student);
		return String.format("Updated borrowed book count for student ID: %s", studentId);
	}

	// Converts a Student entity to a StudentDTO to decouple entity logic from the
	// API
	private StudentDTO convertToDTO(Student student) {
        StudentDTO dto = new StudentDTO();
        dto.setStudentId(student.getStudentId());
        dto.setStudentName(student.getStudentName());
        dto.setContactNumber(student.getContactNumber());
        dto.setEmail(student.getEmail());
        dto.setPassword(student.getPassword());
        dto.setAddress(student.getAddress());
        dto.setbooksCount(student.getBooksCount());
        return dto;
    }

	@Override
	public StudentWithLoanDTO getStudentWithLoans(long studentId) {
		StudentDTO studentDTO = getStudentById(studentId);
		List<LoanDTO> loans = loanServiceImplementation.getLoansByStudentId(studentId);
		if (loans == null || loans.isEmpty()) {
	        loans = Collections.emptyList(); 
	    }
		return new StudentWithLoanDTO(studentDTO, loans);
	}

	@Override
    public StudentDTO getStudentByEmailAndPassword(String email, String password) {
        Optional<Student> studentOptional = studentRepository.findByEmailAndPassword(email, password);

        if (studentOptional.isPresent()) {
            Student student = studentOptional.get();
            return convertToDTO(student);
        } else {
            throw new RuntimeException("Invalid email or password");
        }
    }
}

//@Override
//public Optional<Student> getStudentById(long studentId) {
//  return studentRepository.findById(studentId);
//}

//}catch (DataAccessException e) {
//    throw new StudentServiceException("Failed to fetch student due to database error", e);
