package com.klu.repository;

import com.klu.entity.Product;
import com.klu.entity.ProductStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByStatusAndActiveTrue(ProductStatus status);

    List<Product> findByCategoryAndStatusAndActiveTrue(String category, ProductStatus status);

    List<Product> findByArtisanId(Long artisanId);
}