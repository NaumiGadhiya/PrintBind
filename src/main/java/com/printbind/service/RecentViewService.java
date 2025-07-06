package com.printbind.service;

import com.printbind.model.RecentView;
import com.printbind.model.response.CategoryProductResponse;
import com.printbind.payload.RecentVewPayload;

import java.util.List;

public interface RecentViewService {
    List<RecentView> saveRecentView(RecentVewPayload payload);
    List<CategoryProductResponse> getLastFiveRecentViews(Long userId);
}
