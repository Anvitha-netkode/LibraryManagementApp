package com.library.library_management.model;

import jakarta.validation.constraints.Email;

public class AuthRequest {
    private String userName;
    @Email
    private String userEmail;
    private String userPassword;
    private String role;
    
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	
	public String getUserEmail() {
		return userEmail;
	}
	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}
	public String getUserPassword() {
		return userPassword;
	}
	public void setUserPassword(String userPassword) { 
		this.userPassword = userPassword;
	}
	
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public AuthRequest(String userName,String userEmail, String userPassword,String role) {
		super();
		this.userName = userName;
		this.userEmail = userEmail;
		this.userPassword = userPassword;
		this.role = role;
	}
	@Override
	public String toString() {
		return "AuthRequest [username=" + userName + ",userEmail=" + userEmail + ", userPassword=" + userPassword + "]";
	}
}
