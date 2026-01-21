package com.library.library_management.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
//import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "student")
public class Student {
	@Id
	@Column(name = "student_id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
//	@NotNull(message = "Student id should not be null")
    private long studentId;
	
	@NotNull(message = "Name cannot be null")
	@Size(min = 2, max = 30)
//	@Column(name = "studentName")
    private String studentName;
	
//	@Min(value = 1000000000L, message = "Contact number must be at least 10 digits")
	private long contactNumber;
	
	@NotNull(message="Email cannot be null")
	@Email(message = "Invalid email format")
	private String email;
	
	@NotNull(message="password cannot be null")
	@Size(min = 7, max = 30)
	private String password;
	
//	@Column(name = "address")
	private String address;
	
	@Column( columnDefinition = "int default 0")
    private int booksCount;
	
	public Student() {}

    public Student(  String studentName, long contactNumber, String email,String password, String address, int bookCount) {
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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getBooksCount() {
		return booksCount;
	}

	public void setBooksCount(int booksCount) {
		this.booksCount = booksCount;
	}

	 public long getStudentId() { 
		 return studentId;
	 }
	 
	public void setStudentId(long studentId) {
		this.studentId = studentId;
	}
	
	public long getContactNumber() { 
		return contactNumber; 
	}

	public void setContactNumber(long contactNumber) {
		this.contactNumber = contactNumber;
	}

	public String getStudentName() { 
		return studentName; 
	}
	 
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	
	 public String getAddress() { 
		 return address; 
	 }

	public void setAddress(String address) {
		this.address = address;
	}

	//methods by student where to implement
	public void borrowBook() {
    	booksCount++;
    }

    public void returnBook() {
    	booksCount--;
    }

    @Override
    public String toString() {
        return "Student{id='" + studentId +"', name ='" + studentName + "', phone ='" + contactNumber + "', email ='" + email + "', address ='" + address + "'}";
    }
}
