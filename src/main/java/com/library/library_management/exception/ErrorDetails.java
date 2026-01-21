package com.library.library_management.exception;

import java.time.LocalDateTime;

public class ErrorDetails {
    private LocalDateTime timestamp;
    private int status;
    private String error;
    private String message;
    private String path;

    public ErrorDetails(LocalDateTime timestamp, int status, String error, String message, String path) {
        this.timestamp = timestamp;
        this.status = status;
        this.error = error;
        this.message = message;
        this.path = path;
    }

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getPath() {
		return path;
	}

	public void setPath(String path) {
		this.path = path;
	}
}











//package com.library.library_management.exception;
//
//import java.util.Date;
//
//public class ErrorDetails {
//    private Date timestamp;
//    private String message;
//    private String details;
//
//    public ErrorDetails(Date timestamp, String message, String details) {
//        this.timestamp = timestamp;
//        this.message = message;
//        this.details = details;
//    }
//
//    // Getters and setters
//    public Date getTimestamp() { return timestamp; }
//    public String getMessage() { return message; }
//    public String getDetails() { return details; }
//
//    public void setTimestamp(Date timestamp) { this.timestamp = timestamp; }
//    public void setMessage(String message) { this.message = message; }
//    public void setDetails(String details) { this.details = details; }
//}
//
