package com.library.library_management.model;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "author")
public class Author{
	 
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long authorId;
	
	@NotBlank(message = "Author name must not be blank")
	@Size(min = 2, max = 50, message = "Author name must be between 2 and 50 characters")
	@Column(unique = true,nullable = false)
    private  String authorName;
	
	@JsonFormat(pattern = "yyyy-MM-dd")
	@Column(name = "author_dob")
    private  LocalDate  authorDOB;
    
	@Column(name = "author_nationality")
    private  String authorNationality;
	
	@Column(name = "author_biography", columnDefinition = "TEXT")
	private String authorBiography;
    
	@JsonIgnore
    @ManyToMany(mappedBy = "authors", cascade = { CascadeType.MERGE, CascadeType.PERSIST })
    private Set<Book> books = new HashSet<>();
    
    public Author() {}
    
    public Author(String authorName, LocalDate authorDOB, String authorNationality, String authorBiography) {
        this.authorName = authorName;
        this.authorDOB = authorDOB;
        this.authorNationality = authorNationality;
        this.authorBiography = authorBiography;
    }


    public String getAuthorBiography() {
		return authorBiography;
	}

	public void setAuthorBiography(String authorBiography) {
		this.authorBiography = authorBiography;
	}

	public Long getAuthorId() {
		return authorId;
	}

	public String getAuthorName() {
		return authorName;
	}

	public void setAuthorName(String authorName) {
		this.authorName = authorName;
	}

	public LocalDate getAuthorDOB() {
		return authorDOB;
	}

	public void setAuthorDOB(LocalDate authorDOB) {
		this.authorDOB = authorDOB;
	}

	public String getAuthorNationality() {
		return authorNationality;
	}

	public void setAuthorNationality(String authorNationality) {
		this.authorNationality = authorNationality;
	}
	
	public Set<Book> getBooks() { 
		return books; 
	}
    public void setBooks(Set<Book> books) { 
    	this.books = books; 
    }
    

	@Override
	public String toString() {
		return authorName + " (" + authorNationality + ")";
	}
}
