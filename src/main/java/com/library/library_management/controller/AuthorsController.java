//package com.library.library_management.controller;
//
//import com.library.library_management.model.Author;
//import com.library.library_management.service.services.AuthorService;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.time.LocalDate;
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/authors")
//public class AuthorsController {
//
//    @Autowired
//    private AuthorService authorService;
//
//    @PostMapping("/add")
//    public ResponseEntity<String> addAuthor(@RequestParam String name,
//                                            @RequestParam LocalDate birthdate,
//                                            @RequestParam String nationality) {
//        Boolean added = authorService.addAuthor(name, birthdate, nationality);
//        return added ? ResponseEntity.ok("Author added.")
//                     : ResponseEntity.badRequest().body("Author already exists.");
//    }
//
//    @PutMapping("/update/{id}")
//    public ResponseEntity<String> updateAuthor(@PathVariable Long id,
//                                               @RequestParam String name,
//                                               @RequestParam LocalDate birthdate,
//                                               @RequestParam String nationality) {
//        boolean updated = authorService.updateAuthorById(id, name, birthdate, nationality);
//        return updated ? ResponseEntity.ok("Author updated.")
//                       : ResponseEntity.badRequest().body("Author not found.");
//    }
//
//    @DeleteMapping("/delete/{id}")
//    public ResponseEntity<String> deleteAuthor(@PathVariable Long id) {
//        boolean deleted = authorService.deleteAuthorById(id);
//        return deleted ? ResponseEntity.ok("Author deleted.")
//                       : ResponseEntity.badRequest().body("Author not found.");
//    }
//
//    @GetMapping("/all")
//    public ResponseEntity<List<Author>> getAllAuthors() {
//        return ResponseEntity.ok(authorService.getAllAuthors());
//    }
//
//    @GetMapping("/id-by-name")
//    public ResponseEntity<Long> getAuthorIdByName(@RequestParam String name) {
//        Long id = authorService.getAuthorIdByName(name);
//        return id != null ? ResponseEntity.ok(id) : ResponseEntity.notFound().build();
//    }
//
//    @GetMapping("/name-by-id/{id}")
//    public ResponseEntity<String> getAuthorNameById(@PathVariable int id) {
//        String name = authorService.getAuthorNameById(id);
//        return name != null ? ResponseEntity.ok(name) : ResponseEntity.notFound().build();
//    }
//
//    @GetMapping("/exists")
//    public ResponseEntity<Boolean> isAuthorAvailable(@RequestParam String name) {
//        return ResponseEntity.ok(authorService.isAuthorByNameAvailable(name));
//    }
//}
//
//
//
