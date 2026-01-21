package com.library.library_management.dto;


import java.time.LocalDate;
import java.util.List;

public class BookResponseDTO {
	private long bookId;
	private String bookTitle;
	private LocalDate publishedYear;
	private int bookCopies;
	private String categoryName;
	private List<String> authorNames;
	private String isbn;
	private String imageUrl;

	public BookResponseDTO(long bookId, String bookTitle, LocalDate publishedYear, int bookCopies, String categoryName,
			List<String> authorNames, String isbn, String imageUrl) {
		this.bookId = bookId;
		this.bookTitle = bookTitle;
		this.publishedYear = publishedYear;
		this.bookCopies = bookCopies;
		this.categoryName = categoryName;
		this.authorNames = authorNames;
		this.isbn = isbn;
		this.imageUrl = imageUrl;
	}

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
		return "BookResponseDTO [bookId=" + bookId + ", bookTitle=" + bookTitle + ", publishedYear=" + publishedYear
				+ ", bookCopies=" + bookCopies + ", categoryName=" + categoryName + ", authorNames=" + authorNames
				+ "]";
	}
}
