package com.klu.controller;

import com.klu.dto.WishlistRequest;
import com.klu.entity.Product;
import com.klu.entity.User;
import com.klu.entity.WishlistItem;
import com.klu.repository.ProductRepository;
import com.klu.repository.UserRepository;
import com.klu.repository.WishlistRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wishlist")
@CrossOrigin(origins = "http://localhost:3000")
public class WishlistController {

    private final WishlistRepository wishlistRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public WishlistController(WishlistRepository wishlistRepository,
                              UserRepository userRepository,
                              ProductRepository productRepository) {
        this.wishlistRepository = wishlistRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }

    @GetMapping("/{customerId}")
    public List<WishlistItem> getWishlist(@PathVariable Long customerId) {
        return wishlistRepository.findByCustomer_Id(customerId);
    }

    @PostMapping("/add")
    public WishlistItem addToWishlist(@RequestBody WishlistRequest request) {

        User customer = userRepository.findById(request.getUserId()).orElseThrow();
        Product product = productRepository.findById(request.getProductId()).orElseThrow();

        return wishlistRepository.findByCustomer_IdAndProduct_Id(request.getUserId(), request.getProductId())
                .orElseGet(() -> {
                    WishlistItem item = new WishlistItem();
                    item.setCustomer(customer);
                    item.setProduct(product);
                    return wishlistRepository.save(item);
                });
    }

    @DeleteMapping("/{wishlistItemId}")
    public void removeWishlistItem(@PathVariable Long wishlistItemId) {
        wishlistRepository.deleteById(wishlistItemId);
    }
}