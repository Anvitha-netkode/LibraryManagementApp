package com.library.library_management.service.service_implementations;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.library.library_management.dto.AuthorDTO;
import com.library.library_management.exception.AuthorNotFoundException;
import com.library.library_management.model.Author;
import com.library.library_management.repository.AuthorRepository;
import com.library.library_management.service.services.AuthorService;

//Marks this class as a Spring service for author-related business logic
@Service
public class AuthorServiceImplementation implements AuthorService {

	// Injects the AuthorRepository to perform CRUD operations on the Author entity
	@Autowired
	private AuthorRepository authorRepository;

	/**
	 * Adds a new author if the name does not already exist.
	 *
	 * @param name        The author's name.
	 * @param birthdate   The author's date of birth.
	 * @param nationality The author's nationality.
	 * @return Success message or duplicate author warning.
	 */
	@Override
	public String addAuthor(AuthorDTO authorDTO) {
		if (isAuthorByNameAvailable(authorDTO.getAuthorName())) {
			return String.format("Author already exists with name: %s", authorDTO.getAuthorName());
		}

		Author author = new Author(authorDTO.getAuthorName(), authorDTO.getBirthdate(),
				authorDTO.getAuthorNationality(), authorDTO.getAuthorBiography());

		authorRepository.save(author);
		return String.format("Author '%s' added successfully.", authorDTO.getAuthorName());
	}

	/**
	 * Updates an existing author's information based on ID. This method is not used
	 * in the controller layer currently.
	 *
	 * @param id          The author's ID.
	 * @param name        New name.
	 * @param birthdate   New date of birth.
	 * @param nationality New nationality.
	 * @return true if update was successful, false if author not found.
	 */
	public boolean updateAuthorById(long id, String name, LocalDate birthdate, String nationality) {
		Optional<Author> optional = authorRepository.findById(id);
		if (optional.isPresent()) {
			Author author = optional.get();
			author.setAuthorName(name);
			author.setAuthorDOB(birthdate);
			author.setAuthorNationality(nationality);
			authorRepository.save(author);
			return true;
		}
		return false;
	}

	/**
	 * Deletes an author by their ID.
	 *
	 * @param id The ID of the author to delete.
	 * @return Success message after deletion.
	 * @throws AuthorNotFoundException if author with given ID does not exist.
	 */
	@Override
	public String deleteAuthorById(long id) {
		if (!authorRepository.existsById(id)) {
			throw new AuthorNotFoundException(String.format("Author not found with id: %d", id));
		}
		authorRepository.deleteById(id);
		return String.format("Author with id %d deleted successfully.", id);
	}

	/**
	 * Retrieves all author names from the database.
	 *
	 * @return List of author names.
	 * @throws AuthorNotFoundException if no authors are found.
	 */
	@Override
	public List<AuthorDTO> getAllAuthors() {
		List<AuthorDTO> authors = authorRepository.findAll().stream().map(this::convertToDTO).toList();

		if (authors.isEmpty()) {
			throw new AuthorNotFoundException("No authors found.");
		}

		return authors;
	}

	/**
	 * Checks if an author with the given name already exists (case-insensitive).
	 *
	 * @param name The name to check.
	 * @return true if the author exists, false otherwise.
	 */
	@Override
	public boolean isAuthorByNameAvailable(String name) {
		return authorRepository.findByAuthorNameIgnoreCase(name.trim()).isPresent();
	}

	/**
	 * Retrieves the ID of an author based on their name.
	 *
	 * @param name The author's name.
	 * @return The author's ID.
	 * @throws AuthorNotFoundException if no author with the given name exists.
	 */
	@Override
	public long getAuthorIdByName(String name) {
		return authorRepository.findByAuthorNameIgnoreCase(name).map(Author::getAuthorId)
				.orElseThrow(() -> new AuthorNotFoundException(String.format("Author not found with name: %s", name)));
	}

	/**
	 * Retrieves the name of an author based on their ID.
	 *
	 * @param id The author's ID.
	 * @return The author's name.
	 * @throws AuthorNotFoundException if no author with the given ID exists.
	 */
	@Override
	public Optional<AuthorDTO> getAuthorById(long id) {
		return authorRepository.findById(id).map(this::convertToDTO);

	}

	@Override
	public Optional<AuthorDTO> getAuthorByName(String name) {
		Optional<Author> authorOpt = authorRepository.findByAuthorNameIgnoreCase(name);
		return authorOpt.map(this::convertToDTO);
	}

	@Override
	public AuthorDTO updateAuthor(Long id, AuthorDTO updatedAuthor) {
		Author author = authorRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Author not found with id: " + id));

		author.setAuthorName(updatedAuthor.getAuthorName());
		author.setAuthorDOB(updatedAuthor.getBirthdate());
		author.setAuthorNationality(updatedAuthor.getAuthorNationality());
		author.setAuthorBiography(updatedAuthor.getAuthorBiography());

		Author updated = authorRepository.save(author);
		return convertToDTO(updated);
	}

	private AuthorDTO convertToDTO(Author author) {
		return new AuthorDTO(author.getAuthorId(), author.getAuthorName(), author.getAuthorDOB(),
				author.getAuthorNationality(), author.getAuthorBiography());
	}

}

//Date dob;
//try {
//    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
//    sdf.setLenient(false); // strict parsing
//    dob = sdf.parse(authorDTO.getBirthdate());
//} catch (ParseException e) {
//    throw new IllegalArgumentException("Invalid date format. Please use DD/MM/YYYY.");
//}

//@Override
//public List<String> getAllAuthors() {
//    List<String> authors = authorRepository.findAll()
//        .stream()
//        .map(Author::getAuthorName)
//        .toList();
//
//    if (authors.isEmpty()) {
//        throw new AuthorNotFoundException("No authors found in the database.");
//    }
//
//    return authors;
//}

//@Override
//public void addAuthor(String name, Date birthdate, String nationality) {
//	// TODO Auto-generated method stub
//	
//}

//public String getAuthorNameById(long id) {
//    return authorRepository.findById(id)
//            .map(Author::getAuthorName)
//            .orElse(null);
//}
