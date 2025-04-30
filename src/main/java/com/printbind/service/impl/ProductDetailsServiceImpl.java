package com.printbind.service.impl;

import com.printbind.model.CategoryDetails;
import com.printbind.model.ProductDetails;
import com.printbind.model.ProductImage;
import com.printbind.model.ProductRating;
import com.printbind.model.response.CategoryProductResponse;
import com.printbind.model.response.ProductImageResponse;
import com.printbind.model.response.ProductResponse;
import com.printbind.repository.CategoryDetailsRepository;
import com.printbind.repository.ProductDetailsRepository;
import com.printbind.service.ProductDetailsService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductDetailsServiceImpl implements ProductDetailsService {

    private final ProductDetailsRepository productDetailsRepository;
    private final CategoryDetailsRepository categoryRepository;

    @Autowired
    public ProductDetailsServiceImpl(ProductDetailsRepository productDetailsRepository, CategoryDetailsRepository categoryRepository) {
        this.productDetailsRepository = productDetailsRepository;
        this.categoryRepository = categoryRepository;
    }

    /**
     * Create a new product and return the CategoryProductResponse
     */
    @Override
    public CategoryProductResponse create(Long categoryId, ProductDetails productDetailsHolder) {
        Optional<CategoryDetails> category = categoryRepository.findById(categoryId);
        if (!category.isPresent()) {
            throw new RuntimeException("Category with ID " + categoryId + " does not exist.");
        }

        ProductDetails productDetails = new ProductDetails();
        // productDetails = productDetailsHolder;
        BeanUtils.copyProperties(productDetailsHolder, productDetails);

        // Set createdDate for the new product
        productDetails.setCategory(category.get());
        productDetails.setCreatedDate(LocalDateTime.now());
        productDetails.setUpdatedDate(LocalDateTime.now()); 

        // Save the new product
        productDetailsRepository.save(productDetails);

        // Update the item_count in the category after adding a product
        updateItemCount(category.get(), 1); // Increment by 1

        // Return the updated CategoryProductResponse with the new product added
        return getCategoryProductResponse(category.get());
    }

    /**
     * Update an existing product and return the CategoryProductResponse
     */
    @Override
    public CategoryProductResponse update(Long categoryId, Long productId, ProductDetails existingProduct) {
        Optional<CategoryDetails> category = categoryRepository.findById(categoryId);
        if (!category.isPresent()) {
            throw new RuntimeException("Category with ID " + categoryId + " does not exist.");
        }

        // Copy the updated details (excluding id, createdDate, updatedDate fields)
        // BeanUtils.copyProperties(existingProduct, existingProduct, "id", "createdDate", "updatedDate");

        existingProduct.setCategory(category.get());

        // Update the updatedDate
        existingProduct.setUpdatedDate(LocalDateTime.now());

        // Save the updated product
        productDetailsRepository.save(existingProduct);

        // Return the updated CategoryProductResponse with the updated product list
        return getCategoryProductResponse(category.get());
    }

    /**
     * Get all products for a specific category
     */
    @Override
    public CategoryProductResponse getAllProducts(Long categoryId) {
        Optional<CategoryDetails> category = categoryRepository.findById(categoryId);
        if (!category.isPresent()) {
            throw new RuntimeException("Category with ID " + categoryId + " does not exist.");
        }

        List<ProductResponse> productList = productDetailsRepository.findByCategory(category.get()).stream()
                .map(this::mapProductToResponse)
                .collect(Collectors.toList());

        return getCategoryProductResponse(category.get(), productList);
    }

    /**
     * Get a specific product by productId and categoryId
     */
    @Override
    public CategoryProductResponse getProduct(Long categoryId, Long productId) {
        Optional<CategoryDetails> category = categoryRepository.findById(categoryId);
        if (!category.isPresent()) {
            throw new RuntimeException("Category with ID " + categoryId + " does not exist.");
        }

        ProductDetails product = productDetailsRepository.findByIdAndCategoryId(productId, categoryId)
                .orElseThrow(() -> new RuntimeException("Product not found with ID " + productId + " and Category ID " + categoryId));

        return getCategoryProductResponse(category.get(), List.of(mapProductToResponse(product)));
    }

    /**
     * Helper method to construct CategoryProductResponse with a list of products
     */
    private CategoryProductResponse getCategoryProductResponse(CategoryDetails category) {
        return getCategoryProductResponse(category,
                productDetailsRepository.findByCategory(category).stream()
                        .map(this::mapProductToResponse)
                        .collect(Collectors.toList())
        );
    }

    /**
     * Helper method to construct CategoryProductResponse with the product list
     */
    private CategoryProductResponse getCategoryProductResponse(CategoryDetails category, List<ProductResponse> productList) {
        CategoryProductResponse response = new CategoryProductResponse();
        response.setId(category.getId());
        response.setCategoryName(category.getCategoryName());
        response.setImage(category.getImage());
        response.setItemCount(category.getItemCount());
        response.setProductlist(productList);
        return response;
    }

    /**
     * Map ProductDetails to ProductResponse
     */
   private ProductResponse mapProductToResponse(ProductDetails product) {
    ProductResponse productResponse = new ProductResponse();
    productResponse.setId(product.getId());
    productResponse.setProductName(product.getProductName());
    productResponse.setBrandName(product.getBrandName());
    productResponse.setProductMinPrice(product.getProductMinPrice());
    productResponse.setProductMaxPrice(product.getProductMaxPrice());
    productResponse.setProductOtherDetails(product.getProductOtherDetails());
    productResponse.setFeaturesAndBenefits(product.getFeaturesAndBenefits());
    productResponse.setProductImage(product.getProductImage());
    productResponse.setSizeChart(product.getSizeChart());
    productResponse.setCreatedDate(product.getCreatedDate());
    productResponse.setUpdatedDate(product.getUpdatedDate());
    
    // Map the images from the product to the response
    if (product.getImages() != null && !product.getImages().isEmpty()) {
        List<ProductImageResponse> imageResponses = product.getImages().stream()
            .map(img -> {
                ProductImageResponse imgResponse = new ProductImageResponse();
                imgResponse.setId(img.getId());
                imgResponse.setImageData(img.getImageData());
                imgResponse.setImageName(img.getImageName());
                imgResponse.setImageType(img.getImageType());
                imgResponse.setPrimary(img.isPrimary());
                return imgResponse;
            })
            .collect(Collectors.toList());
        
        productResponse.setImages(imageResponses);
    }
    
    return productResponse;
}

    /**
     * Delete a product
     */
    @Override
    public void delete(Long categoryId, Long productId) {
        ProductDetails existingProduct = productDetailsRepository.findByIdAndCategoryId(productId, categoryId)
                .orElseThrow(() -> new RuntimeException("Product not found with ID " + productId + " and Category ID " + categoryId));

        // Remove the product from the category
        productDetailsRepository.delete(existingProduct);

        // Update the item_count in the category after deleting a product
        updateItemCount(existingProduct.getCategory(), -1); // Decrement by 1
    }

    @Override
    public CategoryProductResponse filteredProduct(Long categoryId, Long productId, String query) {
        // Fetch the category by its ID
        Optional<CategoryDetails> category = categoryRepository.findById(categoryId);
        if (category.isEmpty()) {
            throw new RuntimeException("Category with ID " + categoryId + " does not exist.");
        }

        // Filter products by category and the query string (e.g., matching product name)
        List<ProductResponse> filteredProducts = productDetailsRepository.findByCategory(category.get()).stream()
                // Filter the products where the product name contains the query string (case-sensitive)
                .filter(product -> product.getProductName() != null && product.getProductName().contains(query))
                .map(this::mapProductToResponse) // Map the product entity to ProductResponse
                .collect(Collectors.toList());

        // Return the CategoryProductResponse with the filtered product list
        return getCategoryProductResponse(category.get(), filteredProducts);
    }


    /**
     * Update the item_count in the category
     * Increment (delta > 0) or Decrement (delta < 0) the item_count
     */
    private void updateItemCount(CategoryDetails category, int delta) {
        // Fetch the category again to ensure we have the latest state
        categoryRepository.findById(category.getId()).ifPresent(c -> {
            int updatedCount = c.getItemCount() + delta;
            c.setItemCount(updatedCount);

            // Save the updated category with the new item_count
            categoryRepository.save(c);
        });
    }

     /**
     * Create a new product with images and return the CategoryProductResponse
     */
    @Override
    @Transactional
    public CategoryProductResponse createWithImages(Long categoryId, ProductDetails productDetailsHolder, List<ProductImage> images) {
        Optional<CategoryDetails> category = categoryRepository.findById(categoryId);
        if (!category.isPresent()) {
            throw new RuntimeException("Category with ID " + categoryId + " does not exist.");
        }

        ProductDetails productDetails = new ProductDetails();
        BeanUtils.copyProperties(productDetailsHolder, productDetails);

        // Set category and dates
        productDetails.setCategory(category.get());
        productDetails.setCreatedDate(LocalDateTime.now());
        productDetails.setUpdatedDate(LocalDateTime.now());
        
        // Save the product first to get an ID
        productDetailsRepository.save(productDetails);
        
        // Now add the images to the product
        if (images != null && !images.isEmpty()) {
            for (ProductImage image : images) {
                image.setProduct(productDetails);
                productDetails.getImages().add(image);
            }
            
            // Save the product again with images
            productDetailsRepository.save(productDetails);
        }

        // Update the item_count in the category after adding a product
        updateItemCount(category.get(), 1); // Increment by 1

        // Return the updated CategoryProductResponse with the new product added
        return getCategoryProductResponse(category.get());
    }

    
   /**
     * Update an existing product with images and return the CategoryProductResponse
     */
    @Override
    @Transactional
    public CategoryProductResponse updateWithImages(Long categoryId, Long productId, ProductDetails existingProduct, 
                                                   List<ProductImage> newImages, Long primaryImageId) {
        Optional<CategoryDetails> category = categoryRepository.findById(categoryId);
        if (!category.isPresent()) {
            throw new RuntimeException("Category with ID " + categoryId + " does not exist.");
        }

        existingProduct.setCategory(category.get());
        existingProduct.setUpdatedDate(LocalDateTime.now());
        
        // Add new images if provided
        if (newImages != null && !newImages.isEmpty()) {
            for (ProductImage newImage : newImages) {
                existingProduct.addImage(newImage);
            }
        }
        
        // Set primary image if specified
        if (primaryImageId != null) {
            existingProduct.getImages().stream()
                .filter(img -> img.getId().equals(primaryImageId))
                .findFirst()
                .ifPresent(img -> {
                    // Reset all images to non-primary
                    existingProduct.getImages().forEach(i -> i.setPrimary(false));
                    // Set the selected image as primary
                    img.setPrimary(true);
                    
                    // Update legacy field for backward compatibility
                    existingProduct.setProductImage(img.getImageData());
                });
        } else if (existingProduct.getImages() != null && !existingProduct.getImages().isEmpty() 
                && existingProduct.getImages().stream().noneMatch(ProductImage::isPrimary)) {
            // If no primary image is set, set the first one as primary
            ProductImage firstImage = existingProduct.getImages().get(0);
            firstImage.setPrimary(true);
            
            // Update legacy field for backward compatibility
            existingProduct.setProductImage(firstImage.getImageData());
        }

        // Save the updated product
        productDetailsRepository.save(existingProduct);

        // Return the updated CategoryProductResponse
        return getCategoryProductResponse(category.get());
    }
}


