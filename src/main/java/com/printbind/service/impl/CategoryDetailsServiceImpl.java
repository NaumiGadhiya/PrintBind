package com.printbind.service.impl;

import com.printbind.model.CategoryDetails;
import com.printbind.payload.CreateCategoryPayload;
import com.printbind.repository.CategoryDetailsRepository;
import com.printbind.service.CategoryDetailsService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Slf4j
public class CategoryDetailsServiceImpl implements CategoryDetailsService {

    private static final Logger log = LoggerFactory.getLogger(CategoryDetailsServiceImpl.class);
    private final CategoryDetailsRepository categoryDetailsRepository;

    public CategoryDetailsServiceImpl(CategoryDetailsRepository categoryDetailsRepository) {
        this.categoryDetailsRepository = categoryDetailsRepository;
    }

    @Override
    public CategoryDetails createCategory(CreateCategoryPayload createCategoryPayload) {
        CategoryDetails categoryDetails = new CategoryDetails();
        BeanUtils.copyProperties(createCategoryPayload, categoryDetails);
        categoryDetails.setCategoryName(createCategoryPayload.getCategoryName());
        categoryDetails.setImage(createCategoryPayload.getImage()); // Store the image as a BLOB

        //dummy for now
        categoryDetails.setCreatedDate(LocalDateTime.now());
        categoryDetails.setItemCount(0);
        categoryDetails.setUpdatedDate(LocalDateTime.now());
        return categoryDetailsRepository.save(categoryDetails);
    }

    @Override
    public CategoryDetails getCategoryById(Long categoryId) {
        return categoryDetailsRepository.findById(categoryId)
                .orElseThrow(() -> new NoSuchElementException("Category with id " + categoryId + " not found"));
    }

    @Override
    public List<CategoryDetails> getAllCategories() {
        return categoryDetailsRepository.findAll();
    }

    @Override
    public CategoryDetails updateCategory(Long categoryId, CategoryDetails category) {
      
        BeanUtils.copyProperties(category, "categoryId");

        return categoryDetailsRepository.save(category);
    }

    @Override
    public void deleteCategory(Long categoryId) {
        CategoryDetails category = this.getCategoryById(categoryId);
        categoryDetailsRepository.delete(category);
    }

    @Override
    public List<CategoryDetails> filteredCategory(String query) {
        if (query == null || query.isEmpty()) {
            return List.of();
        }

        String normalizedQuery = query.trim().toLowerCase();

        List<CategoryDetails> categories = categoryDetailsRepository.findAll();

        return categories.stream()
                .filter(category -> category.getCategoryName() != null &&
                        category.getCategoryName().trim().toLowerCase().contains(normalizedQuery))
                .collect(Collectors.toList());
    }
}
