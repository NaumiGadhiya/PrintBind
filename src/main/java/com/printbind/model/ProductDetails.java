package com.printbind.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "sub_product_details")
public class ProductDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "sub_product_id")
    private long id;

    @Column(name = "product_title")
    private String productTitle;

    @Column(name = "brand_name")
    private String brandName;

    @Column(name = "min_price")
    private double minPrice;

    @Column(name = "max_price")
    private double maxPrice;

    @Column(name = "quantity")
    private int quantity;

    @Column(name = "description")
    private String Description;

    @Column(name = "feature_and_benefits")
    private String featureAndBenefits;

    // TODO : remaining how to handle file
//    @Column(name = "size_chart_file")
//    private File sizeChartFile;

    // TODO : mapping with main product table
//    @Column(name = "sub_product_id")
//    private long mainProductId;

//    @Column(name = "created_by")
//    private String createdBy;
//
//    @Column(name = "created_on")
//    private Date createdOn;
//
//    @Column(name = "modified_by")
//    private String modifiedBy;
//
//    @Column(name = "modified_on")
//    private Date modifiedOn;
//
//    @Column(name = "is_deleted")
//    private Boolean isDeleted;

}
