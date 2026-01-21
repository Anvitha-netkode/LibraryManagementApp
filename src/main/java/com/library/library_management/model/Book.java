package com.library.library_management.model;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
//import jakarta.validation.constraints.Pattern;
//import jakarta.validation.constraints.Email;
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.Pattern;
//import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Size;

//@NotBlank(message="should not be null")
//@Size(min=2,max=20,message="")
//@Email

//year format,validations for all properties 
//relations in mysql and spring data jpa
//foreign keys for category,author


@Entity
@Table(name = "book")
public class Book {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private long bookId;
	
	@NotBlank(message = "Book title must not be blank")
	@Size(min = 2, max = 100, message = "Book title must be between 2 and 100 characters")
	@Column(unique = true,nullable = false)
    private String bookTitle;

//	@NotBlank(message = "Author name must not be blank")
//	@Size(min = 2, max = 50, message = "Author name must be between 2 and 50 characters")
	
//	@NotNull(message = "Published year is required")
	@PastOrPresent(message = "Published year must be in the past or present")
	@Column(name = "published_year")
	private LocalDate publishedYear;

    
	@Min(value = 0, message = "Book copies cannot be negative")
    private int bookCopies;
    
//    @ManyToOne(fetch = FetchType.EAGER)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @ManyToMany
    @JoinTable(
        name = "book_author",
        joinColumns = @JoinColumn(name = "book_id"),
        inverseJoinColumns = @JoinColumn(name = "author_id")
    )
    private Set<Author> authors = new HashSet<>();
    
    @Column(unique = true, nullable = false)
    @NotBlank(message = "ISBN must not be blank")
    @Pattern(regexp = "^ISBN-\\d{10,13}$", message = "ISBN must start with 'ISBN-' followed by 10 to 13 digits")
    private String isbn;

    @Column(name = "image_url",nullable = false)
    private String imageUrl;

    
    public Book() {};
    
    public Book(Category category, String bookTitle, LocalDate publishedYear, int bookCopies) {
        this.category = category;
        this.bookTitle = bookTitle;
        this.publishedYear = publishedYear;
        this.bookCopies = bookCopies;
    }

    public long getBookId() {
		return bookId;
	}

	public String getBookTitle() {
		return bookTitle;
	}

	public void setBookTitle(String bookTitle) {
		this.bookTitle = bookTitle;
	}

	public LocalDate getPublishedYear() {
		return publishedYear;
	}

	public void setPublishedYear(LocalDate publishedYear) {
		this.publishedYear = publishedYear;
	}

	public int getBookCopies() {
		return bookCopies;
	}

	public void setBookCopies(int bookCopies) {
		this.bookCopies = bookCopies;
	}
    
    public void borrowCopy(){ 
    	bookCopies--;
    }

    public void returnCopy() {
    	bookCopies++;
    }

	public Set<Author> getAuthors() {
		return authors;
	}

	public void setAuthors(Set<Author> authors) {
		this.authors = authors;
	}

	public Category getCategory() {
		return category;
	}

	public void setCategory(Category category) {
		this.category = category;
	}

	public String getIsbn() {
	    return isbn;
	}

	public void setIsbn(String isbn) {
	    this.isbn = isbn;
	}

	public String getImageUrl() {
	    return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
	    this.imageUrl = imageUrl;
	}
	
	@Override
    public String toString() {
        return bookId + ": " + bookTitle + " (" + publishedYear + ") " + ", Copies: " + bookCopies;
    }
}
