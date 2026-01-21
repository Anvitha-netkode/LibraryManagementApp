package com.library.library_management.dto;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.validation.constraints.*;

public class BookDTO {
    private long bookId;
    
    @Positive(message = "Author ID must be positive")
    @NotNull(message = "Author ID is required")
    private long authorId;
    
    @Positive(message = "Category ID must be positive")
    @NotNull(message = "Category ID is required")
    private long categoryId;
    
    @NotBlank(message = "Book name must not be blank")
    @Size(min = 2, max = 100, message = "Book name must be between 2 and 100 characters")
    private String bookTitle;
    
//    @NotNull(message = "Published year is required")
    @PastOrPresent(message = "Published year must be in the past or present")
    @Column(name = "published_year")
    private LocalDate publishedYear;

    
    @Min(value = 1, message = "Number of copies must be at least 1")
    private int bookCopies;
    
//    @NotBlank(message = "Category name must not be blank")
    private String categoryName;
    
//    @NotBlank(message = "Author name must not be blank")
    private List<String> authorNames;
    
//    @NotBlank(message = "ISBN must not be blank")
    @Pattern(regexp = "^ISBN-\\d{10,13}$", message = "ISBN must start with 'ISBN-' followed by 10 to 13 digits")
    private String isbn;
    

    @NotBlank(message = "Image link is required")
    @Pattern(regexp = "^(http|https)://.*$", message = "Image URL must be a valid URL")
    private String imageUrl;
    
    public BookDTO(long authorId, long categoryId, String bookTitle, LocalDate publishedYear, int bookCopies, String isbn, String imageUrl) {
        this.authorId = authorId;
        this.categoryId = categoryId;
        this.bookTitle = bookTitle;
        this.publishedYear = publishedYear;
        this.bookCopies = bookCopies;
        this.isbn = isbn;
        this.imageUrl = imageUrl;
    }
    
    public BookDTO() {}
    
	public long getBookId() {
		return bookId;
	}

	public void setBookId(long bookId) {
		this.bookId = bookId;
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

	public String getCategoryName() {
		return categoryName;
	}

	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}

	public List<String> getAuthorNames() {
		return authorNames;
	}

	public void setAuthorNames(List<String> authorNames) {
		this.authorNames = authorNames;
	}

	public long getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(long categoryId) {
		this.categoryId = categoryId;
	}

	public long getAuthorId() {
		return authorId;
	}

	public void setAuthorId(long authorId) {
		this.authorId = authorId;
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
		return "BookDTO [bookId=" + bookId + ", bookTitle=" + bookTitle + ", publishedYear=" + publishedYear
				+ ", bookCopies=" + bookCopies + ", categoryName=" + categoryName + ", authorNames=" + authorNames
				+ "]";
	}
}


//difference between using set and equals inside constructor
//Instead of using multiple constructors try to use single constructor or try to reduce usage of dto's for posting data,reduce using dto's like seperate dto for response

//why constructor overloading not applicable for dto
//why response is considering authorId,categoryId though not mentioned in values of constructor or to string when not using bookDTO


//public BookDTO(long bookId, String bookTitle, String publishedYear, int bookCopies,
//String categoryName, List<String> authorNames) {
//this.bookId = bookId;
//this.bookTitle = bookTitle;
//this.publishedYear = publishedYear;
//this.bookCopies = bookCopies;
//this.categoryName = categoryName;
//this.authorNames = authorNames;
//}
