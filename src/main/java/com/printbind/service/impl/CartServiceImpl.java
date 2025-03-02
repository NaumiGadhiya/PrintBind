package com.printbind.service.impl;

import com.printbind.model.Cart;
import com.printbind.model.CartItem;
import com.printbind.model.ProductDetails;
import com.printbind.repository.CartItemRepository;
import com.printbind.repository.CartRepository;
import com.printbind.repository.ProductDetailsRepository;
import com.printbind.repository.UserInfoRepository;
import com.printbind.service.CartService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductDetailsRepository productDetailsRepository;
    private final UserInfoRepository userInfoRepository;

    public CartServiceImpl(CartRepository cartRepository, CartItemRepository cartItemRepository,
                           ProductDetailsRepository productDetailsRepository, UserInfoRepository userInfoRepository) {
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.productDetailsRepository = productDetailsRepository;
        this.userInfoRepository = userInfoRepository;
    }

    /**
     * Get or create a cart for the user.
     */
    @Override
    public Long getOrCreateCartId(Long userId) {
        if (!userInfoRepository.existsById(userId)) {
            throw new RuntimeException("User does not exist");
        }

        return cartRepository.findCartByUserId(userId)
                .orElseGet(() -> cartRepository.save(new Cart(userId)))
                .getId();
    }

    /**
     * Add an item to the cart or update the quantity if it already exists.
     */
    @Override
    @Transactional
    public CartItem addItemToCart(Long cartId, Long productId, int quantity) {
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new RuntimeException("Cart not found with ID: " + cartId));

        ProductDetails product = productDetailsRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found with ID: " + productId));

        return cartItemRepository.findByCartIdAndProductId(cartId, productId)
                .map(existingCartItem -> {

                    int newQuantity = existingCartItem.getQuantity() + quantity;

                    if (newQuantity <= 0) {
                        cartItemRepository.delete(existingCartItem);
                        return null;
                    } else if (newQuantity > product.getAvailableStock()) {
                        throw new IllegalArgumentException("Requested quantity exceeds available stock. Only " +
                                product.getAvailableStock() + " items available.");
                    }

                    existingCartItem.setQuantity(existingCartItem.getQuantity() + quantity);
                    return cartItemRepository.save(existingCartItem);
                })
                .orElseGet(() -> {
                    CartItem cartItem = new CartItem(cart, product, quantity);
                    return cartItemRepository.save(cartItem);
                });
    }

    /**
     * Get all items in the specified cart.
     */
    @Override
    public List<CartItem> getCartItems(Long cartId) {
        return cartItemRepository.findByCartId(cartId);
    }

    /**
     * Update cart item quantity.
     */
    @Override
    public CartItem updateCartItem(Long cartItemId, int quantity) {
        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new RuntimeException("CartItem not found"));

        cartItem.setQuantity(quantity);
        return cartItemRepository.save(cartItem);
    }

    /**
     * Remove an item from the cart.
     */
    @Override
    public void removeCartItem(Long cartItemId) {
        cartItemRepository.deleteById(cartItemId);
    }
}