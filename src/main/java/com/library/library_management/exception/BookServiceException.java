package com.library.library_management.exception;

public class BookServiceException extends RuntimeException {
    private static final long serialVersionUID = 22L;

	public BookServiceException(String message, Throwable cause) {
        super(message, cause);
    }
}
