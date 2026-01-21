package com.library.library_management.service.service_implementations;

	import com.library.library_management.dto.CategoryDTO;
import com.library.library_management.exception.CategoryAlreadyExistsException;
import com.library.library_management.exception.CategoryNotFoundException;
import com.library.library_management.model.Category;
	
	import com.library.library_management.repository.CategoryRepository;
	import com.library.library_management.service.services.CategoryService;

	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.stereotype.Service;

	import java.util.List;
	import java.util.Optional;

	// Marks this class as a service component in Spring's service layer
	@Service
	public class CategoryServiceImplementation implements CategoryService {

	    // Injects the CategoryRepository to interact with the database
	    @Autowired
	    private CategoryRepository categoryRepository;

	    /**
	     * Adds a new category if it doesn't already exist.
	     *
	     * @param category The Category entity to be added.
	     * @return A success message with the category name.
	     * @throws CategoryAlreadyExistsException if category name already exists.
	     */
	    @Override
	    public String addCategory(Category category) {
	        if (isCategoryAvailableByCategoryName(category.getCategoryName())) {
	            throw new CategoryAlreadyExistsException(
	                String.format("Category already exists with name: %s", category.getCategoryName())
	            );
	        }
	        categoryRepository.save(category);
	        return String.format("Category '%s' added successfully.", category.getCategoryName());
	    }

	    /**
	     * Updates the name of a category based on its ID.
	     *
	     * @param id   ID of the category to be updated.
	     * @param name New name of the category.
	     * @return The updated category name.
	     * @throws CategoryNotFoundException if category with given ID does not exist.
	     */
	    @Override
	    public String updateCategory(long id, String name) {
	        Category category = categoryRepository.findById(id)
	                .orElseThrow(() -> new CategoryNotFoundException(
	                    String.format("Category not found with id: %d", id)
	                ));
	        category.setCategoryName(name);
	        categoryRepository.save(category);
	        return name;
	    }

	    /**
	     * Deletes a category using its ID.
	     *
	     * @param id ID of the category to be deleted.
	     * @return A success message with the ID.
	     * @throws CategoryNotFoundException if the category doesn't exist.
	     */
	    @Override
	    public String deleteCategoryById(long id) {
	        if (!categoryRepository.existsById(id)) {
	            throw new CategoryNotFoundException(
	                String.format("Category doesn't exist with id: %d", id)
	            );
	        }
	        categoryRepository.deleteById(id);
	        return String.format("Category deleted with id: %d", id);
	    }

	    /**
	     * Deletes a category using its name.
	     *
	     * @param name Name of the category to be deleted.
	     * @return A success message with the name.
	     * @throws CategoryNotFoundException if the category with given name doesn't exist.
	     */
	    @Override
	    public String deleteCategoryByCategoryName(String name) {
	        Optional<Category> optional = categoryRepository.findByCategoryName(name);
	        if (optional.isEmpty()) {
	            throw new CategoryNotFoundException(
	                String.format("Category doesn't exist with name: %s", name)
	            );
	        }
	        categoryRepository.delete(optional.get());
	        return String.format("Category '%s' deleted successfully.", name);
	    }

	    /**
	     * Fetches all categories in the database.
	     *
	     * @return A list of CategoryDTOs.
	     * @throws CategoryNotFoundException if no categories are found.
	     */
	    @Override
	    public List<CategoryDTO> getAllCategories() {
	        List<CategoryDTO> categories = categoryRepository.findAll()
	                .stream()
	                .map(this::convertToDTO)
	                .toList();
	        if (categories.isEmpty()) {
	            throw new CategoryNotFoundException("No categories found in the database.");
	        }
	        return categories;
	    }

	    /**
	     * Fetches a category by its name.
	     *
	     * @param name Name of the category to fetch.
	     * @return The corresponding CategoryDTO.
	     * @throws CategoryNotFoundException if the category is not found.
	     */
	    @Override
	    public CategoryDTO getCategoryByCategoryName(String name) {
	        Category category = categoryRepository.findByCategoryName(name)
	                .orElseThrow(() -> new CategoryNotFoundException(
	                    String.format("Category not found with name: %s", name)
	                ));
	        return convertToDTO(category);
	    }

	    /**
	     * Checks whether a category exists by its name.
	     *
	     * @param name Name of the category.
	     * @return true if category exists, false otherwise.
	     */
	    @Override
	    public boolean isCategoryAvailableByCategoryName(String name) {
	        return categoryRepository.findByCategoryName(name).isPresent();
	    }

	    /**
	     * Retrieves the ID of a category based on its name.
	     *
	     * @param name Name of the category.
	     * @return Category ID if found.
	     * @throws CategoryNotFoundException if the category is not found.
	     */
	    @Override
	    public Long getCategoryIdByCategoryName(String name) {
	        return categoryRepository.findByCategoryName(name)
	                .map(Category::getCategoryId)
	                .orElseThrow(() -> new CategoryNotFoundException(
	                    String.format("Category doesn't exist with name: %s", name)
	                ));
	    }

	    /**
	     * Converts a Category entity into a CategoryDTO object.
	     *
	     * @param category The Category entity.
	     * @return A CategoryDTO object.
	     */
	    private CategoryDTO convertToDTO(Category category) {
	        return new CategoryDTO(
	                category.getCategoryId(),
	                category.getCategoryName(),
	                category.getCategoryDescription()
	        );
	    }

	}

	
	
	
	
	
	
	
	
	    
//	    public Long getCategoryIdByCategoryName(String name) {
//	    	Optional<Category> category = categoryRepository.findByCategoryName(name);
//	    	if (category.isPresent()) {
//	    		return category.get().getCategoryId();
//	        }else {
//	        	throw new RuntimeException("Category doesn't exist with name: " + name);
//	        }
//	    			
//	    }
	
	
//    public Category isCategoryAvailableByCategoryName(String name) {
//	Category category = categoryRepository.findByCategoryName(name)
//            .orElseThrow(() -> new RuntimeException("Category not found with name: " + name));
//	return category;
//}
	    
	
//	public CategoryDTO addCategory(Category category) {
//        if (isCategoryAvailableByCategoryName(category.getCategoryName())) {
//        	throw new RuntimeException("Category already exists with name: " + category.getCategoryName());
//        }
//        Category saved = categoryRepository.save(category);
//        return convertToDTO(saved);
//    }
	
	
