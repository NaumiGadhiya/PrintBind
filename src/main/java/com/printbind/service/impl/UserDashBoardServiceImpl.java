package com.printbind.service.impl;

import com.printbind.model.DashBoardItem;
import com.printbind.repository.UserDashBoardRepository;
import com.printbind.service.UserDashBoardService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserDashBoardServiceImpl implements UserDashBoardService {

    private final UserDashBoardRepository userDashBoardRepository;

    public UserDashBoardServiceImpl(UserDashBoardRepository userDashBoardRepository) {
        this.userDashBoardRepository = userDashBoardRepository;
    }

    @Override
    public List<DashBoardItem> fetchDashboardData(Long userId) {
        // Check if user exists and is an admin
        Optional<Integer> isAdmin = userDashBoardRepository.findIsAdminByUserId(userId);

        if (isAdmin.isEmpty()) {
            throw new RuntimeException("User not found.");
        } else if (isAdmin.get() != 1) {
            throw new RuntimeException("Access denied. User is not an admin.");
        }

        // Fetch dashboard statistics
        List<Object[]> rawData = userDashBoardRepository.getDashboardStats();
        List<DashBoardItem> dashboardItems = new ArrayList<>();

        for (Object[] row : rawData) {
            DashBoardItem item = new DashBoardItem();
            item.setTitle((String) row[0]);
            item.setCount(((Number) row[1]).longValue());
            item.setCurrentWeek(((Number) row[2]).longValue());
            item.setLastWeek(((Number) row[3]).longValue());
            item.setYesterday(((Number) row[4]).longValue());
            dashboardItems.add(item);
        }

        return dashboardItems;
    }
}
