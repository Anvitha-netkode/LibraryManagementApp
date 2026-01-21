package com.library.library_management.exception;

public class LoanNotFoundException extends RuntimeException {
    
	private static final long serialVersionUID = 8L;

	public LoanNotFoundException(String message) {
        super(message);
    }
}
