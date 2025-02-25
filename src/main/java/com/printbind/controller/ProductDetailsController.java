package com.printbind.controller;

import com.printbind.model.ProductDetails;
import com.printbind.model.response.GlobalResponse;
import com.printbind.payload.CreateProductPayload;
import com.printbind.projection.ProductProjection;
import com.printbind.service.ProductDetailsService;
import com.printbind.util.GlobalConstant;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.projection.ProjectionFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@Slf4j
@RequestMapping("/product")
public class ProductDetailsController extends BaseController {

    private final ProjectionFactory projectionFactory;
    private final ProductDetailsService productDetailsService;

    public ProductDetailsController(ProjectionFactory projectionFactory,
            ProductDetailsService productDetailsService) {
        this.projectionFactory = projectionFactory;
        this.productDetailsService = productDetailsService;
    }

    /**
     * Get All Product Details
     */
    @GetMapping("")
    public ResponseEntity<?> getAllProducts() {
        Iterable<ProductDetails> products = productDetailsService.getAllProduct();
        return ok(products, GlobalConstant.RETRIEVE_SUCCESS_MSG);
    }

    /**
     * Get Specific Product
     */
    @GetMapping("{id}")
    public ResponseEntity<?> getProduct(@PathVariable Long id) {
        ProductDetails product = productDetailsService.product(id);
        return ok(product, GlobalConstant.RETRIEVE_SUCCESS_MSG);
    }

    /**
     * Add New Product
     */
    @PostMapping("")
    public ResponseEntity<?> createProduct(@Valid @RequestBody CreateProductPayload createProductPayload,
            BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(result.getAllErrors());
        }

        ProductProjection productProjection = projectionFactory.createProjection(ProductProjection.class,
                productDetailsService.create(createProductPayload));

        return ok(productProjection, GlobalConstant.CREATE_SUCCESS_MSG);
    }

    /**
     * Update Product
     */
    @PutMapping("{id}")
    public ResponseEntity<?> updateProduct(@PathVariable Long id,
            @Valid @RequestBody CreateProductPayload updateProductPayload, BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(result.getAllErrors());
        }

        ProductProjection productProjection = projectionFactory.createProjection(ProductProjection.class,
                productDetailsService.update(id, updateProductPayload));

        return ok(productProjection, GlobalConstant.UPDATE_SUCCESS_MSG);
    }

    /**
     * Delete Product
     */
    @DeleteMapping("{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long id) {
        productDetailsService.delete(id);
        return ok(null, GlobalConstant.DELETE_SUCCESS_MSG);
    }
}
