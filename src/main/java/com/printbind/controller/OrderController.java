package com.printbind.controller;

import com.printbind.model.Order;
import com.printbind.model.ProductDetails;
import com.printbind.service.CartService;
import com.printbind.service.OrderService;
import com.printbind.util.GlobalConstant;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/orders")
public class OrderController extends BaseController {

    private final OrderService orderService;
  @Autowired
    private CartService cartService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/place")
    public ResponseEntity<?> placeOrder(@RequestBody Map<String, Long> requestData) {
        Long userId = requestData.get("userId");
        Long cartId = cartService.getOrCreateCartId(userId);

        // Long cartId = requestData.get("cartId");
        // Add address here

        if (userId == null || cartId == null) {
            return ResponseEntity.badRequest().body("User ID and Cart ID are required.");
        }

        try {
            Order order = orderService.placeOrderFromCart(userId, cartId);
            return ok(order, "Order placed successfully.");
        } catch (Exception e) {
            return ok(null, e.getMessage());
        }
    }

    @PatchMapping("/{orderId}/cancel")
    public ResponseEntity<?> cancelOrder(@PathVariable Long orderId) {
        orderService.deleteOrder(orderId);
        return ok(null, GlobalConstant.DELETE_SUCCESS_MSG);
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<?> getOrderDetails(@PathVariable Long orderId) {
        Order order = orderService.getOrderById(orderId);

        if (order == null) {
            return ResponseEntity.badRequest().body("Order not found.");
        }

        Map<String, Object> response = new HashMap<>();
        response.put("id", order.getId());
        response.put("userId", order.getUserId());
        response.put("status", order.getStatus());
        response.put("orderAmount", order.getOrderAmount());
        response.put("createdAt", order.getCreatedAt());
        response.put("updatedAt", order.getUpdatedAt());

        // Add address here also

        List<Map<String, Object>> orderItems = order.getOrderItems().stream()
                .map(orderItem -> {
                    Map<String, Object> itemResponse = new HashMap<>();
                    itemResponse.put("id", orderItem.getId());
                    itemResponse.put("price", orderItem.getPrice());
                    itemResponse.put("quantity", orderItem.getQuantity());

                    // Check if product is not null before accessing its fields
                    if (orderItem.getProduct() != null) {
                        ProductDetails product = orderItem.getProduct();
                        itemResponse.put("productId", product.getId());
                        itemResponse.put("productName", product.getProductName());
                        itemResponse.put("brandName", product.getBrandName());
                        itemResponse.put("availableStock", product.getAvailableStock());
                    } else {
                        itemResponse.put("productId", null);
                        itemResponse.put("productName", "Unknown");
                        itemResponse.put("brandName", "Unknown");
                        itemResponse.put("availableStock", 0);
                    }

                    return itemResponse;
                })
                .collect(Collectors.toList());

        response.put("orderItems", orderItems);

        return ok(response, GlobalConstant.RETRIEVE_SUCCESS_MSG);
    }
}
