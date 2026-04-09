package com.klu.controller;

import com.klu.dto.CartRequest;
import com.klu.entity.CartItem;
import com.klu.entity.Product;
import com.klu.entity.User;
import com.klu.repository.CartRepository;
import com.klu.repository.ProductRepository;
import com.klu.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "http://localhost:3000")
public class CartController {

    private final CartRepository cartRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public CartController(CartRepository cartRepository,
                          UserRepository userRepository,
                          ProductRepository productRepository) {
        this.cartRepository = cartRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }

    // ✅ GET CART
    @GetMapping("/{customerId}")
    public List<CartItem> getCart(@PathVariable Long customerId) {
        return cartRepository.findByCustomer_Id(customerId);
    }

    // ✅ ADD TO CART (FINAL FIX)
    @PostMapping("/add")
    public CartItem addToCart(@RequestBody CartRequest request) {

        User customer = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        CartItem item = cartRepository
                .findByCustomer_IdAndProduct_Id(request.getUserId(), request.getProductId())
                .orElse(new CartItem(null, customer, product, 0));

        item.setQuantity(item.getQuantity() + request.getQuantity());

        return cartRepository.save(item);
    }

    // ✅ INCREASE
    @PutMapping("/{cartItemId}/increase")
    public CartItem increaseQuantity(@PathVariable Long cartItemId) {
        CartItem item = cartRepository.findById(cartItemId).orElseThrow();
        item.setQuantity(item.getQuantity() + 1);
        return cartRepository.save(item);
    }

    // ✅ DECREASE
    @PutMapping("/{cartItemId}/decrease")
    public CartItem decreaseQuantity(@PathVariable Long cartItemId) {
        CartItem item = cartRepository.findById(cartItemId).orElseThrow();

        if (item.getQuantity() > 1) {
            item.setQuantity(item.getQuantity() - 1);
            return cartRepository.save(item);
        }

        return item;
    }

    // ✅ DELETE
    @DeleteMapping("/{cartItemId}")
    public void removeCartItem(@PathVariable Long cartItemId) {
        cartRepository.deleteById(cartItemId);
    }
}