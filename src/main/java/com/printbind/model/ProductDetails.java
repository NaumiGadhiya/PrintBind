package com.printbind.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "products")
public class ProductDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "category_id", referencedColumnName = "id")
    private CategoryDetails category;

    @Column(name = "product_name", nullable = false)
    private String productName;

    @Column(name = "brand_name")
    private String brandName;

    @Column(name = "product_min_price", nullable = false)
    private BigDecimal productMinPrice;

    @Column(name = "product_max_price", nullable = false)
    private BigDecimal productMaxPrice;

    @Column(name = "product_other_details")
    private String productOtherDetails;

    @Column(name = "features_and_benefits", columnDefinition = "longtext")
    @Lob
    private String featuresAndBenefits;

    // Keep this for backward compatibility, but mark as deprecated
    @Deprecated
    @Lob
    @Column(name = "product_image", columnDefinition = "LONGBLOB")
    private byte[] productImage;

    @Lob
    @Column(name = "size_chart", columnDefinition = "LONGBLOB")
    private byte[] sizeChart;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProductImage> images = new ArrayList<>();

    @CreatedDate
    @Column(name = "created_date", updatable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime createdDate;

    @LastModifiedDate
    @Column(name = "updated_date", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP")
    private LocalDateTime updatedDate;
    
    // Helper method to add an image to the product
    public void addImage(ProductImage image) {
        images.add(image);
        image.setProduct(this);
    }
    
    // Helper method to remove an image from the product
    public void removeImage(ProductImage image) {
        images.remove(image);
        image.setProduct(null);
    }
    
    // Helper method to set the primary image
    public void setPrimaryImage(ProductImage newPrimaryImage) {
        // First, set all images to non-primary
        images.forEach(img -> img.setPrimary(false));
        // Then set the new primary image
        if (newPrimaryImage != null && images.contains(newPrimaryImage)) {
            newPrimaryImage.setPrimary(true);
        }
    }
    
    // Helper method to get the primary image
    public ProductImage getPrimaryImage() {
        return images.stream()
                .filter(ProductImage::isPrimary)
                .findFirst()
                .orElse(images.isEmpty() ? null : images.get(0));
    }
}