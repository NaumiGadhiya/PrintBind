package com.printbind.service;

import com.printbind.model.CartItem;

import java.util.List;

public interface CartService {
    Long getOrCreateCartId(Long userId);

    CartItem addItemToCart(Long cartId, Long productId, int quantity);

    List<CartItem> getCartItems(Long cartId);

    CartItem updateCartItem(Long cartItemId, int quantity);

    void removeCartItem(Long cartItemId);
}
