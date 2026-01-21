package com.library.library_management.service.services;

import java.util.List;
import java.util.Optional;

import com.library.library_management.dto.AuthorDTO;

public interface AuthorService {
	
	public List<AuthorDTO> getAllAuthors();
	
	public boolean isAuthorByNameAvailable(String name);
	
	public String addAuthor(AuthorDTO authorDTO);

	public String deleteAuthorById(long id);
	
	Optional<AuthorDTO> getAuthorById(long id);

	public long getAuthorIdByName(String name);
	
	Optional<AuthorDTO> getAuthorByName(String name);
	AuthorDTO updateAuthor(Long id, AuthorDTO updatedAuthor);


}
