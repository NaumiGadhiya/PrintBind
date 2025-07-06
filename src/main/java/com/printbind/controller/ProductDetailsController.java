package com.printbind.controller;

import com.printbind.model.ProductDetails;
import com.printbind.model.ProductImage;
import com.printbind.model.response.CategoryProductResponse;
import com.printbind.projection.CategoryWithProductsProjection;
import com.printbind.repository.ProductDetailsRepository;
import com.printbind.repository.ProductImageRepository;
import com.printbind.service.ProductDetailsService;
import com.printbind.util.GlobalConstant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.projection.ProjectionFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/categories/{categoryId}/products")
public class ProductDetailsController extends BaseController {

    private final ProductDetailsService productDetailsService;
    private final ProductDetailsRepository productDetailsRepository;
    private final ProductImageRepository productImageRepository;
    private final ProjectionFactory projectionFactory;

    @Autowired
    public ProductDetailsController(
            ProductDetailsService productDetailsService,
            ProductDetailsRepository productDetailsRepository,
            ProductImageRepository productImageRepository,
            ProjectionFactory projectionFactory) {
        this.productDetailsService = productDetailsService;
        this.productDetailsRepository = productDetailsRepository;
        this.productImageRepository = productImageRepository;
        this.projectionFactory = projectionFactory;
    }

    /**
     * Get all products in a category
     */
    @GetMapping
    public ResponseEntity<?> getAllProducts(@PathVariable Long categoryId) {
        CategoryWithProductsProjection products = projectionFactory.createProjection(CategoryWithProductsProjection.class, productDetailsService.getAllProducts(categoryId));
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
     * Create a new product in a category with multiple images
     */
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> createProduct(
            @PathVariable Long categoryId,
            @RequestParam("productName") String productName,
            @RequestParam(value = "brandName", required = false) String brandName,
            @RequestParam("productMinPrice") BigDecimal productMinPrice,
            @RequestParam("productMaxPrice") BigDecimal productMaxPrice,
            @RequestParam(value = "productOtherDetails", required = false) String productOtherDetails,
            @RequestParam(value = "featuresAndBenefits", required = false) String featuresAndBenefits,
            @RequestParam(value = "productImages", required = false) List<MultipartFile> productImages,
            @RequestParam(value = "sizeChart", required = false) MultipartFile sizeChart) {

        byte[] sizeChartBytes = null;
        try {
            if (sizeChart != null && !sizeChart.isEmpty()) {
                sizeChartBytes = sizeChart.getBytes();
            }
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error processing size chart file: " + e.getMessage());
        }

        ProductDetails productDetailsHolder = new ProductDetails();
        productDetailsHolder.setProductName(productName);
        productDetailsHolder.setProductMinPrice(productMinPrice);
        productDetailsHolder.setProductMaxPrice(productMaxPrice);
        productDetailsHolder.setBrandName(brandName);
        productDetailsHolder.setProductOtherDetails(productOtherDetails);
        productDetailsHolder.setFeaturesAndBenefits(featuresAndBenefits);
        productDetailsHolder.setSizeChart(sizeChartBytes);

        // Process the product images
        // List<ProductImage> imagesList = new ArrayList<>();
        // if (productImages != null && !productImages.isEmpty()) {
        // try {
        // boolean isFirst = true;
        // for (MultipartFile imageFile : productImages) {
        // if (!imageFile.isEmpty()) {
        // ProductImage productImage = new ProductImage();
        // productImage.setImageData(imageFile.getBytes());
        // productImage.setImageName(imageFile.getOriginalFilename());
        // productImage.setImageType(imageFile.getContentType());
        // productImage.setPrimary(isFirst); // First image is primary by default
        // productImage.setCreatedDate(LocalDateTime.now());
        // productImage.setUpdatedDate(LocalDateTime.now());

        // imagesList.add(productImage);
        // isFirst = false;

        // // For backward compatibility
        // if (isFirst) {
        // productDetailsHolder.setProductImage(imageFile.getBytes());
        // }
        // }
        // }
        // } catch (IOException e) {
        // return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
        // .body("Error processing image files: " + e.getMessage());
        // }
        // }
        List<ProductImage> imagesList = new ArrayList<>();
        if (productImages != null && !productImages.isEmpty()) {
            try {
                boolean isFirst = true;
                for (MultipartFile imageFile : productImages) {
                    if (!imageFile.isEmpty()) {
                        ProductImage productImage = new ProductImage();
                        productImage.setImageData(imageFile.getBytes());
                        productImage.setImageName(imageFile.getOriginalFilename());
                        productImage.setImageType(imageFile.getContentType());
                        productImage.setPrimary(isFirst); // First image is primary by default
                        productImage.setCreatedDate(LocalDateTime.now());
                        productImage.setUpdatedDate(LocalDateTime.now());

                        // For backward compatibility - set the first image to productDetailsHolder
                        if (isFirst) {
                            productDetailsHolder.setProductImage(imageFile.getBytes());
                        }

                        imagesList.add(productImage);
                        isFirst = false;
                    }
                }
            } catch (IOException e) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .body("Error processing image files: " + e.getMessage());
            }
        }

        CategoryProductResponse product = productDetailsService.createWithImages(categoryId, productDetailsHolder,
                imagesList);
        return ok(product, GlobalConstant.CREATE_SUCCESS_MSG);
    }

