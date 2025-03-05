package com.printbind.projection;

public interface UserDashBoardProjection {
    String getTotalOrder();
    String getTotalRevenue();
    String getPendingOrders();
    String getActiveUsers();
}
