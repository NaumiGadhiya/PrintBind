package com.printbind.controller;

import com.printbind.model.CategoryDetails;
import com.printbind.model.ProductDetails;
import com.printbind.model.product.CategoryProductResponse;
import com.printbind.payload.CreateProductPayload;
import com.printbind.repository.ProductDetailsRepository;
import com.printbind.service.CategoryDetailsService;
import com.printbind.service.ProductDetailsService;
import com.printbind.util.GlobalConstant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import javax.validation.Valid;

@RestController
@RequestMapping("/categories/{categoryId}/products")
public class ProductDetailsController extends BaseController{

    private final ProductDetailsService productDetailsService;
    private final ProductDetailsRepository productDetailsRepository;

    @Autowired
    public ProductDetailsController(ProductDetailsService productDetailsService,ProductDetailsRepository productDetailsRepository ) {
        this.productDetailsService = productDetailsService;
        this.productDetailsRepository = productDetailsRepository;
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
    // @PostMapping
    // public ResponseEntity<?> createProduct(@PathVariable Long categoryId,
    //                                        @Valid @RequestBody CreateProductPayload createProductPayload) {
    //     CategoryProductResponse product = productDetailsService.create(categoryId, createProductPayload);
    //     return ok(product, GlobalConstant.CREATE_SUCCESS_MSG);
    // }

    @PostMapping
    public ResponseEntity<?> createProduct(
        @PathVariable Long categoryId,
            @RequestParam("productName") String productName,
            @RequestParam(value = "brandName", required = false) String brandName,
            @RequestParam("productPrice") BigDecimal productPrice,
            @RequestParam(value = "availableStock", required = false, defaultValue = "0") Integer availableStock,
            @RequestParam(value = "productOtherDetails", required = false) String productOtherDetails,
            @RequestParam(value = "featuresAndBenefits", required = false) String featuresAndBenefits,
            @RequestParam(value = "contactNo", required = true) String contactNo,
            @RequestParam(value = "email", required = false) String email,
            @RequestParam(value = "longitude", required = false) Double longitude,
            @RequestParam(value = "discount", required = false) BigDecimal discount,
            @RequestParam(value = "productImage", required = true) MultipartFile productImage,
            @RequestParam(value = "sizeChart", required = false) MultipartFile sizeChart) {

    byte[] productImageBytes = null;
    byte[] sizeChartBytes = null;

    try {
        if (productImage != null && !productImage.isEmpty()) {
            productImageBytes = productImage.getBytes();
        }
        if (sizeChart != null && !sizeChart.isEmpty()) {
            sizeChartBytes = sizeChart.getBytes();
        }
    } catch (IOException e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error processing image files: " + e.getMessage());
    }

    ProductDetails productDetailsHolder = new ProductDetails();
    productDetailsHolder.setProductName(productName);
    productDetailsHolder.setProductPrice(productPrice);
    productDetailsHolder.setBrandName(brandName);
    productDetailsHolder.setProductPrice(productPrice);
    productDetailsHolder.setAvailableStock(availableStock);
    productDetailsHolder.setProductOtherDetails(productOtherDetails);
    productDetailsHolder.setFeaturesAndBenefits(featuresAndBenefits);
    productDetailsHolder.setContactNo(contactNo);
    productDetailsHolder.setEmail(email);
    productDetailsHolder.setLongitude(longitude);
    productDetailsHolder.setProductImage(productImageBytes);
    productDetailsHolder.setSizeChart(sizeChartBytes);
    productDetailsHolder.setDiscount(discount);


        CategoryProductResponse product = productDetailsService.create(categoryId,productDetailsHolder);
        return ok(product, GlobalConstant.CREATE_SUCCESS_MSG);
    }

    /**
     * Update a product in a category
     */
    @PutMapping("/{productId}")
public ResponseEntity<?> updateProduct(
        @PathVariable("categoryId") Long categoryId,
        @PathVariable("productId") Long productId,
        @RequestParam(value = "productName", required = false) String productName,
        @RequestParam(value = "brandName", required = false) String brandName,
        @RequestParam(value = "productPrice", required = false) BigDecimal productPrice,
        @RequestParam(value = "availableStock", required = false) Integer availableStock,
        @RequestParam(value = "productOtherDetails", required = false) String productOtherDetails,
        @RequestParam(value = "featuresAndBenefits", required = false) String featuresAndBenefits,
        @RequestParam(value = "contactNo", required = false) String contactNo,
        @RequestParam(value = "email", required = false) String email,
        @RequestParam(value = "longitude", required = false) Double longitude,
        @RequestParam(value = "discount", required = false) BigDecimal discount,
        @RequestParam(value = "productImage", required = false) MultipartFile productImage,
        @RequestParam(value = "sizeChart", required = false) MultipartFile sizeChart
) {


    // Update fields only if they are provided in the request
    ProductDetails existingProduct = productDetailsRepository.findById(productId)
    .orElseThrow(() -> new RuntimeException("Product not found with ID " + productId));
    
    if (productName != null) existingProduct.setProductName(productName);
    if (brandName != null) existingProduct.setBrandName(brandName);
    if (productPrice != null) existingProduct.setProductPrice(productPrice);
    if (availableStock != null) existingProduct.setAvailableStock(availableStock);
    if (productOtherDetails != null) existingProduct.setProductOtherDetails(productOtherDetails);
    if (featuresAndBenefits != null) existingProduct.setFeaturesAndBenefits(featuresAndBenefits);
    if (contactNo != null) existingProduct.setContactNo(contactNo);
    if (email != null) existingProduct.setEmail(email);
    if (longitude != null) existingProduct.setLongitude(longitude);
    if (discount != null) existingProduct.setDiscount(discount);


    // Handle file updates only if new files are provided
    try {
        if (productImage != null && !productImage.isEmpty()) {
            existingProduct.setProductImage(productImage.getBytes());
        }
        if (sizeChart != null && !sizeChart.isEmpty()) {
            existingProduct.setSizeChart(sizeChart.getBytes());
        }
    } catch (IOException e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error processing image files.");
    }

    CategoryProductResponse product = productDetailsService.update(categoryId,productId,existingProduct);

    return ok(product, GlobalConstant.UPDATE_SUCCESS_MSG);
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