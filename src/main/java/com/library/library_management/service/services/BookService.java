package com.library.library_management.service.services;

import java.util.List;

import com.library.library_management.dto.BookDTO;
import com.library.library_management.dto.BookResponseDTO;

public interface BookService {

	public String addBook(BookDTO book);
	
	public String deleteBook(long bookId);
	public String deleteBooksByCategoryId(long categoryId);
	
	public String updateBookCopies(long bookId, int newCopies);
	
	public boolean isBooksByCategoryIdAvailable(long categoryId);
	public boolean isBooksByAuthorIdAvailable(long authorId);
	public boolean isBookOnLoan(long bookId);
	
	public List<BookResponseDTO> getAllBooks();
	public List<BookResponseDTO> getAllBooksByBookTitle(String bookTitle);
	public List<BookResponseDTO> getBooksByCategoryId(long categoryId);
	public List<BookResponseDTO> getBooksByAuthorId(long authorId);
	public BookResponseDTO getBookById(long bookId);
	
	public int getAvailableBookCopies(long bookId);

	boolean isBookByNameAvailable(String name);

	String updateBook(long bookId, BookDTO bookDTO);

}
