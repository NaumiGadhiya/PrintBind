package com.printbind.controller;

import com.printbind.model.response.GlobalResponse;
import com.printbind.payload.CreateProductPayload;
import com.printbind.projection.ProductProjection;
import com.printbind.service.ProductDetailsService;
import com.printbind.util.GlobalConstant;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.projection.ProjectionFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

    @PostMapping("/createProduct")
    public ResponseEntity<GlobalResponse> createProduct(@RequestBody CreateProductPayload createProductPayload) {

        ProductProjection productProjection = projectionFactory.createProjection(ProductProjection.class,
                productDetailsService.create(createProductPayload));

        return ok(productProjection, GlobalConstant.CREATE_SUCCESS_MSG);
    }

}
