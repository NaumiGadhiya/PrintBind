package com.printbind.service;

import com.printbind.model.response.CategoryProductResponse;
import com.printbind.payload.RecentVewPayload;

import java.util.List;

public interface RecentViewService {
    void saveRecentView(RecentVewPayload payload);
    List<CategoryProductResponse> getLastFiveRecentViews(Long userId);
}
