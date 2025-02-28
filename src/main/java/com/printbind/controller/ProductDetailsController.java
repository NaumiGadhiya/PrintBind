package com.printbind.controller;

import com.printbind.model.product.CategoryProductResponse;
import com.printbind.payload.CreateProductPayload;
import com.printbind.service.ProductDetailsService;
import com.printbind.util.GlobalConstant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/categories/{categoryId}/products")
public class ProductDetailsController extends BaseController{

    private final ProductDetailsService productDetailsService;

    @Autowired
    public ProductDetailsController(ProductDetailsService productDetailsService) {
        this.productDetailsService = productDetailsService;
    }

    /**
     * Get all products in a category
     */
    @GetMapping
    public ResponseEntity<?> getAllProducts(@PathVariable Long categoryId) {
        CategoryProductResponse products = productDetailsService.getAllProducts(categoryId);
        return ok(products, GlobalConstant.RETRIEVE_SUCCESS_MSG);
    }

    /**
     * Get a specific product in a category
     */
    @GetMapping("/{productId}")
    public ResponseEntity<?> getProduct(@PathVariable Long categoryId, @PathVariable Long productId) {
        CategoryProductResponse product = productDetailsService.getProduct(categoryId, productId);
        return ok(product, GlobalConstant.RETRIEVE_SUCCESS_MSG);
    }

    /**
     * Create a new product in a category
     */
    @PostMapping
    public ResponseEntity<?> createProduct(@PathVariable Long categoryId,
                                           @Valid @RequestBody CreateProductPayload createProductPayload) {
        CategoryProductResponse product = productDetailsService.create(categoryId, createProductPayload);
        return ok(product, GlobalConstant.CREATE_SUCCESS_MSG);
    }

    /**
     * Update a product in a category
     */
    @PutMapping("/{productId}")
    public ResponseEntity<?> updateProduct(@PathVariable Long categoryId,
                                           @PathVariable Long productId,
                                           @Valid @RequestBody CreateProductPayload updateProductPayload) {
        CategoryProductResponse updatedProduct = productDetailsService.update(categoryId, productId, updateProductPayload);
        return ok(updatedProduct, GlobalConstant.UPDATE_SUCCESS_MSG);
    }

    /**
     * Delete a product from a category
     */
    @DeleteMapping("/{productId}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long categoryId, @PathVariable Long productId) {
        productDetailsService.delete(categoryId, productId);
        return ok(null, GlobalConstant.DELETE_SUCCESS_MSG);
    }

    /**
     * Filtered a product in a category
     */
    @GetMapping("/{productId}/filter")
    public ResponseEntity<?> filteredProduct(@PathVariable Long categoryId,
                                             @PathVariable Long productId,
                                             @RequestParam String query) {
        CategoryProductResponse filteredProduct = productDetailsService.filteredProduct(categoryId, productId, query);
        return ok(filteredProduct, GlobalConstant.RETRIEVE_SUCCESS_MSG);
    }
}