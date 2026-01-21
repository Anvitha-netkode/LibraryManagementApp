package com.library.library_management.dto;

public class CategoryDTO {
    private long categoryId;
    private String categoryName;
    private String categoryDescription;

    public CategoryDTO() {}

    public CategoryDTO(long categoryId, String categoryName, String categoryDescription) {
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.categoryDescription = categoryDescription;
    }

    public long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(long categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getCategoryDescription() {
        return categoryDescription;
    }

    public void setCategoryDescription(String categoryDescription) {
        this.categoryDescription = categoryDescription;
    }

	@Override
	public String toString() {
		return "[categoryId = " + categoryId + ", categoryName = " + categoryName + ", categoryDescription = "
				+ categoryDescription + "]";
	}
    
    
}
