package com.printbind.controller;

import com.printbind.model.CartItem;
import com.printbind.model.CategoryDetails;
import com.printbind.model.ProductDetails;
import com.printbind.model.response.GlobalResponse;
import com.printbind.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/cart")
public class CartController extends BaseController {

    @Autowired
    private CartService cartService;

    /**
     * Get or create cart ID for a user.
     */

    //API for getting cart id from user id

    @GetMapping
    public ResponseEntity<GlobalResponse> getCartId(@RequestParam Long userId) {
        return ok(cartService.getOrCreateCartId(userId), "Cart ID retrieved successfully");
    }

    /**
     * Add item to cart or update quantity if it already exists.
     */
    // old api for adding items to cart from cart id
    // @PostMapping("/{cartId}/add-item/{productId}")
    // public ResponseEntity<GlobalResponse> addItemToCart(
    //         @PathVariable Long cartId, @PathVariable Long productId, @RequestParam int quantity) {

    //     CartItem cartItem = cartService.addItemToCart(cartId, productId, quantity);
    //     return ok(constructCartItemResponse(cartItem), "Item added to cart successfully");
    // }

    /**
     * Add item to cart or update quantity if it already exists.
     */
    // new api for adding items to cart using user id
    @PostMapping("/add-item/{productId}")
    public ResponseEntity<GlobalResponse> addItemToCart(
             @PathVariable Long productId, @RequestParam int quantity, @RequestParam Long userId) {

                Long cartId = cartService.getOrCreateCartId(userId);
        CartItem cartItem = cartService.addItemToCart(cartId, productId, quantity);
        return ok(constructCartItemResponse(cartItem), "Item added to cart successfully");
    }

    // /**
    //  * Get all cart items grouped by category.
    //  */

    //Old api for getting cart items from cart id instead of user id
    // @GetMapping("/{cartId}/items")
    // public ResponseEntity<GlobalResponse> getCartItems(@PathVariable Long cartId) {
    //     List<CartItem> cartItems = cartService.getCartItems(cartId);
    //     return ok(constructCartResponse(cartItems), "Cart items fetched successfully");
    // }

    /**
     * Get all cart items grouped by category.
     */
    @GetMapping("/items")
    public ResponseEntity<GlobalResponse> getCartItems(@RequestParam Long userId) {
        Long cartId = cartService.getOrCreateCartId(userId);
        List<CartItem> cartItems = cartService.getCartItems(cartId);
        // System.out.println(cartItems.get(0).getId());
        return ok(constructCartResponse(cartItems), "Cart items fetched successfully");
    }

    /**
     * Update item quantity in the cart.
     */
    @PutMapping("/update-item/{cartItemId}")
    public ResponseEntity<GlobalResponse> updateCartItem(
            @PathVariable Long cartItemId, @RequestParam int quantity) {

        return ok(constructCartItemResponse(cartService.updateCartItem(cartItemId, quantity)),
                "Cart item updated successfully");
    }

    /**
     * Remove an item from the cart.
     */
    @DeleteMapping("/remove-item/{cartItemId}")
    public ResponseEntity<GlobalResponse> removeCartItem(@PathVariable Long cartItemId) {
        cartService.removeCartItem(cartItemId);
        return ok(null, "Cart item removed successfully");
    }

    /**
     * Helper method to construct a response for a single cart item.
     */
    private Map<String, Object> constructCartItemResponse(CartItem cartItem) {
        ProductDetails product = cartItem.getProduct();
        Map<String, Object> response = new HashMap<>();
        response.put("id", product.getId());
        response.put("productName", product.getProductName());
        response.put("brandName", product.getBrandName());
        response.put("productPrice", product.getProductPrice());
        response.put("availableStock", product.getAvailableStock());
        response.put("cart_quantity", cartItem.getQuantity());
        response.put("createdDate", product.getCreatedDate());
        response.put("updatedDate", product.getUpdatedDate());
        return response;
    }

    /**
     * Helper method to construct a response grouping cart items by category.
     */
    private List<Map<String, Object>> constructCartResponse(List<CartItem> cartItems) {
        return cartItems.stream()
                .collect(Collectors.groupingBy(cartItem -> cartItem.getProduct().getCategory()))
                .entrySet().stream()
                .map(entry -> {
                    CategoryDetails category = entry.getKey();
                    List<Map<String, Object>> products = entry.getValue().stream()
                            .map( CartItem -> { Map<String, Object> productResponse = constructCartItemResponse(CartItem);
                            productResponse.put("cartItemId", CartItem.getId()); // Adding cartItemId
                            return productResponse;})
                            .collect(Collectors.toList());

                    Map<String, Object> categoryData = new HashMap<>();
                    categoryData.put("id", category.getId());
                    categoryData.put("categoryName", category.getCategoryName());
                    categoryData.put("itemCount", category.getItemCount());
                    categoryData.put("createdDate", category.getCreatedDate());
                    categoryData.put("updatedDate", category.getUpdatedDate());
                    categoryData.put("products", products);

                    //this is not category data but for easyness it is added here 
                    // categoryData.put("cartItemId",cartItem );

                    return categoryData;
                })
                .collect(Collectors.toList());
    }
}
