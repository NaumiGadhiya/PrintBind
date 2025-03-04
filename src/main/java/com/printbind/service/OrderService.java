package com.printbind.service;

import java.util.List;

import com.printbind.model.Order;

public interface OrderService {
    Order placeOrderFromCart(Long userId, Long cartId);

    void deleteOrder(Long orderId);

    Order getOrderById(Long orderId);

    List<Long> getAllOrderIdsForUser(Long userId);

   List<Order> getOrdersByIds(List<Long> orderIds);
      
    List<Order> getAllOrders();
}
