package com.library.library_management.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "category")
public class Category{
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long categoryId;
 
    @Column(nullable = false, unique = true)
    private String categoryName;
 
//    @Column(name = "categoryDescription")
    private String categoryDescription;
    
    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Book> books = new HashSet<>();
 
    public Category() {}
 
    public Category(String categoryName, String categoryDescription) {
        this.categoryName = categoryName;
        this.categoryDescription = categoryDescription;
    }
 
    public long getCategoryId() {
        return categoryId;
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
    
    public Set<Book> getBooks() { 
    	return books; 
    }
    
    public void setBooks(Set<Book> books) { 
    	this.books = books; 
    }
 
    @Override
    public String toString() {
        return categoryName + " - " + categoryDescription;
    }
}
 

