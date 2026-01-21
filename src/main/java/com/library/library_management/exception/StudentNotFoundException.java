package com.library.library_management.exception;

public class StudentNotFoundException extends RuntimeException {
   
	private static final long serialVersionUID = 7L;

	public StudentNotFoundException(String message) {
        super(message);
    }
}




//@ResponseStatus(HttpStatus.NOT_FOUND)