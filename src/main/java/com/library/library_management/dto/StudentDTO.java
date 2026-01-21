package com.library.library_management.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class StudentDTO {
	
    private long studentId;
	
	@NotNull(message = "Name cannot be null")
	@Size(min = 2, max = 30)
    private String studentName;
	
//	@Min(value = 1000000000L, message = "Contact number must be at least 10 digits")
    private long contactNumber;
	
	@NotNull(message="Email cannot be null")
	@Email(message = "Invalid email format")
    private String email;
	
	@NotNull(message="password cannot be null")
	@Size(min = 7, max = 30)
    private String password;
	
    private String address;
    
    @Column( columnDefinition = "int default 0")
    private int booksCount;

    public StudentDTO( String studentName, long contactNumber, String email,String password, String address, int bookCount) {
//        this.studentId = studentId;
        this.studentName = studentName;
        this.contactNumber = contactNumber;
        this.email = email;
        this.password = password;
        this.address = address;
        this.booksCount = bookCount;
    }

    public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
    
    public long getContactNumber() {
		return contactNumber;
	}

	public void setContactNumber(long contactNumber) {
		this.contactNumber = contactNumber;
	}

	public StudentDTO() {}

	public long getStudentId() {
		return studentId;
	}

	public void setStudentId(long studentId) {
		this.studentId = studentId;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getbooksCount() {
		return booksCount;
	}

	public void setbooksCount(int booksCount) {
		this.booksCount = booksCount;
	}
	
	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}


	@Override
    public String toString() {
        return "StudentDTO [studentId=" + studentId + ", studentName=" + studentName +
                ", contactNumber=" + contactNumber + ", email=" + email + ", password=" + password +
                ", address=" + address + ", booksCount=" + booksCount + "]";
    }
}
