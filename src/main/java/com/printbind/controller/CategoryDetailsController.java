package com.printbind.controller;

import com.printbind.model.CategoryDetails;
import com.printbind.model.response.CategoryResponse;
import com.printbind.payload.CreateCategoryPayload;
import com.printbind.projection.CategoryProjection;
import com.printbind.service.CategoryDetailsService;
import com.printbind.util.GlobalConstant;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.projection.ProjectionFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.List;

@RestController
@Slf4j
@RequestMapping("/categories")
public class CategoryDetailsController extends BaseController {

    private final ProjectionFactory projectionFactory;
    private final CategoryDetailsService categoryDetailsService;

    public CategoryDetailsController(ProjectionFactory projectionFactory, CategoryDetailsService categoryDetailsService) {
        this.projectionFactory = projectionFactory;
        this.categoryDetailsService = categoryDetailsService;
    }

    @GetMapping
    public ResponseEntity<?> getAllCategories() {
        Iterable<CategoryDetails> categories = categoryDetailsService.getAllCategories();
        return ok(categories, GlobalConstant.RETRIEVE_SUCCESS_MSG);  // Assuming `ok` method is defined elsewhere
    }

    @GetMapping("{categoryId}")
    public ResponseEntity<?> getCategory(@PathVariable("categoryId") Long categoryId) {
        CategoryDetails category = categoryDetailsService.getCategoryById(categoryId);

        // Handle null image
        String base64Image = (category.getImage() != null)
                ? Base64.getEncoder().encodeToString(category.getImage())
                : null;  // Or you can set a default placeholder image

        CategoryResponse response = new CategoryResponse(
                category.getId(),
                category.getCategoryName(),
                base64Image,
                category.getItemCount()
        );

        return ResponseEntity.ok(response);
    }

    @PostMapping(value = "", consumes = {"multipart/form-data"})
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> createCategoryWithImage(
            @RequestParam("categoryName") String categoryName,
            @RequestParam("image") MultipartFile image) {

        CreateCategoryPayload payload = new CreateCategoryPayload();
        payload.setCategoryName(categoryName);

        try {
            payload.setImage(image.getBytes());
        } catch (IOException e) {
            return ResponseEntity.badRequest().body("Error processing image file");
        }

        CategoryProjection categoryProjection = projectionFactory.createProjection(CategoryProjection.class,
                categoryDetailsService.createCategory(payload));

        return ok(categoryProjection, GlobalConstant.CREATE_SUCCESS_MSG);
    }

    /**
     * Update Category by ID (handles both category name and image)
     */
    @PutMapping(value = "{categoryId}", consumes = {"multipart/form-data"})
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> updateCategory(
            @PathVariable("categoryId") Long categoryId,
            @RequestParam(value="categoryName", required = false) String categoryName,
            @RequestParam(value="image", required = false) MultipartFile image) {


    CategoryDetails category = categoryDetailsService.getCategoryById(categoryId);
    if (category == null) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Category not found");
    }

    if (categoryName != null && !categoryName.isEmpty()) {
        category.setCategoryName(categoryName);
    }

    if (image != null && !image.isEmpty()) {
        try {
            category.setImage(image.getBytes()); // Convert MultipartFile to byte[]
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error processing image");
        }
    }

    category.setUpdatedDate(LocalDateTime.now());    

        CategoryProjection categoryProjection = projectionFactory.createProjection(CategoryProjection.class,
                categoryDetailsService.updateCategory(categoryId,category));

        return ok(categoryProjection, GlobalConstant.UPDATE_SUCCESS_MSG);
    }

    /**
     * Delete Category by ID
     */
    @DeleteMapping("{categoryId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteCategory(@PathVariable Long categoryId) {
        categoryDetailsService.deleteCategory(categoryId);
        return ok(null, GlobalConstant.DELETE_SUCCESS_MSG);
    }

    /**
     * Filtered category
     */
    @GetMapping("/filter")
    public ResponseEntity<?> filteredCategory(@RequestParam String query) {
        List<CategoryDetails> filteredProduct = categoryDetailsService.filteredCategory(query);
        return ok(filteredProduct, GlobalConstant.RETRIEVE_SUCCESS_MSG);
    }
}
