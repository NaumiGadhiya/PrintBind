package com.printbind.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.util.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "sub_product_details")
@EntityListeners(AuditingEntityListener.class)
public class ProductDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sub_product_id")
    private Long id;

    @Column(name = "product_title")
    private String productTitle;

    @Column(name = "brand_name")
    private String brandName;

    @Column(name = "min_price")
    private Double minPrice;

    @Column(name = "max_price")
    private Double maxPrice;

    @Column(name = "quantity")
    private Integer quantity;

    @Column(name = "description")
    private String description;

    @Column(name = "feature_and_benefits")
    private String featureAndBenefits;

    // TODO : remaining to handle in BLOB
//    @Column(name = "size_chart_file")
//    private byte[] sizeChartFile;

    // TODO : remaining to map with main product table
//    @Column(name = "sub_product_id")
//    private Long mainProductId;

    // TODO : remaining to map with rating & review table
//    @Column(name = "rating_review_id")
//    private Long ratingReviewId;

    // TODO : remaining to handle in BLOB (can be multiple)
//    @Column(name = "sub_product_images")
//    private byte[] subProductImages;

    @Column(name = "created_date", updatable = false)
    @CreatedDate
    private Date createdDate;

    @Column(name = "last_modified_date")
    @LastModifiedDate
    private Date lastModifiedDate;

}
