package com.printbind.controller;

import com.printbind.model.response.CategoryProductResponse;
import com.printbind.model.response.GlobalResponse;
import com.printbind.payload.RecentVewPayload;
import com.printbind.service.CategoryDetailsService;
import com.printbind.service.ProductDetailsService;
import com.printbind.service.RecentViewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recent")
public class RecentViewController extends BaseController {

    private final ProductDetailsService productDetailsService;
    private final CategoryDetailsService categoryDetailsService;
    private final RecentViewService recentViewService;

    @Autowired
    public RecentViewController(
            ProductDetailsService productDetailsService,
            CategoryDetailsService categoryDetailsService,
            RecentViewService recentViewService
    ) {
        this.productDetailsService = productDetailsService;
        this.categoryDetailsService = categoryDetailsService;
        this.recentViewService = recentViewService;
    }

    @PostMapping
    public ResponseEntity<GlobalResponse> recentViewSet(@RequestBody RecentVewPayload recentVewPayload){
        try {
            if(recentVewPayload.getUserId() == null || recentVewPayload.getCategoryId() == null || recentVewPayload.getProductId() == null){
                throw new Exception("Invalid or missing params.");
            }

            CategoryProductResponse productInfo = productDetailsService.getProduct(recentVewPayload.getCategoryId(), recentVewPayload.getProductId());

            if (productInfo != null){
                recentViewService.saveRecentView(recentVewPayload);

                //In last
                return ok(null, "Updated or added successfully.");
            } else {
                throw new Exception("Something went wrong please try again later.");
            }
        } catch (Exception e){
            return ok(null, e.getMessage());
        }
    }

    @GetMapping("/{userId}")
    public ResponseEntity<GlobalResponse> getLastFiveViewedProductDetails(@PathVariable Long userId) {
        try {
            List<CategoryProductResponse> recentProducts = recentViewService.getLastFiveRecentViews(userId);
            return ok(recentProducts, "Fetched recent views.");
        } catch (Exception e) {
            return ok(null, e.getMessage());
        }
    }
}
