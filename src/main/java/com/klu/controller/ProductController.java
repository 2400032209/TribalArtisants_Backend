package com.klu.controller;

import com.klu.entity.Product;
import com.klu.entity.ProductStatus;
import com.klu.entity.User;
import com.klu.repository.ProductRepository;
import com.klu.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:3000")
public class ProductController {

    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public ProductController(ProductRepository productRepository, UserRepository userRepository) {
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<Product> getApprovedProducts() {
        return productRepository.findByStatusAndActiveTrue(ProductStatus.APPROVED);
    }

    @GetMapping("/category/{category}")
    public List<Product> getByCategory(@PathVariable String category) {
        return productRepository.findByCategoryAndStatusAndActiveTrue(category, ProductStatus.APPROVED);
    }

    @GetMapping("/artisan/{artisanId}")
    public List<Product> getArtisanProducts(@PathVariable Long artisanId) {
        return productRepository.findByArtisanId(artisanId);
    }

    @PostMapping("/artisan/{artisanId}")
    public Product addProduct(@PathVariable Long artisanId, @RequestBody Product product) {
        User artisan = userRepository.findById(artisanId).orElseThrow();
        product.setArtisan(artisan);
        product.setCreatedAt(LocalDateTime.now());
        product.setActive(true);
        product.setStatus(ProductStatus.APPROVED);
        return productRepository.save(product);
    }

    @PutMapping("/{id}/deactivate")
    public Product deactivateProduct(@PathVariable Long id) {
        Product product = productRepository.findById(id).orElseThrow();
        product.setActive(false);
        return productRepository.save(product);
    }
}