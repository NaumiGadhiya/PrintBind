package com.printbind.service;

import com.printbind.model.DashBoardItem;

import java.util.List;

public interface UserDashBoardService {

    List<DashBoardItem> fetchDashboardData(Long id);
}
