package com.library.library_management.exception;

public class CategoryNotFoundException extends RuntimeException {
	
	private static final long serialVersionUID = 2L;

	public CategoryNotFoundException(String message) {
        super(message);
    }
}

