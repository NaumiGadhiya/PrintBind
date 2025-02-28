package com.printbind.service;

import com.printbind.model.CategoryDetails;
import com.printbind.payload.CreateCategoryPayload;

import java.util.List;

public interface CategoryDetailsService {

    CategoryDetails createCategory(CreateCategoryPayload categoryDetails);

    CategoryDetails getCategoryById(Long categoryId);

    List<CategoryDetails> getAllCategories();

    // CategoryDetails updateCategory(Long categoryId, CreateCategoryPayload categoryDetails);

    CategoryDetails updateCategory(Long categoryId, CategoryDetails category);

    void deleteCategory(Long categoryId);

    List<CategoryDetails> filteredCategory(String query);
}
