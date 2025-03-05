package com.printbind.service.impl;

import com.printbind.model.*;
import com.printbind.repository.*;
import com.printbind.service.OrderService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final ProductDetailsRepository productDetailsRepository;
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final UserInfoRepository userInfoRepository;

    public OrderServiceImpl(OrderRepository orderRepository,
                            OrderItemRepository orderItemRepository,
                            ProductDetailsRepository productDetailsRepository,
                            CartRepository cartRepository,
                            CartItemRepository cartItemRepository,
                            UserInfoRepository userInfoRepository) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.productDetailsRepository = productDetailsRepository;
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.userInfoRepository = userInfoRepository;
    }

    @Override
    @Transactional
    public Order placeOrderFromCart(Long userId, Long cartId) {
        // Fetch cart
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new RuntimeException("Cart not found: " + cartId));

        boolean userExists = userInfoRepository.existsById(userId);
        if (!userExists) {
            throw new RuntimeException("User not found: " + userId);
        }

        if (!cart.getUserId().equals(userId)) {
            throw new RuntimeException("Cart does not belong to the user.");
        }

        List<CartItem> cartItems = cart.getCartItems();
        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart is empty. Cannot place order.");
        }

        // We get address Id so verify exist or match with userId or not

        // Fetch product details in one query
        List<Long> productIds = cartItems.stream()
                .map(cartItem -> cartItem.getProduct().getId())
                .collect(Collectors.toList());

        Map<Long, ProductDetails> productMap = productDetailsRepository.findAllById(productIds)
                .stream().collect(Collectors.toMap(ProductDetails::getId, product -> product));

        double totalAmount = 0.0; // Initialize total order amount

        // Check stock availability and calculate total price
        for (CartItem cartItem : cartItems) {
            ProductDetails product = productMap.get(cartItem.getProduct().getId());
            if (product == null) {
                throw new RuntimeException("Product not found: " + cartItem.getProduct().getId());
            }
            if (product.getAvailableStock() < cartItem.getQuantity()) {
                throw new RuntimeException("Insufficient stock for product: " + product.getProductName());
            }

            // Calculate price after discount
            BigDecimal discount = product.getDiscount()
                            .divide(BigDecimal.valueOf(100))  // Convert percentage to fraction
                            .multiply(product.getProductPrice());  

                            BigDecimal finalPrice = product.getProductPrice().subtract(discount)  // Correct subtraction using BigDecimal
                            .multiply(BigDecimal.valueOf(cartItem.getQuantity()));  
             totalAmount += finalPrice.doubleValue();
        }

        // Deduct stock & collect updated products
        List<ProductDetails> updatedProducts = cartItems.stream()
                .map(cartItem -> {
                    ProductDetails product = productMap.get(cartItem.getProduct().getId());
                    product.setAvailableStock(product.getAvailableStock() - cartItem.getQuantity());
                    return product;
                }).collect(Collectors.toList());

        productDetailsRepository.saveAll(updatedProducts);

        // Create order
        Order order = new Order();
        order.setUserId(userId);
        order.setOrderAmount(totalAmount); // Set total order amount

        // Create order items
        List<OrderItem> orderItems = cartItems.stream()
                .map(cartItem -> new OrderItem(
                        order,
                        cartItem.getProduct(),  // ✅ Pass the whole ProductDetails object
                        cartItem.getQuantity(),
                        cartItem.getProduct().getProductPrice().doubleValue()
                ))
                .collect(Collectors.toList());

        order.setOrderItems(orderItems);
        orderRepository.save(order);

        // Empty cart after order placement
        cartItemRepository.deleteByCartId(cartId);

        return order;
    }

    @Override
    @Transactional
    public void deleteOrder(Long orderId) {
        // Fetch order
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found: " + orderId));

        // Check if order is already cancelled
        if ("Cancelled".equalsIgnoreCase(order.getStatus())) {
            throw new RuntimeException("Order is already cancelled.");
        }

        // Fetch all product details in a single query
        List<Long> productIds = order.getOrderItems().stream()
                .map(OrderItem::getProductId)
                .collect(Collectors.toList());
        Map<Long, ProductDetails> productMap = productDetailsRepository.findAllById(productIds)
                .stream().collect(Collectors.toMap(ProductDetails::getId, product -> product));

        // Restore stock
        List<ProductDetails> updatedProducts = order.getOrderItems().stream()
                .map(item -> {
                    ProductDetails product = productMap.get(item.getProductId());
                    product.setAvailableStock(product.getAvailableStock() + item.getQuantity());
                    return product;
                }).collect(Collectors.toList());

        productDetailsRepository.saveAll(updatedProducts);

        // Update order status to "Cancelled"
        order.setStatus("Cancelled");
        orderRepository.save(order);
    }

    @Override
    @Transactional
    public Order getOrderById(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found with ID: " + orderId));
    }

    @Override
    @Transactional
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
    @Override
    @Transactional
    public List<Long> getAllOrderIdsForUser(Long userId) {
        return orderRepository.findOrderIdsByUserId(userId);
    }

    @Override
    @Transactional
    public List<Order> getOrdersByIds(List<Long> orderIds) {
        return orderRepository.findAllById(orderIds);
    }
    
}
