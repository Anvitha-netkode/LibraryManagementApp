package com.library.library_management.controller;

import java.util.HashMap;
import java.util.Map;

//import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

import com.library.library_management.dto.CategoryDTO;
import com.library.library_management.model.Category;
import com.library.library_management.service.services.CategoryService;

import jakarta.validation.Valid;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/category") // Base path for all category-related endpoints
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    /**
     * Adds a new category.
     * Handles case where the category already exists.
     */
//    @PostMapping
//    public ResponseEntity<String> addCategory(@RequestBody Category category) {
//        try {
//            return ResponseEntity.ok(categoryService.addCategory(category));
//        } catch (CategoryAlreadyExistsException e) {
//            // Handle duplicate category exception
//            return ResponseEntity
//                    .status(HttpStatus.BAD_REQUEST)
//                    .body("Category not added.\nReason: " + e.getMessage());
//        } catch (Exception e) {
//            // Handle any other internal errors
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body("An unexpected error occurred. Reason: " + e.getMessage());
//        }
//    }
    
    @PostMapping
    public ResponseEntity<Map<String, String>> addCategory(@Valid @RequestBody Category category) {
        try {
            String response = categoryService.addCategory(category);
            Map<String, String> result = new HashMap<>();
            result.put("message", response);
            return ResponseEntity.status(HttpStatus.CREATED).body(result);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Failed to add category: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }


    /**
     * Updates a category by ID and new name.
     */
 // update only necessary ones by path variable and request body but here by request param
    @PutMapping("/{id}")
    public String updateCategory(@PathVariable long id, @RequestParam String name) {
        String categoryName = categoryService.updateCategory(id, name);
        if (categoryName == null)
            return "Category not updated";
        else
            return "Category '" + name + "' updated ";
    }

    /**
     * Deletes a category by name.
     */
    @DeleteMapping("/by-name/{name}")
    public ResponseEntity<Map<String, String>> deleteCategoryByCategoryName(@PathVariable String name) {
        try {
            String response=categoryService.deleteCategoryByCategoryName(name);
            Map<String, String> result = new HashMap<>();
            result.put("message", response);
            return ResponseEntity.status(HttpStatus.CREATED).body(result);
        } catch (RuntimeException e) {
        	Map<String, String> error = new HashMap<>();
            error.put("message", "Category not deleted: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    /**
     * Deletes a category by ID.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCategoryById(@PathVariable long id) {
        try {
            categoryService.deleteCategoryById(id);
            return ResponseEntity.ok("Category with id " + id + " deleted successfully.");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Category not deleted.\nReason: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("An unexpected error occurred. Reason: " + e.getMessage());
        }
    }

    /**
     * Retrieves all categories.
     */
    @GetMapping
    //change response type as single type is there any way other than global error handling 
    public ResponseEntity<?> getAllCategories() {
        try {
            return ResponseEntity.ok(categoryService.getAllCategories());
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("No categories available.\nReason: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("An unexpected error occurred. Reason: " + e.getMessage());
        }
    }

    /**
     * Retrieves a category DTO by name.
     */
    @GetMapping("/by-name/{name}")
    //check response type once as it is dto not string
    public ResponseEntity<?> getCategoryByCategoryName(@PathVariable String name) {
        try {
            CategoryDTO received = categoryService.getCategoryByCategoryName(name);
            return ResponseEntity.ok(received);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Category not received. Reason: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("An unexpected error occurred. Reason: " + e.getMessage());
        }
    }

    /**
     * Checks if a category exists by name.
     */
    @GetMapping("/exists")
    public boolean isCategoryAvailableByCategoryName(@RequestParam String name) {
        return categoryService.isCategoryAvailableByCategoryName(name);
    }

    /**
     * Retrieves a category ID by name.
     */
    @GetMapping("/id")
    public long getCategoryIdByCategoryName(@RequestParam String name) {
        return categoryService.getCategoryIdByCategoryName(name);
    }
}





//@PostMapping("/add")
//public ResponseEntity<?> addCategory(@RequestBody Category category) {
//    try {
//        CategoryDTO addedCategory = categoryService.addCategory(category);
//        return ResponseEntity.ok("Category added successfully: " + addedCategory.getCategoryName());
//    } catch (RuntimeException e) {
//        return ResponseEntity
//                .status(HttpStatus.BAD_REQUEST)
//                .body("Category not added.\nReason: " + e.getMessage());
//    }
//}


//@PutMapping("/{id}")
//public Category updateCategory(@PathVariable long id, @RequestParam String name) {
//    return categoryService.updateCategory(id, name);
//}