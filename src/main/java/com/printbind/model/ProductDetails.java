package com.printbind.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDateTime;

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

    @Column(name = "product_price", nullable = false)
    private BigDecimal productPrice;

    @Column(name = "available_stock", columnDefinition = "INT DEFAULT 0")
    private Integer availableStock;

    @Column(name = "product_other_details")
    private String productOtherDetails;

    @Column(name = "features_and_benefits")
    private String featuresAndBenefits;

    @Lob
    @Column(name = "product_image", columnDefinition = "LONGBLOB")
    private byte[] productImage;

    @Lob //if not changed to longblob will not store big images
    @Column(name = "size_chart", columnDefinition = "LONGBLOB")
    private byte[] sizeChart;

    @Column(name = "contact_no")
    private String contactNo;

    @Column(name = "email")
    private String email;

    @Column(name = "longitude")
    private Double longitude;

    @Column(name = "discount")
    private BigDecimal discount;

    @Column(name = "ActualPrice")
    private BigDecimal actualprice; // actuall selling price for order amout

    @CreatedDate
    @Column(name = "created_date", updatable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime createdDate;

    @LastModifiedDate
    @Column(name = "updated_date", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP")
    private LocalDateTime updatedDate;
}
