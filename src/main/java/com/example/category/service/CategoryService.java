package com.example.category.service;

import com.example.category.entity.Category;
import java.util.List;

public interface CategoryService {

    Category createCategory(Category category);
    Category updateCategory(Long id, Category category);
    Category getCategoryById(Long id);
    List<Category> getAllCategories();
    void deleteCategory(Long id);
}
