package com.library.library_management.exception;

public class StudentServiceException extends RuntimeException {
    private static final long serialVersionUID = 19L;

	public StudentServiceException(String message, Throwable cause) {
        super(message, cause);
    }
}


//@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)