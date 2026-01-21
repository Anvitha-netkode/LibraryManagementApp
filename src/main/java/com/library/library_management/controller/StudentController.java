//package com.library.library_management.controller;
//
//import com.library.library_management.dto.StudentDTO;
//import com.library.library_management.model.Student;
//import com.library.library_management.service.services.StudentService;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/students")
//public class StudentController {
//
//    @Autowired
//    private StudentService studentService;
//
//    @PostMapping
//    public String addStudent(@RequestBody Student student) {
//        return studentService.addStudent(student);
//    }
//
//    @GetMapping
//    public List<StudentDTO> getAllStudents() {
//        return studentService.getStudents();
//    }
//
//    @GetMapping("/{id}")
//    public Student getStudentById(@PathVariable("id") long studentId) {
//        return studentService.getStudentById(studentId);
//    }
//
//    @DeleteMapping("/{id}")
//    public String deleteStudent(@PathVariable("id") long studentId) {
//        return studentService.deleteStudentById(studentId);
//    }
//
//    @PutMapping("/updateBookCount/{id}")
//    public String updateBookCount(@PathVariable("id") long studentId,
//                                   @RequestParam() int count) {
//        return studentService.updateBookCount(studentId, count);
//    }
//
//}

package com.library.library_management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.library.library_management.dto.StudentDTO;
import com.library.library_management.dto.StudentWithLoanDTO;
import com.library.library_management.exception.StudentNotFoundException;
import com.library.library_management.exception.StudentServiceException;
import com.library.library_management.model.Student;
import com.library.library_management.service.services.StudentService;

import jakarta.validation.Valid;

@CrossOrigin(origins = "http://localhost:3000")
@RestController // Marks this class as a REST controller where each method returns a domain object instead of a view
@RequestMapping("/student") // Base path for all endpoints in this controller
public class StudentController {

    @Autowired
    private StudentService studentService; // Injects the StudentService to handle business logic

    /**
     * Adds a new student to the system.
     * @param student Student object from the request body (validated using @Valid)
     * @return ResponseEntity with creation status or error message
     */
    @PostMapping
    public ResponseEntity<String> addStudent(@Valid @RequestBody StudentDTO studentDTO) {
        try {
            String result = studentService.addStudent(studentDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(result);
        } catch (StudentServiceException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to add student: " + e.getMessage());
        }
    }

    /**
     * Retrieves all registered students in the system.
     * @return List of StudentDTOs or error message
     */
    @GetMapping
    public ResponseEntity<?> getAllStudents() {
        try {
            List<StudentDTO> students = studentService.getStudents();
            return ResponseEntity.ok(students);
        } catch (StudentNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (StudentServiceException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    /**
     * Retrieves a student based on their ID.
     * @param studentId The ID of the student to be fetched
     * @return Student object or appropriate error response
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable("id") long studentId) {
        try {
            StudentDTO student = studentService.getStudentById(studentId);
            return ResponseEntity.ok(student);
        } catch (StudentNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (StudentServiceException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
  
    @GetMapping("/{studentId}/loan")
    public ResponseEntity<StudentWithLoanDTO> getStudentWithLoans(@PathVariable long studentId) {
        StudentWithLoanDTO dto = studentService.getStudentWithLoans(studentId);
        return ResponseEntity.ok(dto);
    }

    /**
     * Deletes a student record based on ID.
     * @param studentId The ID of the student to be deleted
     * @return Status message of deletion or error
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable("id") long studentId) {
    	if (studentId == 0) {
            return ResponseEntity.badRequest().body("Invalid ID: must not be null");
        }
        try {
            String result = studentService.deleteStudentById(studentId);
            return ResponseEntity.ok(result);
        } catch (StudentNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (StudentServiceException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
    
    @GetMapping("/user")
    public ResponseEntity<?> loginStudent(@RequestParam String email, @RequestParam String password) {
        try {
            StudentDTO student = studentService.getStudentByEmailAndPassword(email, password);
            return new ResponseEntity<>(student, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>("Invalid email or password", HttpStatus.UNAUTHORIZED);
        }
    }


    /**
     * Updates the number of books a student currently has.
     * Useful for tracking book limits or penalties.
     * @param studentId The ID of the student
     * @param count The new count of books
     * @return Status message or error response
     */
    @PutMapping("/{id}")
    public ResponseEntity<String> updateBookCount(@PathVariable("id") long studentId,
                                                  @RequestParam int count) {
        try {
            String result = studentService.updateBookCount(studentId, count);
            return ResponseEntity.ok(result);
        } catch (StudentNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (StudentServiceException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
}





////for optional
//@GetMapping("/{id}")
//public ResponseEntity<?> getStudentById(@PathVariable long id) {
//  return studentService.getStudentById(id)
//          .map(student -> ResponseEntity.ok(student))
//          .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student not found with ID: " + id));
//}

//@GetMapping("/{id}")
//public ResponseEntity<?> getStudentById(@PathVariable long id) {
//  Optional<Student> studentOpt = studentService.getStudentById(id);
//
//  if (studentOpt.isPresent()) {
//      return ResponseEntity.ok(studentOpt.get());
//  } else {
//      return ResponseEntity.status(HttpStatus.NOT_FOUND)
//                           .body("Student not found with ID: " + id);
//  }
//}

//@GetMapping("/{id}")
//public ResponseEntity<?> getStudentById(@PathVariable long id) {
//  Student student = studentService.getStudentById(id).orElse(null);
//
//  if (student != null) {
//      return ResponseEntity.ok(student);
//  } else {
//      return ResponseEntity.status(HttpStatus.NOT_FOUND)
//                           .body("Student not found with ID: " + id);
//  }
//}
