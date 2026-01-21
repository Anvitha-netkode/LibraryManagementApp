package com.library.library_management.service.services;

import java.util.List;

import com.library.library_management.dto.CategoryDTO;
import com.library.library_management.model.Category;

public interface CategoryService {
//  public boolean addCategory(String name, String description)
    public String addCategory(Category category);
    
//    Category updateCategory(long id, String newName);
    public String updateCategory(long id, String newName);
    
//    public boolean deleteCategoryById(long id);
    public String deleteCategoryById(long id);
    
//    boolean deleteCategoryByCategoryName(String name);
    public String deleteCategoryByCategoryName(String name);
    
    public List<CategoryDTO> getAllCategories();
    public CategoryDTO getCategoryByCategoryName(String name);
    
//    public Category isCategoryAvailableByCategoryName(String name);
    public boolean isCategoryAvailableByCategoryName(String name);
    
    public Long getCategoryIdByCategoryName(String name);

	
}


