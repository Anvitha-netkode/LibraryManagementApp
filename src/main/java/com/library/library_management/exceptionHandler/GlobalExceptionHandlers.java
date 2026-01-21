//package com.library.library_management.exceptionHandler;
//
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
////import org.springframework.web.bind.annotation.ControllerAdvice;
//import org.springframework.web.bind.annotation.ExceptionHandler;
//
//import com.library.library_management.error_response.LoanErrorResponse;
//import com.library.library_management.exception.AuthorNotFoundException;
//import com.library.library_management.exception.BookNotFoundException;
//import com.library.library_management.exception.CategoryAlreadyExistsException;
//import com.library.library_management.exception.CategoryNotFoundException;
//import com.library.library_management.exception.LoanNotFoundException;
//
//import java.time.LocalDateTime;
//import java.util.HashMap;
//import java.util.Map;
//
//import org.springframework.web.bind.annotation.*;
//
////@ControllerAdvice
//@RestControllerAdvice
//public class GlobalExceptionHandler {
//
//    @ExceptionHandler(CategoryNotFoundException.class)
//    public ResponseEntity<String> handleCategoryNotFound(CategoryNotFoundException ex) {
//        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
//    }
//
//    @ExceptionHandler(CategoryAlreadyExistsException.class)
//    public ResponseEntity<String> handleCategoryAlreadyExists(CategoryAlreadyExistsException ex) {
//        return new ResponseEntity<>(ex.getMessage(), HttpStatus.CONFLICT);
//    }
//    
//    @ExceptionHandler(BookNotFoundException.class)
//    public ResponseEntity<Object> handleBookNotFound(BookNotFoundException ex) {
//        return buildErrorResponse(HttpStatus.NOT_FOUND, ex.getMessage());
//    }
//
//    @ExceptionHandler(AuthorNotFoundException.class)
//    public ResponseEntity<Object> handleAuthorNotFound(AuthorNotFoundException ex) {
//        return buildErrorResponse(HttpStatus.NOT_FOUND, ex.getMessage());
//    }
//
//    @ExceptionHandler(Exception.class)
//    public ResponseEntity<Object> handleGenericException(Exception ex) {
//        return buildErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR, "Something went wrong: " + ex.getMessage());
//    }
//
//    private ResponseEntity<Object> buildErrorResponse(HttpStatus status, String message) {
//        Map<String, Object> body = new HashMap<>();
//        body.put("timestamp", LocalDateTime.now());
//        body.put("status", status.value());
//        body.put("error", status.getReasonPhrase());
//        body.put("message", message);
//
//        return new ResponseEntity<>(body, status);
//    }
//    
//    @ExceptionHandler(LoanNotFoundException.class)
//    public ResponseEntity<LoanErrorResponse> handleLoanNotFoundException(LoanNotFoundException ex) {
//        LoanErrorResponse error = new LoanErrorResponse(
//            HttpStatus.NOT_FOUND.value(),
//            ex.getMessage(),
//            LocalDateTime.now()
//        );
//        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
//    }
//
////    @ExceptionHandler(Exception.class)
////    public ResponseEntity<LoanErrorResponse> handleOtherExceptions(Exception ex) {
////        LoanErrorResponse error = new LoanErrorResponse(
////            HttpStatus.INTERNAL_SERVER_ERROR.value(),
////            "Unexpected error occurred: " + ex.getMessage(),
////            LocalDateTime.now()
////        );
////        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
////    }
//}
//    
////    
// // Optional: Catch-all for other runtime exceptions
////    @ExceptionHandler(RuntimeException.class)
////    public ResponseEntity<Map<String, Object>> handleGenericRuntimeException(RuntimeException ex) {
////        Map<String, Object> response = new HashMap<>();
////        response.put("error", "Internal Server Error");
////        response.put("message", ex.getMessage());
////        response.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
////        response.put("timestamp", LocalDateTime.now());
////        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
////    }
//    
////    @ExceptionHandler(AuthorNotFoundException.class)
////    public ResponseEntity<Map<String, Object>> handleAuthorNotFoundException(AuthorNotFoundException ex) {
////        Map<String, Object> response = new HashMap<>();
////        response.put("error", "Author Not Found");
////        response.put("message", ex.getMessage());
////        response.put("status", HttpStatus.NOT_FOUND.value());
////        response.put("timestamp", LocalDateTime.now());
////        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
////    }
//
//
////
////@ControllerAdvice
////public class GlobalExceptionHandler {
////	
////	@ExceptionHandler(Exception.class)
////	public ResponseEntity<?> studentNotFoundExceptionHandler(Exception ex){
////		return new ResponseEntity<>("student not found",HttpStatus.NOT_FOUND);
////	}
////
////}
//
////@ExceptionHandler(Exception.class)
////public ResponseEntity<String> handleGeneral(Exception ex) {
////    return new ResponseEntity<>("An error occurred: " + ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
////}