    /**
     * Update a product in a category
     */
    @PutMapping("/{productId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> updateProduct(
            @PathVariable("categoryId") Long categoryId,
            @PathVariable("productId") Long productId,
            @RequestParam(value = "productName", required = false) String productName,
            @RequestParam(value = "brandName", required = false) String brandName,
            @RequestParam(value = "productMinPrice", required = false) BigDecimal productMinPrice,
            @RequestParam(value = "productMaxPrice", required = false) BigDecimal productMaxPrice,
            @RequestParam(value = "productOtherDetails", required = false) String productOtherDetails,
            @RequestParam(value = "featuresAndBenefits", required = false) String featuresAndBenefits,
            @RequestParam(value = "productImages", required = false) List<MultipartFile> productImages,
            @RequestParam(value = "sizeChart", required = false) MultipartFile sizeChart,
            @RequestParam(value = "removeImageIds", required = false) List<Long> removeImageIds,
            @RequestParam(value = "primaryImageId", required = false) Long primaryImageId,
            @RequestParam(value = "removeSizeChart", required = false) Boolean removeSizeChart
    ) {

        // Update fields only if they are provided in the request
        ProductDetails existingProduct = productDetailsRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found with ID " + productId));

        if (productName != null) existingProduct.setProductName(productName);
        if (brandName != null) existingProduct.setBrandName(brandName);
        if (productMinPrice != null) existingProduct.setProductMinPrice(productMinPrice);
        if (productMaxPrice != null) existingProduct.setProductMaxPrice(productMaxPrice);
        if (productOtherDetails != null) existingProduct.setProductOtherDetails(productOtherDetails);
        if (featuresAndBenefits != null) existingProduct.setFeaturesAndBenefits(featuresAndBenefits);

        // Handle size chart removal if requested
        if (Boolean.TRUE.equals(removeSizeChart)) {
            existingProduct.setSizeChart(null);
        }
//    Handle size chart update if provided (only if not removing)
        else {
            try {
                if (sizeChart != null && !sizeChart.isEmpty()) {
                    existingProduct.setSizeChart(sizeChart.getBytes());
                }
            } catch (IOException e) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .body("Error processing size chart file: " + e.getMessage());
            }
        }

        if (removeImageIds != null && !removeImageIds.isEmpty()) {
            // Find all images that need to be removed
            List<ProductImage> imagesToRemove = new ArrayList<>();
            for (ProductImage image : existingProduct.getImages()) {
                if (removeImageIds.contains(image.getId())) {
                    imagesToRemove.add(image);
                }
            }

            // Check if we're removing the primary image
            boolean removingPrimary = imagesToRemove.stream().anyMatch(ProductImage::isPrimary);

            // Remove each image using the helper method that maintains the relationship
            for (ProductImage image : imagesToRemove) {
                existingProduct.removeImage(image);
            }

            // Handle image removal scenarios
            if (existingProduct.getImages().isEmpty()) {
                // If all images were removed, clear the product's main image
                existingProduct.setProductImage(null);
            } else if (removingPrimary) {
                // If we removed the primary image and have other images left, set a new primary
                ProductImage newPrimary = existingProduct.getImages().get(0);
                newPrimary.setPrimary(true);
                existingProduct.setProductImage(newPrimary.getImageData());
            }
        }

        // Process new images if provided
        List<ProductImage> newImages = new ArrayList<>();
        if (productImages != null && !productImages.isEmpty()) {
            try {
                for (MultipartFile imageFile : productImages) {
                    if (!imageFile.isEmpty()) {
                        ProductImage productImage = new ProductImage();
                        productImage.setImageData(imageFile.getBytes());
                        productImage.setImageName(imageFile.getOriginalFilename());
                        productImage.setImageType(imageFile.getContentType());
                        productImage.setPrimary(false); // Will set primary later if needed
                        productImage.setCreatedDate(LocalDateTime.now());
                        productImage.setUpdatedDate(LocalDateTime.now());
                        productImage.setProduct(existingProduct);

                        newImages.add(productImage);
                    }
                }
            } catch (IOException e) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .body("Error processing image files: " + e.getMessage());
            }
        }

        CategoryProductResponse product = productDetailsService.updateWithImages(
                categoryId, productId, existingProduct, newImages, primaryImageId);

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

    /**
     * Delete a product image by its ID
     */
    @DeleteMapping("/{productId}/images/{imageId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteProductImage(
            @PathVariable("categoryId") Long categoryId,
            @PathVariable("productId") Long productId,
            @PathVariable("imageId") Long imageId) {

        // Find the product
        ProductDetails existingProduct = productDetailsRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found with ID " + productId));

        // Find the image to delete
        ProductImage imageToDelete = existingProduct.getImages().stream()
                .filter(img -> img.getId().equals(imageId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Image not found with ID " + imageId));

        boolean wasPrimary = imageToDelete.isPrimary();

        // Remove the image from the product
        existingProduct.removeImage(imageToDelete);

        // Handle different scenarios after removal
        if (existingProduct.getImages().isEmpty()) {
            // If no images remain, clear the product's main image
            existingProduct.setProductImage(null);
        } else if (wasPrimary) {
            // If we removed the primary image and have other images left, set a new primary
            ProductImage newPrimary = existingProduct.getImages().get(0);
            newPrimary.setPrimary(true);
            existingProduct.setProductImage(newPrimary.getImageData());
        }

        // Save the updated product using the updateWithImages method
        CategoryProductResponse updatedProduct = productDetailsService.updateWithImages(
                categoryId, productId, existingProduct, new ArrayList<>(), null);

        return ok(updatedProduct, GlobalConstant.DELETE_SUCCESS_MSG);
    }
}