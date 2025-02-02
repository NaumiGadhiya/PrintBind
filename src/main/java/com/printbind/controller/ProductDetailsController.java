package com.printbind.controller;

import com.printbind.config.PrintBindCustomMessages;
import com.printbind.model.response.GlobalResponse;
import com.printbind.payload.CreateProductPayload;
import com.printbind.service.ProductDetailsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@RequestMapping("/product")
public class ProductDetailsController extends BaseController{

    @Autowired
    ProductDetailsService productDetailsService;
    @Autowired
    PrintBindCustomMessages printBindCustomMessages;

    @PostMapping("/createProduct")
    public ResponseEntity<GlobalResponse> createProduct(@RequestBody CreateProductPayload createProductPayload){

        log.info("Starting to create product for printBind");
        return ok(productDetailsService.createProduct(createProductPayload), printBindCustomMessages.getCreateNewProductMessage());
    }

}
