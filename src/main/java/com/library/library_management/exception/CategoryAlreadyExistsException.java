package com.library.library_management.exception;

public class CategoryAlreadyExistsException extends RuntimeException {
    /**
	 * 
	 */
	private static final long serialVersionUID = 3L;

	public CategoryAlreadyExistsException(String message) {
        super(message);
    }
}

