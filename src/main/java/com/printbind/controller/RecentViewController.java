package com.printbind.controller;

import com.printbind.model.response.CategoryProductResponse;
import com.printbind.model.response.GlobalResponse;
import com.printbind.payload.RecentVewPayload;
import com.printbind.projection.RecentViewProjection;
import com.printbind.service.CategoryDetailsService;
import com.printbind.service.ProductDetailsService;
import com.printbind.service.RecentViewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.projection.ProjectionFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/recent")
public class RecentViewController extends BaseController {

    private final ProductDetailsService productDetailsService;
    private final CategoryDetailsService categoryDetailsService;
    private final RecentViewService recentViewService;
    private final ProjectionFactory projectionFactory;

    @Autowired
    public RecentViewController(
            ProductDetailsService productDetailsService,
            CategoryDetailsService categoryDetailsService,
            RecentViewService recentViewService,
            ProjectionFactory projectionFactory
    ) {
        this.productDetailsService = productDetailsService;
        this.categoryDetailsService = categoryDetailsService;
        this.recentViewService = recentViewService;
        this.projectionFactory = projectionFactory;
    }

    @PostMapping
    public ResponseEntity<?> recentViewSet(@RequestBody RecentVewPayload recentVewPayload) {
        try {
            if (recentVewPayload.getUserId() == null || recentVewPayload.getCategoryId() == null || recentVewPayload.getProductId() == null) {
                throw new Exception("Invalid or missing params.");
            }

            CategoryProductResponse productInfo = productDetailsService.getProduct(recentVewPayload.getCategoryId(), recentVewPayload.getProductId());

            if (productInfo != null) {
                List<RecentViewProjection> recentViews = recentViewService.saveRecentView(recentVewPayload).stream()
                        .map(x -> projectionFactory.createProjection(RecentViewProjection.class, x))
                        .collect(Collectors.toList());

                //In last
                return ok(recentViews, "Updated or added successfully.");
            } else {
                throw new Exception("Something went wrong please try again later.");
            }
        } catch (Exception e) {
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
