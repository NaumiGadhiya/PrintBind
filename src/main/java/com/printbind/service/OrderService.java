package com.printbind.service;

import com.printbind.model.Order;

public interface OrderService {
    Order placeOrderFromCart(Long userId, Long cartId);

    void deleteOrder(Long orderId);

    Order getOrderById(Long orderId);
}
