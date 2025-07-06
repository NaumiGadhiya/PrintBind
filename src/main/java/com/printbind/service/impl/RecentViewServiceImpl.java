package com.printbind.service.impl;

import com.printbind.model.RecentView;
import com.printbind.model.response.CategoryProductResponse;
import com.printbind.payload.RecentVewPayload;
import com.printbind.repository.RecentViewRepository;
import com.printbind.service.ProductDetailsService;
import com.printbind.service.RecentViewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RecentViewServiceImpl implements RecentViewService {

    private final RecentViewRepository recentViewRepository;
    private final ProductDetailsService productDetailsService;

    @Autowired
    public RecentViewServiceImpl(RecentViewRepository recentViewRepository,
                                 ProductDetailsService productDetailsService) {
        this.recentViewRepository = recentViewRepository;
        this.productDetailsService = productDetailsService;
    }

    @Override
    public List<RecentView> saveRecentView(RecentVewPayload payload) {
        List<RecentView> recentViews = recentViewRepository
                .findTop5ByUserIdOrderByUpdatedDateDesc(payload.getUserId());


        // Check if the same product & category already exists
        for (RecentView view : recentViews) {
            if (view.getProductId().equals(payload.getProductId()) &&
                    view.getCategoryId().equals(payload.getCategoryId())) {

                // Just update the timestamp (e.g., updatedDate if you have it in entity)
                view.setUpdatedDate(java.time.LocalDateTime.now());
                return Collections.singletonList(recentViewRepository.save(view));
            }
        }

        // If not found in last 5, insert new
        RecentView newView = RecentView.builder()
                .userId(payload.getUserId())
                .categoryId(payload.getCategoryId())
                .productId(payload.getProductId())
                .updatedDate(java.time.LocalDateTime.now())
                .build();

        return Collections.singletonList(recentViewRepository.save(newView));
    }

    @Override
    public List<CategoryProductResponse> getLastFiveRecentViews(Long userId) {
        List<RecentView> recentViews = recentViewRepository
                .findTop5ByUserIdOrderByUpdatedDateDesc(userId);

        return recentViews.stream()
                .map(view -> productDetailsService.getProduct(view.getCategoryId(), view.getProductId()))
                .collect(Collectors.toList());
    }
}
