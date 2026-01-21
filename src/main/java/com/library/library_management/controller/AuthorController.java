// Controller class responsible for handling HTTP requests related to Author operations
package com.library.library_management.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
//import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.library.library_management.dto.AuthorDTO;
//import com.library.library_management.dto.AuthorDTO;
import com.library.library_management.service.services.AuthorService;

import jakarta.validation.Valid;

// Marks this class as a REST controller where each method returns a domain object instead of a view
@RestController

// Base URL for all end points in this controller
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/author")
@Validated
public class AuthorController {

	// Injects the AuthorService to handle business logic
	@Autowired
	private AuthorService authorService;

	/**
	 * GET /authors Returns a list of all author names in the system.
	 *
	 * @return List of author names
	 */
	@GetMapping
	public List<AuthorDTO> getAllAuthors() {
		return authorService.getAllAuthors();
	}

	/**
	 * POST /authors Adds a new author with the given details.
	 *
	 * @param name        Author's name
	 * @param birthdate   Author's birthdate (format: yyyy-MM-dd)
	 * @param nationality Author's nationality
	 * @return Response message indicating success or duplicate
	 */
	@PostMapping
	public String addAuthor(@Valid @RequestBody AuthorDTO authorDTO) {
		return authorService.addAuthor(authorDTO);
	}

	/**
	 * DELETE /authors/{id} Deletes an author by their ID.
	 *
	 * @param id Author ID
	 * @return Success message after deletion
	 */
	@DeleteMapping("/{id}")
	public String deleteAuthorById(@PathVariable long id) {
		return authorService.deleteAuthorById(id);
	}

	/**
	 * GET /authors/exists/{name} Checks if an author with the specified name
	 * exists.
	 *
	 * @param name Author name
	 * @return true if author exists, false otherwise
	 */
	@GetMapping("/check")
	public boolean isAuthorByNameAvailable(@RequestParam String name) {
		return authorService.isAuthorByNameAvailable(name);
	}

	/**
	 * GET /authors/getName/{id} Retrieves an author's name based on their ID.
	 *
	 * @param id Author ID
	 * @return Author name
	 */
	@GetMapping("/{id}")
	public ResponseEntity<AuthorDTO> getAuthorById(@PathVariable long id) {
		Optional<AuthorDTO> authorOpt = authorService.getAuthorById(id);
		return authorOpt.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	/**
	 * GET /authors/getId?name=XYZ Retrieves an author's ID based on their name.
	 *
	 * @param name Author name
	 * @return Author ID
	 */
	@GetMapping("/lookup")
	public long getAuthorIdByName(@RequestParam String name) {
		return authorService.getAuthorIdByName(name);
	}

	@GetMapping("/search")
	public ResponseEntity<AuthorDTO> getAuthorByName(@RequestParam String name) {
		Optional<AuthorDTO> authorOpt = authorService.getAuthorByName(name);
		return authorOpt.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@PutMapping("/{id}")
	public ResponseEntity<AuthorDTO> updateAuthor(@PathVariable Long id, @RequestBody AuthorDTO authorDTO) {
		AuthorDTO updated = authorService.updateAuthor(id, authorDTO);
		return ResponseEntity.ok(updated);
	}

}

// @DateFormat valid